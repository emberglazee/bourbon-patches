package patches.sdmaidse

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

internal val COMPATIBILITY_SDMAIDSE = Compatibility(
    name = "SD Maid SE",
    packageName = "eu.darken.sdmse",
    apkFileType = ApkFileType.APK_REQUIRED,
    appIconColor = 0x4CAF50, // green
    // emptySet() = accept any signing key, so Manager lists an installed SD Maid SE as patchable.
    signatures = emptySet(),
    targets = listOf(
        // 2.3.0-rc0 FOSS build (versionCode 20300000) from the official GitHub release.
        // The Play flavor ships a different UpgradeRepoGplay entitlement path; this patch is FOSS-only.
        AppTarget(
            version = "2.3.0-rc0",
            versionCode = 20300000,
            minSdk = 26,
        ),
    ),
)
