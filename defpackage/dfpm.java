package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfpm extends dfoc {
    private static volatile dfpm b;
    private static final Object e = new Object();
    public final dfpl a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected dfpm() {
        super("SimStateTrackerSettings__");
        this.a = new dfpl(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfpm a() {
        if (b == null) {
            c();
        }
        if (b != null) {
            return b;
        }
        throw new IllegalStateException("SimStateTrackerSettings flags are not initialized!");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c() {
        synchronized (e) {
            if (b == null) {
                b = new dfpm();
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
        dfpl dfplVar = this.a;
        return ekgb.v(dfplVar.a, dfplVar.b, dfplVar.c, dfplVar.d, dfplVar.e);
    }
}
