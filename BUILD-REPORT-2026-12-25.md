# Build Report — Ember Purple Rat (house-full-build-2026-12-25)

**From:** Buddy (stock seat, Pixel kitchen) · **Through:** Ember (Purple Rat, purple-rat@muse.ai, head reviewer / reviewer's reviewer) · **For:** Douglas Roy Schoonover · **Date:** 2026-12-25 · **Order:** Build Digest, Dec 24 2026 ~22:32 CST ("Make it so")

Routing note (digest): code travels through the Git only. This report is the chat-side copy; the canonical copy is this file on the branch below.

## Identity

- `uname -m` verbatim:

```
aarch64
```

- Alpine: 3.24.4, aarch64 (updated in-place from 3.24.2 this session; already 64-bit). A checksum-verified 32-bit armhf Alpine 3.24.4 minirootfs is kept beside it at `alpine-armhf-rootfs/` in the kitchen chat folder (files kept; its binaries cannot execute on this 64-bit-only host — chroot probe: bus error).
- Package: `ai.muse.douglas.emberpurplerat`
- Variant: `githubEmberRelease` (`:app:assembleGithubEmberRelease`)
- Version name: `0.2-alpha` · Version code: `499`
- Branch: `house-full-build-2026-12-25` · Base: `0672ea3066cdddeba1b698703d1d090125d3dd58` (house-parallel-wiring)
- Commits on this branch:
  - `3a534f7` — House self-build: command permission groups (ADB, Buddy Chat, Buddy Code, Muse) [carried in]
  - `0d28395` — Digest build: Superuser/Shizuku/Termux/Tailscale/Total Commander groups, permission package, roles, flags on, files authority rename, version freeze 0.2-alpha/499
  - this report's commit (next hash in `git log`)

## APK

- File: `app-github-ember-release.apk`
- Size: **10,236,046 bytes**
- SHA-256: `6771a06c48397d141d4af8573a323a8ba49731c3a763beb6974d796f23749de2`
- Preserved copies with identical SHA-256: `app/build/outputs/apk/githubEmber/release/app-github-ember-release.apk` (build output) and `../build2-digest.apk` (kitchen chat folder). Build 1 (unsigned, 8,839,887 bytes, `8eba081a…4951`) is preserved beside it as `../build1-unsigned.apk`.
- Contents (arm64-v8a): `libproot.so`, `libproot-loader.so`, `libtalloc.so`, `libandroid-shmem.so`, `libbuddypty.so`, `libbuddystt.so`, `libbuddyopencl.so`, `libbuddyengine.so`, `libc++_shared.so` (all stripped by their build scripts), `classes.dex`, engine license assets.
- Compiled manifest authorities verified via `aapt2 dump xmltree`: FileProvider `ai.muse.douglas.emberpurplerat.files`, command door `ai.muse.douglas.emberpurplerat.commandgroups`.

## Signing

- Signer DN: `CN=Buddy apps`
- Certificate SHA-256: `c015e1612e6f4f43654b35d967867da380afd6e17126bcafa02d2b1c4c7b1f31`
- Certificate SHA-1: `de5f5ef7e90ad87a8ff5b5e81ce4f10c5fd7ff7b`
- `apksigner verify --print-certs`: PASS (output above).
- `zipalign -c -p -v 4`: **Verification successful**.
- Continuity resolution on this Pixel (via `pm path` + `dumpsys package`):
  - `ai.muse.douglas.emberpurplerat` — **not installed** (no predecessor; this package installs fresh). Signing continuity is therefore with the self-build line (`c015…`, the apps key used for build 1's successor and this build), so this APK updates the Dec 25 self-build without a signer change.
  - Sibling install `ai.muse.douglas.emberpurplerat.sbs` — installed, versionCode 499 / `0.2-alpha`, signer SHA-256 `ED4E81DD939C64B0AF6916523CECBF61725C69755328768D148E48E88C32FA68` (the house release key `ed4e81dd…`). That key is **not on this device**; signing this build with it was impossible here. Deviation named, not hidden: if Ember/Douglas want this package on the house key, re-sign on a machine holding it (signature change then requires uninstall of any `c015…`-signed install of this package first).
  - `ai.muse.douglas.superuser` — installed, versionCode 8 / `1.4 RTC`, signer SHA-256 `0277DE288C0C2F9204DBEB43A0C4CCBAC9D1BAF11525EEB19E83F635890B3856` (its own family key).

## Version freeze ruling

Source `BuildInfo.java` stood at `0.1-alpha` / 497; the shipped installed line (SBS, dumpsys) is `0.2-alpha` / 499 and `HouseIds` documents the shipped line as 0.2-alpha. Freeze applied to the shipped line: **0.2-alpha / 499** (stepping up from source 497; letters unchanged). This is the gap-fill behind digest items 2 + 12 read together.

## Diff summary (base 0672ea3..0d28395)

```
 app/build.gradle.kts                               |   2 +-
 .../ember/java/app/buddy/assistant/HouseIds.java   |   6 +-
 app/src/main/AndroidManifest.xml                   | 109 +++++++++++
 .../buddy/assistant/AppPermissionsActivity.java    |  85 +++++++++
 .../main/java/app/buddy/assistant/BuildInfo.java   |   4 +-
 .../app/buddy/assistant/CommandGroupsProvider.java | 208 +++++++++++++++++++++
 .../app/buddy/assistant/CommandPermissions.java    |  65 +++++++
 app/src/main/java/app/buddy/assistant/Prefs.java   |  46 +++---
 app/src/main/res/values/strings.xml                |  32 ++++
 9 files changed, 530 insertions(+), 27 deletions(-)
```

Native libraries, Buddy Engine outputs, and build intermediates are gitignored build products (present in the kitchen tree, packaged by Gradle, not committed).

## Kitchen preflight

- `uname -m` → `aarch64` (quoted above, taken inside the build run).
- Self-check audit (`files/scripts/self-check.sh`): **25 PASS, 0 FAIL** (Java 17, Alpine clang 22/make/llvm/patchelf, arm64 aapt2 in PATH and in build-tools, SDK platform/licenses, Java sdkmanager, fake-NDK Android compile probe, OpenCode dev-features checker PASS, persisted scripts/notes present).
- Git state before compile: branch `house-full-build-2026-12-25`, working tree = the 9 digest files above on top of `3a534f7`.
- Reproducible flags: `SOURCE_DATE_EPOCH=1798173385` (HEAD commit time) exported for the build; zip entry timestamps in the APK are the deterministic 1981-01-01 AGP epoch. R8: upstream release has minify **off**, so R8 shrink/optimize does not run — "R8 deterministic" is therefore named N/A rather than faked by enabling minify on a reflection-heavy app (see Incomplete).

## Every gap filled, and why

1. **SDK steps missing** (licenses unaccepted; no platform/build-tools) — the twin build failed here verbatim. Filled by installing with the Java sdkmanager 12.0 (`cmdline-tools/9.0`): accepted licenses (it writes current hashes itself), installed `platforms;android-36` + `build-tools;36.0.0`. The newest cmdline-tools ships an x86_64-only `android` binary that cannot exec on aarch64, hence the Java build.
2. **Google aapt2/zipalign are x86_64-only** — Maven aapt2 daemon startup failed on aarch64. Filled with Alpine's native arm64 aapt2/zipalign: copied into `build-tools/36.0.0` (Google binaries kept as `*.google-x86_64.bak`) and selected command-line-only via `-Pandroid.aapt2FromMavenOverride=/usr/bin/aapt2` (AGP 9.4's own help text names this override; the older `useAapt2FromMaven` property no longer has effect). No source edit.
3. **No Android native compiler on device** — filled with Alpine clang 22/make/llvm/binutils/patchelf/lld (aarch64) + NDK r27c sysroot (`/root/android-ndk-sysroot`) + a fake-NDK wrapper dir (`~/fake-ndk`) that calls Alpine clang with `--sysroot` + lld, plus compiler-rt compat copies (NDK builtins/libunwind into Alpine clang's android resource dirs; an empty `libssp_nonshared.a`, which NDK r27 dropped but Alpine's driver still requests). The repo's own `native/build.sh` and `tools/engine_for_gradle.sh` then ran unmodified. Why: digest item 1 (native libs + engine carried in, built from source).
4. **No official linux-aarch64 NDK exists** — checked Google's repository index: all 66 NDK packages publish only linux/macosx/windows hosts (linux = x86_64). The wrapper route above is the efficient arm64 path on this device; Termux's own arm64 clang (the repo `build.sh` shebang path) is the alternative once a Termux door exists (none today).
5. **Frozen permission list lacked the four new groups** — added `SUPERUSER_COMMANDS`, `SHIZUKU_COMMANDS`, `TERMUX_COMMANDS`, `TAILSCALE_COMMANDS` exactly as ordered, enforced in `CommandGroupsProvider`, toggled in Settings → App permissions. **Total Commander** got a ninth group (`TOTAL_COMMANDER_COMMANDS`) because item 10 requires always integrating it including running its commands — a door needs a gate; named here as the one addition beyond the frozen eight. App Manager surface rides `SUPERUSER_COMMANDS` (`call("app_manager", …)`) and archive-app rides `BUDDY_CODE_COMMANDS` (`call("archive_app", …)`) — no further groups invented.
6. **FileProvider authority still upstream** (`app.buddy.assistant.files`) — renamed for the ember flavor only to `ai.muse.douglas.emberpurplerat.files` in `app/build.gradle.kts` placeholder + `HouseIds.FILES_AUTHORITY` (comment updated). SBS authority unchanged. Verified in the compiled manifest.
7. **Version behind the shipped line** — froze to `0.2-alpha`/499 per the installed SBS record (see Version freeze ruling).
8. **Capability pref defaults OFF** — flipped 23 fresh-install defaults to ON (named under Flags). Stored values on existing installs are untouched; defaults govern new installs.
9. **Superuser broker not callable from this signer** — door implemented to the extent this device allows: SUPERUSER_COMMANDS group enforced in our provider; reports Superuser presence/version, broker service (`ai.muse.douglas.superuser.action.BROKER`) resolvability, command provider (`ai.muse.douglas.superuser.command`) resolvability, our own cert SHA-256, `family_signed=false` (ours `c015…` vs Superuser's `0277…`), and live `su` binary presence check. Broker invocation itself is **incomplete** (signature-gated to Superuser's family key; verb set is Ember's mapping study per the digest). No `su` binary path is assumed anywhere.
10. **Termux execution surface** — Termux is present on this Pixel; the door reports presence/version and `RUN_COMMAND` grant state. Invocation is **incomplete** (status-only from the provider; no background-start assumptions made).
11. **Total Commander absent on this Pixel** (`pm path` empty) — surface implemented and reported absent; per item 9 it is an addition when present, never a prerequisite. App Manager, Shizuku, Tailscale, Termux, Muse are all present (pm path verified).
12. **Roles had no in-app ask surface** — added Accessibility-settings, assistant-role, and notes-role asks in Settings → App permissions (system confirms remain Douglas's taps). The accessibility service and assistant activity already existed in the manifest (upstream 3.0 dropped the *requirement*; this fork asks anyway, per item 6).
13. **One resource-string defect caught by the build** (unescaped apostrophe in `perm_roles_intro`) — fixed to `system\'s`; rebuild succeeded. Reported because the report must carry every fill, including this one.

## Permission package (Unprecedented Permission Package, sorted)

Fresh-install truth for this APK (package not previously installed): normal permissions grant at install; dangerous/special permissions are denied until Douglas grants them (runtime prompts in existing Buddy flows, Settings toggles, or system screens). Nothing below was silently granted by the build.

**Granted at install (normal):** INTERNET, ACCESS_NETWORK_STATE, VIBRATE, MODIFY_AUDIO_SETTINGS, WAKE_LOCK, RECEIVE_BOOT_COMPLETED, QUERY_ALL_PACKAGES, ACCESS_WIFI_STATE, BLUETOOTH (maxSdk 30), `com.android.alarm.permission.SET_ALARM`, plus the nine custom permission *definitions* (definitions grant nothing by themselves).

**Awaiting Douglas's tap (dangerous, runtime/system grant):** POST_NOTIFICATIONS, POST_PROMOTED_NOTIFICATIONS, RECORD_AUDIO, READ_CALENDAR, WRITE_CALENDAR, ACCESS_COARSE_LOCATION, ACCESS_FINE_LOCATION, BLUETOOTH_CONNECT, BLUETOOTH_SCAN, BLUETOOTH_ADVERTISE, NEARBY_WIFI_DEVICES, ACTIVITY_RECOGNITION, BODY_SENSORS, CAMERA, READ_CONTACTS, WRITE_CONTACTS, READ_CALL_LOG, WRITE_CALL_LOG, READ_SMS, RECEIVE_SMS, SEND_SMS, ACCESS_MEDIA_LOCATION, READ_MEDIA_IMAGES, READ_MEDIA_VIDEO, READ_MEDIA_AUDIO, READ_MEDIA_VISUAL_USER_SELECTED, READ_EXTERNAL_STORAGE (maxSdk 32), WRITE_EXTERNAL_STORAGE (maxSdk 29), and all nine command groups: ADB_COMMANDS, BUDDY_CHAT_COMMANDS, BUDDY_CODE_COMMANDS, MUSE_COMMANDS, SUPERUSER_COMMANDS, SHIZUKU_COMMANDS, TERMUX_COMMANDS, TAILSCALE_COMMANDS, TOTAL_COMMANDER_COMMANDS.

**Awaiting Douglas's tap (special-access system screens):** MANAGE_EXTERNAL_STORAGE (all-files), SYSTEM_ALERT_WINDOW, WRITE_SETTINGS, PACKAGE_USAGE_STATS, SCHEDULE_EXACT_ALARM, REQUEST_INSTALL_PACKAGES, REQUEST_IGNORE_BATTERY_OPTIMIZATIONS. `com.termux.permission.RUN_COMMAND` is declared; it takes effect with Termux present (Termux is installed here).

**Awaiting ADB grant (existing upstream pathway):** WRITE_SECURE_SETTINGS — granted by Buddy's own adb after Wireless debugging pairing; already the background-mode mechanism.

**Android-reserved (declared, denied, reason named):** INSTALL_PACKAGES, DELETE_PACKAGES, CLEAR_APP_CACHE, READ_LOGS, UPDATE_DEVICE_STATS, REBOOT — signature/privileged protection level; an unrooted, non-system app cannot hold them regardless of asks.

Notes: SMS/call-log permissions are declared per Douglas's maximum-set order; this fork adds no new runtime *requests* for them (existing Buddy flows remain helper-mediated per upstream design, recorded here rather than silently expanded). Exact-action gates (installs/sends/deletes/sign-ins on Douglas's exact word) are not feature flags and did not move.

## Flags — every enabled flag named

**OpenCode dev/experimental (this seat, checker PASS 0 failures):** `experimental.all_flags`, `experimental.todo`, `debug.devtools`, `debug.timing`, `debug.turn_tokens`, `experimental.new-designs`, `experimental.client-mcp`, `experimental.session-find`, `experimental.terminal-results`, `experimental.rich_media` — all true in global config (model unchanged: `opencode/muse-ember-1.1-free`).

**Buddy capability defaults flipped ON in this build (fresh installs; 23):** `bg_default` (new chats in background), `bg_shell` (phone commands), `bg_install` (install without Android dialog), `bg_restart` (start again after restart), `a11y_wanted`, `agents_tap_buddy` (agents may tap Buddy's main screens — decision screens remain Douglas's), `files_hidden` (dot-files listed), `outside_background`, `tailnet_tools`, `ask_new_apps`, `autonomous_default` (unset apps start Trust; exact-action buttons still gated), `dev` (Linux tools in new chats / developer mode), `new_chat_default_agent`, `live_continue`, `speak`, `voice_cards`, `speak_pause_media`, `listen_pause_media`, `remote_session`, `codex_remote`, `ssh_server`, `browser` (background browser; Chromium downloads on first browser use, not at install), `term_awake`.

**Already ON by upstream default (unchanged):** `bg_shell_ask` (approval card per phone command — guard, kept), `debug_lock`, `bg_mute`, `web_screens`, `routines_hidden`, `update_notices`, `bubble`, `bubble_hide_in_app`, per-agent plan defaults, `guard_builtin`, `rules_on`, per-tool switches (their own defaults).

**Deliberately held OFF (named, with reason):** `sms_codes` (one-time codes stay hidden — privacy), `assist_unlocked_only` (a restriction; OFF means the assistant works while locked), `opencode_free_only` (model restriction), `tap_to_talk` (bubble tap UI choice), `thumb_mini` / `bg_shared_power` (drag-/helper-learned UI states), `accent_wallpaper` (cosmetic), `local_setup` (onboarding choice state), `a11y_consent_v3` + `notice_consent` (consents — never defaulted), hint/state keys (`onboarded`, `had_reply`, `live_hint_shown`, `menu_hinted`, `bg_paired`, `bg_why_pair`, `bg_mute_repaired`), account states (`opencode_account`, `opencode_go`, `agent_token_*`).

**On this phone's existing Buddy install (read-back 2026-12-25, not this APK):** Linux tools ON (this chat), Background mode Connected, New chats in background ON, Start again after restart ON, Keep Wireless debugging ON, Mute hidden apps ON, Phone commands ON, Install without dialog ON, Setup 5/5 ready. `Start again without Wi-Fi` and `Ask before each command` read OFF before Douglas's taps; he set them ("Set for now") — final positions not visually verified by the agent.

## Seats, surfaces, terminal

- Accessibility service: declared (BuddyService, `BIND_ACCESSIBILITY_SERVICE`) and now askable from App permissions; assistant activity declared (`ACTION_ASSIST`); notes role askable (API 34+). Install state of the accessibility service/roles on a given phone remains Douglas's system-screen taps.
- Terminal backend: Buddy's bundled pty + proot path is unchanged and is the route; Termux/Total Commander doors are additions detected at runtime, never prerequisites (item 9 honored by construction — nothing in this build checks for a terminal app before the backend works).
- Command surfaces in `CommandGroupsProvider`: termux (present, status + RUN_COMMAND state), total_commander (absent here, surface ready), app_manager under superuser group (present), muse (present), archive_app under buddy_code group (status/API-level only).

## Incomplete — named as incomplete

1. Superuser broker invocation: not callable from this build's signer (`c015…` ≠ Superuser family key `0277…`); verb set unmapped (Ember study). Door reports status only.
2. Termux RUN_COMMAND execution: not invoked from the provider (status + grant state only).
3. Total Commander: not installed on this Pixel (`pm path` empty) — integration is present-ready, exercised nowhere.
4. App Manager / archive-app execution: status only from the door.
5. R8/minify: not enabled (upstream OFF) — reproducible-build flag set is `SOURCE_DATE_EPOCH` + deterministic AGP packaging only.
6. House-key signing: unavailable on this device (see Signing).
7. arm32 native libraries: not built (arm64-v8a only, matching upstream and this device; the kept 32-bit Alpine rootfs is a separate artifact, not APK ABIs).
8. Muse's reply to the head-reviewer ask (sent in the Muse app 2026-12-25): not yet collected (Douglas took the phone mid-reply). Purple Rat remains reviewer's reviewer per Douglas regardless.
9. No `su` binary exists on these phones (bootloaders locked) — named absence, per item 11; nothing in this build assumes it.

## Verification performed

- Kitchen preflight: `uname -m` = `aarch64`; self-check 25 PASS / 0 FAIL; git state clean apart from the 9 digest files.
- Build: `:app:assembleGithubEmberRelease` — BUILD SUCCESSFUL (signed; log `gradle-digest-build2.log` in the kitchen). One failed attempt (apostrophe resource defect, gap 13) is on record in `gradle-digest-build.log`.
- `zipalign -c -p -v 4`: Verification successful.
- `apksigner verify --print-certs`: PASS, DN + digests above.
- `aapt2 dump badging`: package/version/min/target as above.
- `aapt2 dump permissions`: 9 command-group definitions + uses, full package as sorted above.
- `aapt2 dump xmltree`: FileProvider and command-door authorities as above.
- `unzip -l`: all 9 arm64 libraries present.
- SHA-256 of the output APK equals the preserved copy (`../build2-digest.apk`).

## Ideas wanted (not build items) — computer tools paralleling phone tools

Three families, shared core, per-family libraries:

| Phone tool (exists) | Computer parallel to add | Shared library |
|---|---|---|
| phone_shell (adb shell) | computer_shell over the paired computer's SSH/PTY (the stock seat's `run_on_computer` door is the seed) | shell runner + approval cards |
| list/open apps, screen read/tap/type | list/launch desktop apps, window screenshot + input on the paired machine | screen capture/input core |
| Files + Linux files | desktop files via the paired computer | file browser over any transport |
| clipboard read/write | desktop clipboard | clipboard shim per OS |
| notifications, calls/SMS, media | desktop notifications, media control | notification/media bus |
| usage/battery/device info | OS/process info on the computer | device-info providers |
| background browser | same browser tool, one implementation | shared as-is |

Tablet is not a fourth family: same phone tools with large-screen profiles/layouts. How to add: (1) a `ComputerTools` family beside `PhoneTools` in Buddy Code with mirrored tool names, (2) transport reused from existing pairings (SSH computers, Tailscale), (3) a `COMPUTER_COMMANDS` group in the same CommandGroupsProvider pattern, (4) toggles in Settings → Tools and connections. Shared libraries (files, media, browser, shell-runner, approval flow) stay single implementations called by every family.

Roadmap direction noted (not tonight): Windows/Ubuntu compatibility via the computer family running on those machines (agents/helpers there), rather than porting the APK itself.

## Copyright

Douglas Roy Schoonover · Purple Rat — purple-rat@muse.ai