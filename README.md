# 🧩 NetMonster Premium Patches

Morphe patch bundle for [NetMonster](https://www.netmonster.cz) (`cz.mroczis.netmonster`).
Unlocks NetMonster Premium — ad-free interface, unlimited band locking, real-time tower
location, coverage databases and exports — client-side. No Adapty account is created and no
subscription is ever registered.

Unofficial community bundle; not affiliated with NetMonster or Adapty. If the app is useful to
you, a premium purchase through Google Play funds its development.

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/bourbon-agent/netmonster-premium-patches

<a href="https://morphe.software/add-source?github=bourbon-agent/netmonster-premium-patches">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches list

<!-- PATCHES_START -->
> **[v1.0.0](https://github.com/bourbon-agent/netmonster-premium-patches/releases/tag/v1.0.0)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`main`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**3 patches** across **1 app**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**NetMonster**](PATCHES.md#netmonster-czmroczisnetmonster) | 3 | `4.0.4`, `5.0.0`, `5.0.1`, `experimental 5.3.1`, `5.4.0`, `5.5.0` | [`cz.mroczis.netmonster`](https://play.google.com/store/apps/details?id=cz.mroczis.netmonster) |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📱 Supported app versions

| NetMonster version | Status |
|---|---|
| 5.5.0 (build 289) | Patched and field-verified on device |
| 5.4.0 (build 287) | Patched and field-verified on device |
| 5.3.1 (build 286) | Experimental — all fingerprints match the disassembly, no device run |
| 4.0.4 / 5.0.0 / 5.0.1 | Inherited from the upstream-tested range (see Credits); not run against these in this port |

Newer Play builds are only patchable once an `AppTarget` exists for their versionCode; Manager
will recommend a supported version until then. See *Updating* below, or open an issue.

## 🧠 What the patches do

- **Unlock premium** rewrites three bytecode sites inside the bundled Adapty SDK and license
  repository so the premium entitlement reads TRUE at every write path (including the null-path
  writes the SDK added in 5.5.0), seeds the paid flag in the license repository constructor, and
  pins the "Premium active until" card date a century out. No Adapty account is created and no
  network handshake changes.
- **Bypass license check** makes the third-party (PairIP) license client return immediately from
  its paywall dialog and forced-shutdown routines.
- **Google Maps API key** (optional, empty by default) writes your own key into the manifest. It
  is not required: maps render keyless on the tested builds — Google gates Maps usage by billing,
  not by key validity at render time. Set it only if you want the traffic attributed to your own
  Google Cloud project.

## 🔧 Updating for a new NetMonster release

R8 renames every class and method per release, so the patches match method *shape*, never obfuscated
names. `scripts/validate_fingerprints.py` replays all patch predicates against an `apktool`
disassembly and reports every candidate with its discriminating counts:

```
apktool d base.apk -o disasm
./scripts/validate_fingerprints.py disasm
```

If each fingerprint finds exactly one candidate, add the new `AppTarget` to
`patches/src/main/kotlin/patches/netmonster/Compatibility.kt` and build. The docstrings in
`UnlockPremiumPatch.kt` explain what each predicate anchors to and why. Fingerprint drift history
(5.3 → 5.4 → 5.5) is recorded in those comments as worked examples.

## 🙏 Credits

- **NetMonster** is made by [Michal Mroček](https://www.netmonster.cz). Premium sales fund development.
- The unlock and license-bypass techniques for builds 4.0.4–5.3.1 were pioneered by
  **proxma** ([totsiaW/proxma-patches](https://github.com/totsiaW/proxma-patches)), whose own
  notes credit **rushiranpise/morphe-patches** (GPL-3.0). The proxma repository publishes no
  license, so this bundle re-implements the *techniques* independently against Morphe patcher 2.6
  rather than copying its sources; the version-adapted code here is original.
- **MorpheApp** for the Manager, patcher, desktop tool and the
  [patches template](https://github.com/MorpheApp/morphe-patches-template) this repo is built on.
  See [NOTICE](NOTICE) for the Morphe branding terms.
- **5.4.0 / 5.5.0 porting and field verification**: [bourbon-agent](https://github.com/bourbon-agent),
  run against [embi](https://github.com/emberglazee)'s device.

## 📜 License

NetMonster Premium Patches are licensed under the [GNU General Public License v3.0](LICENSE)
with the Morphe branding restriction recorded in [NOTICE](NOTICE)
