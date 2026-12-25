package app.buddy.assistant;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;


/**
 * The command-group door. Another house seat calls call(group, null, null) with group one of
 * adb | buddy_chat | buddy_code | muse (see CommandPermissions); a caller that is not this app
 * must hold that group's permission, granted by the user in Settings -> App permissions.
 * adb reports the wired/wireless debugging state and the background helper; the seat groups
 * report whether that seat is installed on this phone and its version. No other data is exposed:
 * query/insert/update/delete answer nothing.
 */
public class CommandGroupsProvider extends ContentProvider {

    @Override
    public boolean onCreate() {
        return true;
    }

        @Override
    public Bundle call(String method, String arg, Bundle extras) {
        String suffix = CommandPermissions.suffixForKey(method);
        Bundle out = new Bundle();
        if (suffix == null) {
            out.putString("error", "unknown command group: " + method);
            return out;
        }
        int uid = Binder.getCallingUid();
        int pid = Binder.getCallingPid();
        boolean self = uid == Process.myUid();
        if (!CommandPermissions.callerGranted(getContext(), uid, pid, suffix)) {
            throw new SecurityException("command group " + method + " not granted to caller");
        }
        out.putString("group", method);
        out.putString("permission", CommandPermissions.permission(getContext(), suffix));
        out.putBoolean("self", self);
        switch (method) {
            case "adb":
                out.putString("seat_package", getContext().getPackageName());
                out.putBoolean("seat_present", true);
                out.putInt("wired_adb_enabled", globalInt(Settings.Global.ADB_ENABLED));
                out.putInt("wireless_adb_enabled", globalInt("adb_wifi_enabled"));
                out.putBoolean("helper_alive", Background.alive(getContext()));
                out.putBoolean("can_switch_wireless", Background.canSwitchWireless(getContext()));
                break;
            case "buddy_chat":
                seat(out, "app.buddy.assistant");
                break;
            case "buddy_code":
                seat(out, "ai.muse.douglas.emberpurplerat");
                break;
            case "muse":
                seat(out, "com.facebook.aura");
                if (!out.getBoolean("seat_present")) seat(out, "ai.muse.douglas.musechat");
                break;
        }
        return out;
    }

    private void seat(Bundle out, String pkg) {
        try {
            PackageInfo info = getContext().getPackageManager().getPackageInfo(pkg, 0);
            out.putString("seat_package", pkg);
            out.putBoolean("seat_present", true);
            out.putString("seat_version", info.versionName);
        } catch (Exception e) {
            out.putString("seat_package", pkg);
            out.putBoolean("seat_present", false);
        }
    }

    private int globalInt(String key) {
        try {
            return Settings.Global.getInt(getContext().getContentResolver(), key);
        } catch (Exception e) {
            return -1;
        }
    }

        @Override
    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {
        return null;
    }

        @Override
    public String getType(Uri uri) {
        return null;
    }

        @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection,
                      String[] selectionArgs) {
        return 0;
    }
}