package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eicl extends IllegalStateException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eicl(String str) {
        super(a(null, str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String a(String str, String str2) {
        return a.d(str == null ? "" : ": ".concat(str), str2, "Starting new trace ", " when already associated with a trace", ". For more help, see http://go/tiktok-tracing#fixing-duplicate-trace-issues");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public eicl(String str, String str2, Throwable th) {
        super(a(str, str2), th);
    }
}
