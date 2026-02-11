package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class atbu {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r1v0 int) != (1 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (2 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (3 int)) ? ("FINISH_WITH_FAILURE") : ("FINISH_WITH_HTTP_RESPONSE")) : ("EXECUTE_HTTP_REQUEST")) : ("START_SINGLE_HTTP_REQUEST") */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String a(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "FINISH_WITH_FAILURE" : "FINISH_WITH_HTTP_RESPONSE" : "EXECUTE_HTTP_REQUEST" : "START_SINGLE_HTTP_REQUEST";
    }
}
