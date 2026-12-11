# Patches

> Generated from `patches-list.json` — **v1.0.0** (`main`) · **3 patches** across **1 app** · back to [README](README.md)

---

## NetMonster (cz.mroczis.netmonster)

**Supported versions:** `4.0.4` `5.0.0` `5.0.1` `experimental 5.3.1` `5.4.0` `5.5.0`

| Patch | Details |
|---|---|
| **Bypass Play license check (NetMonster)** | Removes Google Play's PairIP license check so a re-signed NetMonster 5.0.x build runs instead of being blocked by the "Get this app from Play" screen. Without it, patched 5.0.0 / 5.0.1 open the Play Store on launch and close. No effect on 4.0.4, which has no such check. |
| **Google Maps API key (NetMonster)** | Optional: write YOUR OWN Google Maps API key into the manifest. Builds tested so far (5.4.0/b287) render the map even after re-signing without any valid key, so leaving this empty changes nothing; it is here in case a future update tightens key enforcement.<br><sub>Options: Google Maps API key</sub> |
| **Unlock premium (NetMonster)** | Unlocks NetMonster Premium — forces the Adapty entitlement collector to always report premium active, so real-time LTE/NR-NSA location calculation is unlocked, ads are removed, and the status shows Active without a subscription. |

---
