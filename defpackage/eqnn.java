package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqnn {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r1v0 int) != (2 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (3 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (4 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (5 int)) ? ("UNRECOGNIZED") : ("PARTICIPANT_UPDATED")) : ("PARTICIPANT_DELETED")) : ("PARTICIPANT_CREATED")) : ("PARTICIPANT_EVENT_TYPE_UNSPECIFIED") */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String a(int i) {
        return i != 2 ? i != 3 ? i != 4 ? i != 5 ? "UNRECOGNIZED" : "PARTICIPANT_UPDATED" : "PARTICIPANT_DELETED" : "PARTICIPANT_CREATED" : "PARTICIPANT_EVENT_TYPE_UNSPECIFIED";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == 1) {
            return 3;
        }
        if (i != 2) {
            return i != 3 ? 0 : 5;
        }
        return 4;
    }
}
