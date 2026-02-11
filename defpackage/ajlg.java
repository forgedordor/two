package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajlg {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r1v0 int) != (1 int)) ? (wrap:java.lang.String:?: TERNARY null = ((r1v0 int) != (2 int)) ? ("REQUIRES_SIMPLE") : ("DISABLED")) : ("ENABLED") */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String a(int i) {
        return i != 1 ? i != 2 ? "REQUIRES_SIMPLE" : "DISABLED" : "ENABLED";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(int i) {
        return i != 2;
    }
}
