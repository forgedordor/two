package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfpq extends dfoc {
    private static volatile dfpq a;
    private static final Object b = new Object();
    private final dfpp e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfpq() {
        super("SmsSharing__");
        this.e = new dfpp(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfpq a() {
        if (a == null) {
            c();
        }
        return a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c() {
        synchronized (b) {
            if (a == null) {
                a = new dfpq();
                a.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d() {
        return ((Boolean) a().e.a.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean n() {
        return ((Boolean) a().e.b.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean o() {
        return ((Boolean) a().e.c.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean p() {
        return ((Boolean) a().e.d.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfpp dfppVar = this.e;
        return ekgb.u(dfppVar.a, dfppVar.b, dfppVar.c, dfppVar.d);
    }
}
