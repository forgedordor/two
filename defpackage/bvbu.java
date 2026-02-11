package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvbu extends dqsi {
    public static final String[] a = {"verified_sms_senders.sender_id", "verified_sms_senders.brand_id"};
    public static final bvbj b;
    public static final int[] c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new ekgi().c();
        new ekgi().c();
        b = new bvbj();
        c = new int[]{29110};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bvbd a() {
        bvbe bvbeVar = new bvbe();
        bvbeVar.aF();
        return bvbeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dqsy b() {
        return dqru.e("$primary");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String c(String str) {
        StringBuilder sb = new StringBuilder();
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("sender_id TEXT PRIMARY KEY");
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append("brand_id TEXT");
        sb.insert(0, a.a(str, "CREATE TABLE ", " ("));
        sb.append(");");
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String[] d() {
        return (String[]) new ArrayList().toArray(new String[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(dqsy dqsyVar) {
        dqsyVar.v(c("verified_sms_senders"));
        for (String str : d()) {
            dqsyVar.v(str);
        }
    }
}
