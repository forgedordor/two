package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfoi extends dfoc {
    private static volatile dfoi b;
    private static final Object e = new Object();
    public final dfoh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfoi() {
        super("DiagnosticSettings__");
        this.a = new dfoh(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfoi a() {
        if (b == null) {
            c();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c() {
        synchronized (e) {
            if (b == null) {
                b = new dfoi();
                b.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d() {
        return ((Boolean) a().a.d.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfoh dfohVar = this.a;
        return ekgb.v(dfohVar.a, dfohVar.b, dfohVar.c, dfohVar.d, dfohVar.e);
    }
}
