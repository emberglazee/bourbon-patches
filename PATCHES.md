# Patches

> Generated from `patches-list.json` — **v1.1.0** (`main`) · **6 patches** across **2 apps** · back to [README](README.md)

---

## I Love Crosswords (com.sgg.mega)

**Supported versions:** `1.0.10`

| Patch | Details |
|---|---|
| **Free ad rewards (I Love Crosswords)** | Makes the rewarded-ad button always available and skips the ad video: each tap credits 25 tokens and 25 coins instantly (the real AdMob reward callback is invoked with null in place of the RewardItem) and refreshes both HUD counters. Requires Remove ads. |
| **Free coin &amp; token packs (I Love Crosswords)** | Bypasses Google Play Billing in I Love Crosswords 1.0.10: tapping any pack button in the store credits the full pack instantly and repeatedly (coins: 300 / 1,000 / 2,500 / 5,500; tokens: 100 / 250 / 500 / 1,500) through the game's own purchase-success callback. |
| **Remove ads (I Love Crosswords)** | Blocks every ad path in I Love Crosswords 1.0.10: AdMob interstitial and rewarded loads (Google Mobile Ads 25.4.0), the UMP consent flow, and Second Gear Games' cross-promo "sggads" house ads. No ad is loaded or shown; the rewarded-ad button is left disabled. |

---

## NetMonster (cz.mroczis.netmonster)

**Supported versions:** `4.0.4` `5.0.0` `5.0.1` `experimental 5.3.1` `5.4.0` `5.5.0`

| Patch | Details |
|---|---|
| **Bypass Play license check (NetMonster)** | Removes Google Play's PairIP license check so a re-signed NetMonster 5.0.x build runs instead of being blocked by the "Get this app from Play" screen. Without it, patched 5.0.0 / 5.0.1 open the Play Store on launch and close. No effect on 4.0.4, which has no such check. |
| **Google Maps API key (NetMonster)** | Optional: write YOUR OWN Google Maps API key into the manifest. Builds tested so far (5.4.0/b287) render the map even after re-signing without any valid key, so leaving this empty changes nothing; it is here in case a future update tightens key enforcement.<br><sub>Options: Google Maps API key</sub> |
| **Unlock premium (NetMonster)** | Unlocks NetMonster Premium — forces the Adapty entitlement collector to always report premium active, so real-time LTE/NR-NSA location calculation is unlocked, ads are removed, and the status shows Active without a subscription. |

---
