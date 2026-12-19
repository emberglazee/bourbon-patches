package patches.sdmaidse

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.fieldAccess
import app.morphe.patcher.patch.patch
import com.android.tools.smali.dexlib2.AccessFlags
import com.android.tools.smali.dexlib2.Opcode
import com.android.tools.smali.dexlib2.iface.instruction.TwoRegisterInstruction
import patches.common.AnchorState
import patches.common.PatchPass
import patches.common.isConst4
import patches.common.planPatchPass

/*
 * SD Maid SE has two distribution flavors with separate entitlement implementations:
 *
 *   - Google Play (`UpgradeRepoGplay`, Billing/Play/grace-period logic) — the variant targeted by the
 *     Paresh and Doom community patches (1.7.3-rc0 / 2.0.3-rc0).
 *   - GitHub FOSS (`UpgradeRepoFoss`) — a local DataStore "honor" cache. `UpgradeRepoFoss.upgradeInfo`
 *     maps a missing local record to `Info()` (isPro=false) and an existing record to
 *     `Info(isPro=true, upgradedAt=..., fossUpgradeType=...)`; the UI, `isPro()`, and the backend
 *     `isProSettled()` gates all read that Info.isPro boolean.
 *
 * This patch targets the GitHub FOSS build installed here. The entitlement constructor
 * `UpgradeRepoFoss$Info.<init>(Z, Instant, FossUpgrade$Type, Throwable)` writes its boolean parameter
 * straight into the final `isPro` field. Forcing that parameter register to 1 right before the
 * `iput-boolean` makes every Info object report Pro regardless of the local cache, so all Pro gates
 * (schedule, history, settings, backend checks) unlock. The class and field names are app-owned, not
 * R8-obfuscated, so the fingerprint uses them directly plus the IPUT_BOOLEAN filter.
 *
 * Play APKs do not contain `UpgradeRepoFoss$Info` and fail with a clear message instead of patching
 * the wrong flavor silently.
 *
 * Re-patch safety: stock has `invoke-direct Object.<init>` immediately before the `iput-boolean`;
 * the patch inserts `const/4 v<sourceReg>, 0x1` there. Seeing that exact const/4 before the write
 * marks the anchor ALREADY_PATCHED and the patch logs a skip instead of stacking another const.
 */
private const val PATCH_NAME = "Unlock Pro (SD Maid SE)"
private const val FOSS_INFO = "Leu/darken/sdmse/common/upgrade/core/UpgradeRepoFoss\$Info;"

private val fossInfoConstructorFingerprint = Fingerprint(
    definingClass = FOSS_INFO,
    name = "<init>",
    returnType = "V",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.CONSTRUCTOR),
    filters = listOf(
        fieldAccess(
            opcode = Opcode.IPUT_BOOLEAN,
            definingClass = FOSS_INFO,
            name = "isPro",
            type = "Z",
        ),
    ),
)

@Suppress("unused")
val sdmaidSeUnlockProPatch = patch(
    name = PATCH_NAME,
    description = "Unlocks SD Maid SE Pro in the GitHub FOSS build.",
) {
    compatibleWith(COMPATIBILITY_SDMAIDSE)

    execute {
        val ctor = fossInfoConstructorFingerprint.methodOrNull
            ?: error(
                "SD Maid SE: UpgradeRepoFoss Info constructor not found - this patch supports the " +
                    "GitHub FOSS APK; Google Play APKs use UpgradeRepoGplay and are not supported",
            )
        val match = fossInfoConstructorFingerprint.instructionMatches.singleOrNull()
            ?: error("SD Maid SE: expected exactly one isPro write in the FOSS Info constructor")

        val insns = ctor.instructions
        val writeIdx = match.index
        val write = insns.getOrNull(writeIdx) as? TwoRegisterInstruction
            ?: error("SD Maid SE: Info.isPro write has an unexpected instruction format")
        val sourceReg = write.registerA
        check(sourceReg in 0..15) { "SD Maid SE: Info.isPro source register v$sourceReg does not fit const/4" }

        val alreadyPatched = writeIdx > 0 && isConst4(insns[writeIdx - 1], 1, sourceReg)
        val anchor = "UpgradeRepoFoss\$Info.isPro" to
            if (alreadyPatched) AnchorState.ALREADY_PATCHED else AnchorState.STOCK
        if (planPatchPass(PATCH_NAME, mapOf(anchor)) == PatchPass.ALREADY_APPLIED) return@execute

        ctor.addInstructions(writeIdx, "const/4 v$sourceReg, 0x1")
    }
}
