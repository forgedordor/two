package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfps extends dfoc {
    public static final /* synthetic */ int b = 0;
    private static volatile dfps e;
    private static final Object f = new Object();
    public final dfpr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfps() {
        super("SocketSettings__");
        this.a = new dfpr(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long a() {
        return ((Long) c().a.a.a()).longValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfps c() {
        if (e == null) {
            d();
        }
        return e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void d() {
        synchronized (f) {
            if (e == null) {
                e = new dfps();
                e.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfpr dfprVar = this.a;
        return ekgb.u(dfprVar.a, dfprVar.b, dfprVar.c, dfprVar.d);
    }
}
