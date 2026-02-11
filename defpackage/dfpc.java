package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfpc extends dfoc {
    private static volatile dfpc b;
    private static final Object e = new Object();
    public final dfpb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfpc() {
        super("RcsCpmFlags__");
        this.a = new dfpb(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfpc a() {
        if (b == null) {
            c();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c() {
        synchronized (e) {
            if (b == null) {
                b = new dfpc();
                b.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d() {
        return ((Boolean) a().a.a.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean n() {
        return ((Boolean) a().a.d.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfpb dfpbVar = this.a;
        return ekgb.v(dfpbVar.a, dfpbVar.b, dfpbVar.c, dfpbVar.d, dfpbVar.e);
    }
}
