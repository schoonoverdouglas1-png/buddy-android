package app.buddy.assistant;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;

/**
 * Command groups: the four doors other house seats (Buddy Chat, Buddy Code, Muse, Ember) may be
 * granted, one group at a time, from Settings -> App permissions. Each group is a custom dangerous
 * permission defined in the manifest under this app's own applicationId, so the sbs variant gets
 * its own prefixed set. The matching door is CommandGroupsProvider, which enforces the group's
 * permission on every caller that is not this app itself.
 */
final class CommandPermissions {
    static final String ADB = "ADB_COMMANDS";
    static final String BUDDY_CHAT = "BUDDY_CHAT_COMMANDS";
    static final String BUDDY_CODE = "BUDDY_CODE_COMMANDS";
    static final String MUSE = "MUSE_COMMANDS";

    /** Provider call() method names, one per group. */
    static final String[] KEYS = {"adb", "buddy_chat", "buddy_code", "muse"};
    static final String[] SUFFIXES = {ADB, BUDDY_CHAT, BUDDY_CODE, MUSE};
    static final int[] LABELS = {R.string.perm_group_adb, R.string.perm_group_buddy_chat,
            R.string.perm_group_buddy_code, R.string.perm_group_muse};

    private CommandPermissions() {
    }

    static String permission(Context c, String suffix) {
        return c.getPackageName() + ".permission." + suffix;
    }

    static boolean granted(Context c, String suffix) {
        return c.checkSelfPermission(permission(c, suffix)) == PackageManager.PERMISSION_GRANTED;
    }

    static String suffixForKey(String key) {
        if (key == null) return null;
        for (int i = 0; i < KEYS.length; i++) if (KEYS[i].equals(key)) return SUFFIXES[i];
        return null;
    }

    /** True when the calling UID may use this group: itself, or granted the group's permission. */
    static boolean callerGranted(Context c, int callingUid, int callingPid, String suffix) {
        if (callingUid == Process.myUid()) return true;
        return c.checkPermission(permission(c, suffix), callingUid, callingPid)
                == PackageManager.PERMISSION_GRANTED;
    }
}