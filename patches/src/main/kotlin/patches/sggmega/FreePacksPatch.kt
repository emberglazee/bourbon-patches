package patches.sggmega

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.extensions.InstructionExtensions.instructions
import app.morphe.patcher.extensions.InstructionExtensions.removeInstructions
import app.morphe.patcher.patch.mutableClassDefBy
import app.morphe.patcher.patch.patch

/*
 * Coins and tokens are stored in the ca save-state class (`d(i)` reads, `h(i, value)` writes; index 0
 * is "c" coins, index 1 is "t" tokens). The store dialogs call the global billing callback cb.h(String)
 * (e00.h) with product ids built by ca.e(currency, pack):
 *
 *   com.sgg.mega.c.0..3 -> 300 / 1,000 / 2,500 / 5,500 coins
 *   com.sgg.mega.t.0..3 -> 100 / 250 / 500 / 1,500 tokens
 *
 * Stock cb.h drives cw0.b -> Leb.d (Play Billing launch); the async result lands in cb.c(code, product)
 * which on code 0 credits ca.e[currency][pack], sets `hadIAP` and calls the current screen's
 * fv0.c(0) success callback.
 *
 * Replacing cb.h with a direct cb.c(0, mw0{b=productId}) keeps the genuine success path (credit,
 * analytics, hadIAP flag, success dialog and balance refresh) while skipping Play Billing entirely.
 * Every pack button becomes a repeatable instant grant; no billing window opens and the re-signed
 * APK does not need a Play account.
 */
private const val BILLING_CALLBACK = "Lcb;"

@Suppress("unused")
val xwordsFreePacksPatch = patch(
    name = "Free coin & token packs (I Love Crosswords)",
    description = "Bypasses Google Play Billing in I Love Crosswords 1.0.10: tapping any pack button " +
        "in the store credits the full pack instantly and repeatedly (coins: 300 / 1,000 / 2,500 / " +
        "5,500; tokens: 100 / 250 / 500 / 1,500) through the game's own purchase-success callback.",
) {
    compatibleWith(COMPATIBILITY_XWORDS)

    execute {
        val callback = mutableClassDefBy(BILLING_CALLBACK)
        val purchase = callback.methods.firstOrNull {
            it.name == "h" && it.returnType == "V" && it.parameterTypes == listOf("Ljava/lang/String;")
        } ?: error("I Love Crosswords: billing entry cb.h(String) not found")

        val oldCount = purchase.instructions.size
        purchase.removeInstructions(0, oldCount)
        purchase.addInstructions(
            0,
            """
                new-instance v0, Lmw0;
                invoke-direct {v0}, Ljava/lang/Object;-><init>()V
                iput-object p1, v0, Lmw0;->b:Ljava/lang/String;
                const/4 v1, 0x0
                invoke-virtual {p0, v1, v0}, Lcb;->c(ILmw0;)V
                return-void
            """.trimIndent(),
        )
    }
}
