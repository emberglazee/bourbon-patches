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

<!-- Do not modify this section by hand. The patch list is generated when release.yml creates a new release.
     
     This section shows one row for each app. The details of each patch are in PATCHES.md,
     which is generated at the same time.

     If you wish to manually keep this list updated then remove the PATCHES_START and PATCHES_END 
     comment blocks entirely. -->

#### A list of your patches will automatically be shown here after your first patches release is created.

&nbsp;

## 🚀 Getting development started

To start using this template, follow these steps:

1. [Setup](https://github.com/MorpheApp/morphe-documentation/blob/main/docs/morphe-development/README.md) your development environment including adding a GitHub PAT as described [here](https://github.com/MorpheApp/morphe-patcher/blob/main/docs/2_1_setup.md#-prepare-the-environment).
2. [Create a new repository using this template](https://github.com/new?template_name=morphe-patches-template&template_owner=MorpheApp). Select create a new repository, and **enable 'Include all branches'** 
3. Enable "Allow GitHub Actions to create and approve pull requests" in your repo Settings > Actions > General > Workflow permissions
4. Update the [build.gradle.kts](patches/build.gradle.kts) file (Specifically, the 
   [group of the project](patches/build.gradle.kts#L1), and the [About](patches/build.gradle.kts#L6-L11))
5. Update the [README.md](README.md) file to be specific of your repo, and update the links in the [issue templates](.github/ISSUE_TEMPLATE).
6. Choose a name for your patches project. Keep in mind you must use a name that does not 
   imply authorship by the Morphe open source project. If unsure, then simply name these
   patches after yourself ("UserXYZ Morphe patches"). See the [NOTICE](NOTICE) for details. 
7. (Optional): Add `patches-bundle.png` to the project if you want a custom icon to show in
   Morphe Manager instead of your GitHub profile avatar.
8. (Optional): Set `INCLUDE_APP_ICONS = True` in [generate_patches_readme.py](.github/scripts/generate_patches_readme.py) to show app icons in the generated patches list.
9. (Optional): Sign your releases, so Morphe Manager refuses a release that was changed or swapped after you published it:
   1. Run `./gradlew generateSigningKey`. It creates `morphe-signing.pub` and `morphe-signing.key`.
   2. Commit `morphe-signing.pub`. Never commit `morphe-signing.key`, it is already ignored by git.
   3. Add the content of `morphe-signing.key` as the `MORPHE_SIGNING_KEY` secret in your repo
      Settings > Secrets and variables > Actions, then keep a backup of it somewhere safe and delete the file.

   Every release is signed from then on. If you lose the key or it leaks, create a new one the same way;
   users then have to confirm the new key in Morphe Manager before they get your next release.

10. Set up [AI issue triage](#-ai-issue-triage), or turn it off.

🎉 You are now ready to start creating patches!

## 🧑‍💻 Dev usage

To develop and release your Patches using this template:

- **Make all changes to the `dev` branch.**
- For local development work build your patches using the gradle task `./gradlew buildAndroid` to generate the mpp file found in `patches/build/libs/patches-*.mpp`. Apply your patches locally using Morphe Desktop tool like any other patch bundle.
- Always use [Semantic commit](https://kapeli.com/cheat_sheets/Semantic_Commits.docset/Contents/Resources/Documents/index) messages for commits. To keep it simple use only 3 commit message types: 
  - `feat: Added a new feature`
  - `fix: Some problem now fixed`
  - `chore: Random change you do not want in the user facing changelog`
- Commits of `fix:` and `feat:` will automatically generate new pre-releases and `chore:` will not create a new release.
- Users can apply your dev branch releases by enabling `pre-release` in Morphe Manager patch sources.
- When your dev branch is ready, and you want a stable release, merge dev branch to main (do not squash, and only merge).
- **Always use semantic release (release.yml)**. Do not manually upload or create releases by hand
  because many files must be updated and release.yml handles everything.

## 🤓 Tips
- See the [patcher documentation](https://github.com/MorpheApp/morphe-patcher/blob/main/docs/1_patcher_intro.md) for more examples of creating patches and fingerprints.
- Do not use AI to create new release scripts. The `release.yml` here already handles everything.
  If you need something custom with your releases then modify the existing `release.yml`
  and `.releaserc` instead of writing everything new from scratch.
- Do not manually edit or manually commit any generated files such as: `patches-list.json`,
  `patches-bundle.json`, `PATCHES.md`, `CHANGELOG.md`.  These files will be automatically updated by `release.yml`.
- Do not force push any semantic release commits as that will break all future releases.
  If you need to fix a broken release, it's always easiest to create a new release instead of 
  fixing an existing release.


## 🤖 AI issue triage

The [Issue triage](.github/workflows/issue_triage.yml) GitHub Action uses a free [OpenRouter](https://openrouter.ai)
AI model to help with new issues:

- It rewrites titles that do not match the issue text, as `bug:`, `feat:` or `question:`.
- It closes issues without enough information to act on, and asks the author for the missing details.
  When the author then edits the issue or replies, it is checked again, and reopened if there is enough
  information. This happens at most 2 times (`MAX_RECHECKS` in [triage.js](.github/scripts/issue-triage/triage.js)).
  Issues with logs, screenshots or other attachments are never closed.

### Setup

1. Create an [OpenRouter](https://openrouter.ai) account, then create an [API key](https://openrouter.ai/settings/keys).
2. In your repo, open Settings > Secrets and variables > Actions, and add the key as a **secret** named `OPENROUTER_API_KEY`.
3. Check that issues are enabled in Settings > General > Features.

Without the key, no issue is changed and each run only logs a warning. If you do not want AI triage, turn the
action off in the Actions tab > Issue triage > "..." menu > Disable workflow.

### Options

All are optional repository **variables** (Settings > Secrets and variables > Actions > Variables):

| Variable | Description |
|---|---|
| `OPENROUTER_MODEL` | The [model](https://openrouter.ai/models?q=free) to use. To add fallbacks, separate multiple models with commas. The default models are listed in `DEFAULT_MODELS` of [triage.js](.github/scripts/issue-triage/triage.js). |
| `ISSUE_TRIAGE_MODE` | Set to `dry-run` to only show the planned changes in the summary of each run. The AI is still used. |
| `ISSUE_TRIAGE_INCLUDE_MAINTAINERS` | Set to `true` to also triage issues of the repo owner, members and collaborators, which are skipped by default. Useful for testing. |

To triage an issue again, such as after a failed run, use Actions > Issue triage > Run workflow.

### Limits and privacy

- OpenRouter [limits free models](https://openrouter.ai/docs/api/reference/limits) to 20 requests per minute and
  50 per day, or 1000 per day after buying at least $10 of credits. An issue normally uses one request,
  plus one for each time it is checked again. Failed requests are retried with the fallback models.
- Free models come and go. If runs start to fail, set `OPENROUTER_MODEL` to another model.
- The text of issues is sent to OpenRouter and to the provider of the model, which may log it or use it
  for training. Your OpenRouter [privacy settings](https://openrouter.ai/settings/privacy) must allow the
  providers of the free models.


<!-- The patches end tag is intentionally placed here so the first release will clean up 
     this readme of all developer instructions above. -->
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
