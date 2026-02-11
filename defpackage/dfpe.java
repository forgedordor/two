package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfpe extends dfoc {
    private static volatile dfpe b;
    private static final Object e = new Object();
    public final dfpd a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected dfpe() {
        super("RcsFileTransfer__");
        this.a = new dfpd(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a() {
        return ((Integer) c().a.a.a()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfpe c() {
        if (b == null) {
            d();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void d() {
        synchronized (e) {
            if (b == null) {
                b = new dfpe();
                b.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean n() {
        return ((Boolean) c().a.c.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean o() {
        return ((Boolean) c().a.d.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfpd dfpdVar = this.a;
        return ekgb.u(dfpdVar.a, dfpdVar.b, dfpdVar.c, dfpdVar.d);
    }
}
