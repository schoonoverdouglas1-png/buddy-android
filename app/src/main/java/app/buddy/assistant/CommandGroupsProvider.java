package app.buddy.assistant;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;

import java.io.File;
import java.security.MessageDigest;
import java.util.List;

/**
 * The command-group door. Another house seat calls call(group, null, null) with group one of
 * adb | buddy_chat | buddy_code | muse | superuser | shizuku | termux | tailscale |
 * total_commander (see CommandPermissions); a caller that is not this app must hold that
 * group's permission, granted by the user in Settings -> App permissions.
 *
 * Two extra surfaces ride existing groups (mapped Dec 24, no new groups invented for them):
 * "app_manager" is answered under the superuser group and "archive_app" under buddy_code.
 *
 * What each group reports: adb = wired/wireless debugging state + background helper;
 * seat groups = whether that seat is installed here and its version. The superuser group
 * also reports the house broker's presence and whether this app is family-signed to call it
 * (signature-gated; the verb set itself is Ember's mapping study, not invoked from here).
 * No other data is exposed: query/insert/update/delete answer nothing.
 */
public class CommandGroupsProvider extends ContentProvider {

    /** Signing certificate SHA-256 of the installed house Superuser app, from its dumpsys record. */
    private static final String SUPERUSER_CERT_SHA256 =
            "0277DE288C0C2F9204DBEB43A0C4CCBAC9D1BAF11525EEB19E83F635890B3856";

    @Override
    public boolean onCreate() {
        return true;
    }

    public Bundle call(String method, String arg, Bundle extras) {
        String surface = method;
        String key = method;
        if ("app_manager".equals(method)) {
            key = "superuser";
            surface = "app_manager";
        } else if ("archive_app".equals(method)) {
            key = "buddy_code";
            surface = "archive_app";
        }
        String suffix = CommandPermissions.suffixForKey(key);
        Bundle out = new Bundle();
        if (suffix == null) {
            out.putString("error", "unknown command group: " + method);
            return out;
        }
        int uid = Binder.getCallingUid();
        int pid = Binder.getCallingPid();
        boolean self = uid == Process.myUid();
        if (!CommandPermissions.callerGranted(getContext(), uid, pid, suffix)) {
            throw new SecurityException("command group " + key + " not granted to caller");
        }
        out.putString("group", key);
        out.putString("surface", surface);
        out.putString("permission", CommandPermissions.permission(getContext(), suffix));
        out.putBoolean("self", self);
        switch (key) {
            case "adb":
                out.putString("seat_package", getContext().getPackageName());
                out.putBoolean("seat_present", true);
                out.putInt("wired_adb_enabled", globalInt(Settings.Global.ADB_ENABLED));
                out.putInt("wireless_adb_enabled", globalInt("adb_wifi_enabled"));
                out.putBoolean("helper_alive", Background.alive(getContext()));
                out.putBoolean("can_switch_wireless", Background.canSwitchWireless(getContext()));
                break;
            case "buddy_chat":
                seat(out, "seat", "app.buddy.assistant");
                break;
            case "buddy_code":
                seat(out, "seat", "ai.muse.douglas.emberpurplerat");
                if ("archive_app".equals(surface)) {
                    out.putString("archive_surface",
                            "PackageInstaller archival (Android 15+ surface); status only from this door");
                    out.putInt("sdk_int", Build.VERSION.SDK_INT);
                }
                break;
            case "muse":
                seat(out, "seat", "com.facebook.aura");
                if (!out.getBoolean("seat_present")) seat(out, "seat", "ai.muse.douglas.musechat");
                break;
            case "superuser":
                seat(out, "seat", "ai.muse.douglas.superuser");
                superuserStatus(out);
                if ("app_manager".equals(surface)) {
                    seat(out, "surface", "io.github.muntashirakon.AppManager");
                }
                break;
            case "shizuku":
                seat(out, "seat", "moe.shizuku.privileged.api");
                out.putString("shizuku_note", "Binder access runs through the Superuser seats; see the superuser group");
                break;
            case "termux":
                seat(out, "seat", "com.termux");
                boolean runGranted =
                        getContext().checkSelfPermission("com.termux.permission.RUN_COMMAND")
                                == PackageManager.PERMISSION_GRANTED;
                out.putBoolean("run_command_granted", runGranted);
                String command = extras != null ? extras.getString("command") : null;
                if (command != null && !command.isEmpty()) {
                    if (!runGranted) {
                        out.putBoolean("executed", false);
                        out.putString("execute_error", "RUN_COMMAND not granted to this app");
                    } else {
                        try {
                            Intent run = new Intent("com.termux.RUN_COMMAND");
                            run.setClassName("com.termux", "com.termux.app.RunCommandService");
                            run.putExtra("com.termux.RUN_COMMAND.path",
                                    "/data/data/com.termux/files/usr/bin/bash");
                            run.putExtra("com.termux.RUN_COMMAND.arguments",
                                    new String[]{"-c", command});
                            run.putExtra("com.termux.RUN_COMMAND.workdir",
                                    "/data/data/com.termux/files/home");
                            run.putExtra("com.termux.RUN_COMMAND.background", true);
                            getContext().startService(run);
                            out.putBoolean("executed", true);
                        } catch (Exception e) {
                            out.putBoolean("executed", false);
                            out.putString("execute_error", String.valueOf(e.getMessage()));
                        }
                    }
                } else {
                    out.putString("termux_surface",
                            "status; pass extras command=<shell command> to execute via Termux RUN_COMMAND (background) when RUN_COMMAND is granted");
                }
                break;
            case "tailscale":
                seat(out, "seat", "com.tailscale.ipn");
                break;
            case "total_commander":
                seat(out, "seat", "com.ghisler.android.TotalCommander");
                out.putString("total_commander_note", out.getBoolean("seat_present")
                        ? "installed; command surface status only from this door"
                        : "not installed on this phone; surface ready when present, never a prerequisite");
                break;
        }
        return out;
    }

