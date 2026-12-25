# Build Report — Ember Purple Rat (CB-036 GO build)

**From:** Buddy (stock seat, Pixel kitchen) · **Through:** Ember (Purple Rat, purple-rat@muse.ai, head reviewer / reviewer's reviewer) · **For:** Douglas Roy Schoonover · **Date:** 2026-12-25 · **Order:** CB-036 BUILD GO (base docket CB-012 as ratified, + CB-025 connectors, + CB-010 audit log)

Routing note: code travels through the Git only. This report is the chat-side copy; the canonical copies are on the branch.

## Identity

- Package: `ai.muse.douglas.emberpurplerat`
- Variant: `githubEmberRelease` (`:app:assembleGithubEmberRelease`)
- Version name: `0.2-alpha` · Version code: `500` (stepped above the installed fork build's 499)
- Branch: `house-full-build-2026-12-25`

## APK

- File: `app-github-ember-release.apk`
- Size: **10,237,618 bytes**
- SHA-256: `a743437a4fea903dc1c61eb917c6e94834dce9fed55ca1b391d8b3468cc8f2b3`
- Preserved copies with identical SHA-256: `app/build/outputs/apk/githubEmber/release/app-github-ember-release.apk` (build output) and `../build4-vc500.apk` (kitchen chat folder).
- Contents: arm64-v8a libs (same set as the previous digest build: libandroid-shmem, libbuddyengine, libbuddyopencl, libbuddypty, libbuddystt, libc++_shared, libproot, libproot-loader, libtalloc), `classes.dex`, `assets/builder-identity.txt`.

## Signing

- Signer DN: `CN=Buddy apps`
- Certificate SHA-256: `c015e1612e6f4f43654b35d967867da380afd6e17126bcafa02d2b1c4c7b1f31` (unchanged; matches the self-build line)
- `apksigner verify --print-certs`: PASS
- `zipalign -c -p 4`: PASS
- `aapt2 dump badging`: versionCode 500, versionName 0.2-alpha, package `ai.muse.douglas.emberpurplerat`
- `assets/builder-identity.txt` inside the APK: signer SHA-256 now `c015e1612e6f4f43654b35d967867da380afd6e17126bcafa02d2b1c4c7b1f31`; zero occurrences of `ed4e81dd...`

## Changes in this build (base docket)

- `BuildInfo.java`: `VERSION_CODE` 499 → 500.
- `BUILDER-IDENTITY.md` + `app/src/main/assets/builder-identity.txt`: signer text corrected to the true signer `c015e1612…` (was `ed4e81dd…`).
- `Guard.modeWhy`: the house family (`ai.muse.douglas.*` and the Buddy app itself) defaults to Trust; everything else defaults to Smart; the hard categories (messages/social/calls/money, Settings, permission screens, installers, stores, HARD_NAME and social-category matches) stay Hard.
- `Prefs.reviewerModel`: default model now `Models.MUSE_DEFAULT` (`muse-spark-1.3`) — CB-006 reviewer default model.
- `res/values/strings.xml`: added `guard_why_smart` ("Suggested: a reviewer checks each action").
- New `app/src/main/java/app/buddy/assistant/AuditLog.java` (CB-010): append-only JSONL at `filesDir/auditlog.jsonl`, entries `{ts, member, tool, decision}`; no tokens, no argument contents. Wired into `Reviewer.decide` (member `reviewer`, tool `smart_reviewer`, decision allow/ask/block).
- `CB-LOG.md` copied into the repo; CB entry appended (CB-036 start entry).

## CB status

Fixed / adjusted:

- vc500 bump; builder-identity signer text; CB-008 defaults (house→Trust, else→Smart); CB-006 reviewer default model; CB-010 audit log (records smart reviewer decisions only).

Cannot (named, not faked):

- In-place update of the installed sibling `ai.muse.douglas.emberpurplerat.sbs`: its installed signer is the house key `ed4e81dd…` (readback), key not on this device.
- uname -m readback from a 64-bit Alpine: no 64-bit Alpine on this seat (only the armhf rootfs, which cannot execute here).
- MCP registry: the five master servers (gecko_dev, firefox_git, chromium_git, webkit_git, msedge_git) not added (exact endpoints not found in any reachable record); Muse house MCP connection not aimed.
- CB-011 Super Agent tier: design-first (not built).
- R8/minify: not enabled (upstream off; no install test).
- arm32 native libs: wontfix-by-device (this host is 64-bit-only).
- Total Commander: absent on Pixel (install is Douglas's tap).

Carried over from the previous digest build (unchanged): Superuser broker invocation (signer mismatch), house-key signing of the main package continuity, MCP 29 vs 24, Muse Code reviewer path, App Manager / archive execution.

## Verification performed

- badging shows versionCode 500; signer cert SHA-256 c015e1612…; zipalign PASS; apksigner PASS; builder-identity asset inside the APK names c015e1612… and contains no ed4e81dd occurrence.
