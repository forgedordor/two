package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chrx {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r1v0 int) != (2 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (3 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (4 int)) ? ("UNRECOGNIZED") : ("PROFILE_ACTION_REVOKE")) : ("PROFILE_ACTION_SHARE")) : ("PROFILE_ACTION_UNKNOWN") */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String a(int i) {
        return i != 2 ? i != 3 ? i != 4 ? "UNRECOGNIZED" : "PROFILE_ACTION_REVOKE" : "PROFILE_ACTION_SHARE" : "PROFILE_ACTION_UNKNOWN";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(int i) {
        return i - 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int c(int i) {
        if (i == 0) {
            return 2;
        }
        if (i != 1) {
            return i != 2 ? 0 : 4;
        }
        return 3;
    }
}