    private void superuserStatus(Bundle out) {
        PackageManager pm = getContext().getPackageManager();
        boolean broker = false;
        try {
            List<?> services = pm.queryIntentServices(
                    new Intent("ai.muse.douglas.superuser.action.BROKER"), 0);
            broker = services != null && !services.isEmpty();
        } catch (Exception ignored) {
        }
        out.putBoolean("broker_service_present", broker);
        boolean provider = false;
        try {
            provider = pm.resolveContentProvider("ai.muse.douglas.superuser.command", 0) != null;
        } catch (Exception ignored) {
        }
        out.putBoolean("command_provider_present", provider);
        String own = ownCertSha256();
        out.putString("own_cert_sha256", own);
        out.putBoolean("family_signed", SUPERUSER_CERT_SHA256.equalsIgnoreCase(own));
        out.putString("broker_verbs",
                "unmapped (Ember study); signature-gated, family-signed callers only");
        out.putBoolean("su_binary_present",
                new File("/system/bin/su").exists() || new File("/system/xbin/su").exists());
    }

    private String ownCertSha256() {
        try {
            PackageInfo info = getContext().getPackageManager().getPackageInfo(
                    getContext().getPackageName(), PackageManager.GET_SIGNING_CERTIFICATES);
            byte[] sig = info.signingInfo.getApkContentsSigners()[0].toByteArray();
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(sig);
            StringBuilder hex = new StringBuilder();
            for (byte b : digest) hex.append(String.format("%02X", b));
            return hex.toString();
        } catch (Exception e) {
            return "";
        }
    }

    private void seat(Bundle out, String prefix, String pkg) {
        try {
            PackageInfo info = getContext().getPackageManager().getPackageInfo(pkg, 0);
            out.putString(prefix + "_package", pkg);
            out.putBoolean(prefix + "_present", true);
            out.putString(prefix + "_version", info.versionName);
        } catch (Exception e) {
            out.putString(prefix + "_package", pkg);
            out.putBoolean(prefix + "_present", false);
        }
    }

    private int globalInt(String key) {
        try {
            return Settings.Global.getInt(getContext().getContentResolver(), key);
        } catch (Exception e) {
            return -1;
        }
    }

    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {
        return null;
    }

    public String getType(Uri uri) {
        return null;
    }

    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    public int update(Uri uri, ContentValues values, String selection,
                      String[] selectionArgs) {
        return 0;
    }
}