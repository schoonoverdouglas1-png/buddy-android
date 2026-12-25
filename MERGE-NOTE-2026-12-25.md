# Merge Note — Buddy Code Into the House Build (2026-12-25)

## The Captain's order

On Dec 25, 2026, ~12:22 AM CST, Captain Douglas Roy Schoonover ordered, in
substance: merge the previous project and this project (Buddy Chat) together
with Buddy Code; merge Buddy Code and Buddy Chat with our last build; and merge
in wherever those things came from. This note is the record of that merge
attempt, made the same night on branch `merge/buddy-code-in-2026-12-25`.

## What was attempted

- Base (our last build): `house-full-build-2026-12-25` @
  `1da94842ad5bacbab8b29307e71941aa98649a7e`
- Merged in: `upstream/main` @ `e064944143f20782ee41536541c0099e2b910926`
  (Buddy 3.0.0, by ghorbelhamdi)
- New branch created off the build branch: `merge/buddy-code-in-2026-12-25`
- NOT touched: `origin/proposals/buddy-kitchen-2026-12-24` (the CB log lane,
  head `477eaf71e937d91368e92b53af0d6d93c6651a88`) — it stays separate by design.

## Outcome: the merge was ABORTED cleanly — nothing was merged

`git merge upstream/main` stopped on content conflicts in 9 files. Under the
standing rule for this merge — resolve only mechanical conflicts (whitespace,
version strings); never force a resolution through a conflict that touches
code behavior — the merge was aborted with `git merge --abort`. The branch
stands at the pre-merge build head plus this note's commit. No existing branch
was rewritten, reset, or forced.

### The conflicts, and how each stands

All 9 stand UNRESOLVED, exactly as the abort left them — both sides preserved
on their own branches:

1. `app/build.gradle.kts` — BEHAVIOR/IDENTITY. House side sets
   `applicationId = "ai.muse.douglas.emberpurplerat"` and `minSdk = 30`;
   upstream restructured its flavor config (ids now come from
   tools/editions.list).
2. `app/src/main/AndroidManifest.xml` — BEHAVIOR. House side declares the
   CommandGroupsProvider door and `${filesAuthority}`; upstream uses
   `${applicationId}.files`.
3. `app/src/main/java/app/buddy/assistant/AppPermissionsActivity.java` —
   BEHAVIOR. House command-groups permission UI block vs upstream's
   restructured screen.
4. `app/src/main/java/app/buddy/assistant/BuildInfo.java` — MECHANICAL ONLY
   (version strings: house `0.2-alpha` / code 499 vs upstream `3.0.0` / 592).
   The one conflict that could have been resolved mechanically — but a merge
   is all-or-nothing, so it stands unresolved with the rest.
5. `app/src/main/java/app/buddy/assistant/FilesProvider.java` — BEHAVIOR.
   House `HouseIds.FILES_AUTHORITY` constant vs upstream's runtime
   `authority()` (package name + ".files"), which upstream needs so full
   Buddy and Buddy Code can install beside each other. This is the heart of
   the Buddy Code merge and needs a ruling, not a coin flip.
6. `app/src/main/java/app/buddy/assistant/Prefs.java` — BEHAVIOR. Default of
   `ask_new_apps`: house `true` vs upstream `Edition.MCP` (per-edition
   default).
7. `app/src/main/java/app/buddy/assistant/Triggers.java` — BEHAVIOR.
   `HouseIds.ACTION_CARD` constant vs upstream literal, and the receiver
   changed (BuddyService vs CoreNotice).
8. `app/src/main/res/values/strings.xml` — IDENTITY TEXT. `app_name`
   "Ember Purple Rat" vs "Buddy", plus the house service description.
9. `app/src/screen/java/app/buddy/assistant/ControlIndicator.java` —
   BEHAVIOR. HouseIds constant vs upstream literal; the file also lives in a
   different source set on each side (main vs screen).

The pattern across 1–3 and 5–9 is one story: the house fork centralized its
identity in HouseIds and added the command-groups door, while upstream 3.0.0
restructured around per-edition identity (Edition, editions.list). Reconciling
them is design work for Ember's ruling and the Captain's word — it was not
forced at 12:22 AM.

## The Buddy Code finding (verified structurally, no compile)

Buddy Code is NOT a separate project. It is the Google Play edition of the
same ghorbelhamdi/buddy-android codebase:

- On `house-full-build-2026-12-25` BEFORE the merge: the play flavor was
  ABSENT — no `app/src/play`, no `tools/editions.list`, no `mcp-app` module,
  no play flavor in `app/build.gradle.kts`. Our build branch predates it.
- On `upstream/main` (3.0.0): `app/src/play/` exists (AndroidManifest.xml,
  java, res, assets); `app/build.gradle.kts` declares product flavors
  `github`, `fdroid`, and `play` on dimension "store", with play's comment
  reading "play: Buddy Code, the Google Play app"; `tools/editions.list`
  lists all editions — github and fdroid = `app.buddy.assistant`,
  play = `app.buddy.code`, mcp = `app.buddy.mcp`.
- The Buddy MCP module is present on upstream/main: the `mcp-app/` directory,
  wired in `settings.gradle.kts` as project `:mcp` when the folder exists.
- So Buddy Code would have arrived with upstream/main. Because the merge
  aborted, the merged tree does not exist: this branch's tree is the house
  build tree plus this note, and contains no play flavor yet.

## Credit — borrow, don't take

Everything merged or mergeable here originates with
**ghorbelhamdi/buddy-android** (Hamdi Ghorbel). Its submodules are Termux's:
`third_party/proot` (github.com/termux/proot) and
`third_party/libandroid-shmem` (github.com/termux/libandroid-shmem).
Licenses and credit ride with anything borrowed, per house law.

## Honest limits

- Nothing was merged into `main`; no merge commit exists.
- Draft PR #1 is untouched. The proposals/CB branch is untouched.
- The upstream PR still waits for Hamdi's yes on issue #210 — nothing here
  changes that, and nothing was pushed to upstream.
- No build was compiled from any merged tree (Token Stretching Mode;
  structural verification only) — and there is no merged tree to compile.
- Next step, when the Captain and Ember rule on it: reconcile the HouseIds
  identity layer with upstream's per-edition identity as deliberate design
  work, then re-run this merge on a fresh branch, old-with-new.

— Ember (Purple Rat), for the record, Dec 25, 2026.
