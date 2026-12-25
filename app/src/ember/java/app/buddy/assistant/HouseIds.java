package app.buddy.assistant;

/**
 * House identity constants — EMBER flavor (app/src/ember/...).
 *
 * Applied Dec 24, 2026, on branch house-parallel-wiring (prepared set of the
 * same day). These are exactly the identifier values the shipped
 * Ember Purple Rat 0.2-alpha carries today (inherited from upstream Buddy),
 * so the ember variant stays behavior-identical to 0.2-alpha. The call sites
 * that used to hold these strings as literals now read them from here
 * (see PATCHSET-rename-to-constants.md), which is what lets the sbs flavor
 * carry a different set without forking the code.
 *
 * FILES_AUTHORITY was renamed Dec 25, 2026 (Douglas order, build digest item 10) from the
 * shipped app.buddy.assistant.files to ai.muse.douglas.emberpurplerat.files; update the
 * comment above accordingly: the ember variant no longer carries that one shipped value.
 *
 * FILES_AUTHORITY must match manifestPlaceholders["filesAuthority"] for the
 * ember flavor in app/build.gradle.kts.
 */
final class HouseIds {
    static final String FILES_AUTHORITY = "ai.muse.douglas.emberpurplerat.files";

    static final String ACTION_RESUME = "app.buddy.assistant.RESUME";
    static final String ACTION_END_LIVE = "app.buddy.assistant.END_LIVE";
    static final String ACTION_STOP_CONTROL = "app.buddy.assistant.STOP_CONTROL";
    static final String ACTION_SHOW_BUBBLE = "app.buddy.assistant.SHOW_BUBBLE";
    static final String ACTION_RESUME_HIDDEN = "app.buddy.assistant.RESUME_HIDDEN";
    static final String ACTION_CANCEL_LINUX_FILES = "app.buddy.assistant.CANCEL_LINUX_FILES";
    static final String ACTION_SCHEDULE = "app.buddy.assistant.SCHEDULE";
    static final String ACTION_CARD = "app.buddy.assistant.CARD";
    static final String ACTION_STOP_RUNS = "app.buddy.assistant.STOP_RUNS";
    static final String ACTION_MUTE_UPDATES = "app.buddy.assistant.MUTE_UPDATES";
    static final String ACTION_SHORTCUT_TALK = "app.buddy.assistant.shortcut.TALK";
    static final String ACTION_SHORTCUT_NEW_CHAT = "app.buddy.assistant.shortcut.NEW_CHAT";
    static final String ACTION_SHORTCUT_BUBBLE = "app.buddy.assistant.shortcut.BUBBLE";
    static final String ACTION_SHORTCUT_ROUTINE = "app.buddy.assistant.shortcut.ROUTINE";

    static final String EXTRA_PROTECTED = "app.buddy.protected";

    static final String SCHEDULE_SCHEME = "buddy-auto:";
    static final String BACKUP_FOLDER = "Download/Buddy";

    private HouseIds() {
    }
}
