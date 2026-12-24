package app.buddy.assistant;

/**
 * House identity constants — SBS flavor (app/src/sbs/...).
 *
 * Applied Dec 24, 2026, on branch house-parallel-wiring (prepared set of the
 * same day). These are the rename values verified on the built
 * SBS APK of Dec 21, 2026 (receipt: EmberPurpleRat-0.2-alpha-SBS-2026-12-21),
 * which that day were applied as hand edits and then reverted, so they never
 * reached source. As a flavor source set they are permanent: the sbs variant
 * builds from committed source, reproducibly.
 *
 * FILES_AUTHORITY must match manifestPlaceholders["filesAuthority"] for the
 * sbs flavor in app/build.gradle.kts.
 *
 * One value is pattern-derived, not receipt-verbatim: EXTRA_PROTECTED. The
 * Dec 21 receipt records the extras key "app.buddy.protected" renamed under
 * the SBS prefix without spelling the result; the value below follows the
 * receipt's stated pattern and must be checked against the SBS APK at
 * apply time (see the deliverable's GAP list).
 */
final class HouseIds {
    static final String FILES_AUTHORITY = "ai.muse.douglas.emberpurplerat.sbs.files";

    static final String ACTION_RESUME = "ai.muse.douglas.emberpurplerat.sbs.RESUME";
    static final String ACTION_END_LIVE = "ai.muse.douglas.emberpurplerat.sbs.END_LIVE";
    static final String ACTION_STOP_CONTROL = "ai.muse.douglas.emberpurplerat.sbs.STOP_CONTROL";
    static final String ACTION_SHOW_BUBBLE = "ai.muse.douglas.emberpurplerat.sbs.SHOW_BUBBLE";
    static final String ACTION_RESUME_HIDDEN = "ai.muse.douglas.emberpurplerat.sbs.RESUME_HIDDEN";
    static final String ACTION_CANCEL_LINUX_FILES = "ai.muse.douglas.emberpurplerat.sbs.CANCEL_LINUX_FILES";
    static final String ACTION_SCHEDULE = "ai.muse.douglas.emberpurplerat.sbs.SCHEDULE";
    static final String ACTION_CARD = "ai.muse.douglas.emberpurplerat.sbs.CARD";
    static final String ACTION_STOP_RUNS = "ai.muse.douglas.emberpurplerat.sbs.STOP_RUNS";
    static final String ACTION_MUTE_UPDATES = "ai.muse.douglas.emberpurplerat.sbs.MUTE_UPDATES";
    static final String ACTION_SHORTCUT_TALK = "ai.muse.douglas.emberpurplerat.sbs.shortcut.TALK";
    static final String ACTION_SHORTCUT_NEW_CHAT = "ai.muse.douglas.emberpurplerat.sbs.shortcut.NEW_CHAT";
    static final String ACTION_SHORTCUT_BUBBLE = "ai.muse.douglas.emberpurplerat.sbs.shortcut.BUBBLE";
    static final String ACTION_SHORTCUT_ROUTINE = "ai.muse.douglas.emberpurplerat.sbs.shortcut.ROUTINE";

    static final String EXTRA_PROTECTED = "ai.muse.douglas.emberpurplerat.sbs.protected";

    static final String SCHEDULE_SCHEME = "ember-sbs-auto:";
    static final String BACKUP_FOLDER = "Download/EmberPurpleRatSBS";

    private HouseIds() {
    }
}
