package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccfu extends dqsi {
    public static final String[] a = {"mls_group_states.identity_id", "mls_group_states.group_id", "mls_group_states.epoch_data"};
    public static final ccfd b;
    public static final int[] c;
    public static final int[] d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new ekgi().c();
        new ekgi().c();
        b = new ccfd();
        c = new int[]{60570};
        d = new int[]{60660, 60670};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dqsy a() {
        return dqru.e("$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(int i, String str) {
        StringBuilder sb = new StringBuilder();
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("identity_id TEXT NOT NULL");
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("group_id TEXT NOT NULL");
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("epoch_data BLOB NOT NULL");
        sb.insert(0, a.a(str, "CREATE TABLE ", " ("));
        sb.append(", PRIMARY KEY (identity_id,group_id));");
        if (i < 60660 || i >= 60670) {
            return sb.toString();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(dqsy dqsyVar, int i) {
        String strB = b(i, "mls_group_states");
        if (strB == null) {
            return;
        }
        dqsyVar.v(strB);
        for (String str : d()) {
            dqsyVar.v(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String[] d() {
        return (String[]) new ArrayList().toArray(new String[0]);
    }
}
