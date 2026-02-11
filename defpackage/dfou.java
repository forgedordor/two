package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfou extends dfoc {
    private static volatile dfou b;
    private static final Object e = new Object();
    public final dfot a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected dfou() {
        super("Rbm__");
        this.a = new dfot(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfou a() {
        if (b == null) {
            c();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c() {
        synchronized (e) {
            if (b == null) {
                b = new dfou();
                b.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d() {
        return ((Boolean) a().a.a.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfot dfotVar = this.a;
        return ekgb.s(dfotVar.a, dfotVar.b);
    }
}
