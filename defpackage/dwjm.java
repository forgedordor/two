package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwjm {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r1v0 int) != (1 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (2 int)) ? ("GROUP_ID") : ("CONTACT_ID")) : ("UNKNOWN") */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String a(int i) {
        return i != 1 ? i != 2 ? "GROUP_ID" : "CONTACT_ID" : "UNKNOWN";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(int i) {
        if (i != 1) {
            return i != 2 ? 1 : 3;
        }
        return 2;
    }
}
