package app.buddy.assistant;

import android.content.Context;
import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * The Commons Ledger (CB-010): an append-only per-member audit log — timestamp, member/token name,
 * tool, and the allow/ask/block decision; no tokens, no argument contents. Rendered read-only for the Captain.
 */
final class AuditLog {
    private AuditLog() {
    }

    /** Append one entry: {ts, member, tool, decision}. */
    static void record(Context c, String member, String tool, String decision) {
        try {
            File f = new File(c.getFilesDir(), "auditlog.jsonl");
            FileOutputStream o = new FileOutputStream(f, true);
            JSONObject e = new JSONObject();
            e.put("ts", System.currentTimeMillis());
            e.put("member", member);
            e.put("tool", tool);
            e.put("decision", decision);
            o.write(e.toString().getBytes(StandardCharsets.UTF_8));
            o.write('\n');
            o.close();
        } catch (Exception ignored) {
        }
    }

    /** The entries, oldest first (the read-only view). */
    static List<JSONObject> entries(Context c) {
        List<JSONObject> out = new ArrayList<>();
        try {
            File f = new File(c.getFilesDir(), "auditlog.jsonl");
            if (!f.exists()) return out;
            for (String l : new String(java.nio.file.Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8).split("\n")) {
                if (l.trim().isEmpty()) continue;
                out.add(new JSONObject(l));
            }
        } catch (Exception ignored) {
        }
        return out;
    }
}
