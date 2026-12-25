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

## CB-035 (every-compile fix list) and CB-037 (CB-033 study report)

CB-035 (appended to CB-LOG.md): aapt2/zipalign missing from AGP's expected toolchain (workaround: `-Pandroid.aapt2FromMavenOverride=/usr/bin/aapt2`; zipalign at /usr/bin/zipalign); cpio/gcab absent (not needed by this build); Gradle 9.8 + Java 17 present; version from BuildInfo.java (source/config seam); builder-identity signer text was wrong (fixed).

CB-037 (appended to CB-LOG.md): Gemini API / Firebase AI Logic = possible (primary door, one adapter layer serving github/fdroid/play + MCP companion; credentials stay with the Captain's account); Gemini Nano via AICore/ML Kit GenAI = possible, optional/local (device allowlists, battery/thermal quotas); embedding in the consumer Gemini app / privileged AICore binding / guaranteed Nano availability / uniform stdio MCP = not possible.

## Verification performed

- badging shows versionCode 500; signer cert SHA-256 c015e1612…; zipalign PASS; apksigner PASS; builder-identity asset inside the APK names c015e1612… and contains no ed4e81dd occurrence.

## Update — final GO closeout (2026-12-25)

- uname -m readback from a 64-bit Alpine: obtained from a downloaded 64-bit Alpine minirootfs (`alpine-minirootfs-3.22.0-aarch64.tar.gz` from dl-cdn.alpinelinux.org), extracted, chroot: `/bin/uname -m` → `aarch64`; `/bin/busybox uname -a` → aarch64; `/etc/alpine-release` → `3.22.0`. (The v2 'Cannot' line is superseded; old text kept.)
- Signer readback (installed fork), added: the installed sibling `ai.muse.douglas.emberpurplerat.sbs` (versionCode 499 / `0.2-alpha`) is signed with signer SHA-256 `ED4E81DD939C64B0AF6916523CECBF61725C69755328768D148E48E88C32FA68` (the house release key `ed4e81dd…`), per AUTOMAP/BUILD-REPORT evidence; that key is not on this device, so the in-place update of that sibling package cannot be signed from this seat — named, not faked.
- Push: branch `house-full-build-2026-12-25` pushed (head `0b5b4a47d5026566bac0ff90869c47daa27a78ba` — the CB-038 closeout commit).
- APK landing: attached to GitHub release `v0.2-alpha-house2` (name 'Ember Purple Rat — house fork builds 0.2-alpha (house2)'), asset `EmberPurpleRat-0.2-alpha-github-ember-2026-12-25.apk` (sha256 `a743437a…`), tag target commit `39d1fdc954cadf43572776dde68bd966f9984daf`.

## Update — CB-039/CB-042 fix attempt (2026-12-25)

- Captain's order (CB-039): compare vc500 vs SBS; find Android 11 parse-error cause; install vc500 on this Pixel. Captain added: FIX it so the fork's agent runs live again.
- Install: `phone_install_apk` returned "Installed: Ember Purple Rat (ai.muse.douglas.emberpurplerat). No wait_for_install is needed." (verified tool result). vc500 installed on Pixel.
- Native rebuild: `ANDROID_NDK_HOME=/root/fake-ndk bash native/build.sh` rebuilt all 7 libs cleanly (same sizes as prior rebuild). APK rebuilt with aapt2 override; BUILD SUCCESSFUL. APK sha256 unchanged `a743437a4fea903dc1c61eb917c6e94834dce9fed55ca1b391d8b3468cc8f2b3` (identical binary), signed c015e1612…, zipalign/apksigner PASS.
- CPU/throttle (CB-038): no nice, parallel. Freq samples 1.328–1.803 GHz (max 1.803), governor downclocked mid-build; no hard stop/throttle.
- Root-cause analysis (helper-stopped / hub_helper_gone): Helper.run() reports gone(-1) on any sync/start exception. Leading suspect: cross-compiled proot (236968 B, 16 KB smaller than working SBS per Ember diff; mixed NDK-r27c-CRT + Alpine clang 22.1.3 toolchain; fake-ndk sysroot) fails to start on device. Cannot exec-test Android ELF in this container.
- ember-bridge/ember-kit: not in this repo's source/history/flavor; unverified without SBS APK.
- Android 11 parse error: source unchanged for API/manifest; confirmed cause is Drive-served HTML (wrong bytes), not APK structure.
- **Not confirmed fixed**: agent run in fork not exercised from this seat. True fix likely needs Termux-native clang build or known-good native libs from the working SBS build. Blocked: no SBS APK on host, no Termux/real NDK clang here.
