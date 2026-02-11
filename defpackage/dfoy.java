package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfoy extends dfoc {
    private static volatile dfoy a;
    private static final Object b = new Object();
    private final dfox e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfoy() {
        super("RbmRichCards__");
        this.e = new dfox(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfoy a() {
        if (a == null) {
            c();
        }
        return a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c() {
        synchronized (b) {
            if (a == null) {
                a = new dfoy();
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
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfox dfoxVar = this.e;
        return ekgb.s(dfoxVar.a, dfoxVar.b);
    }
}
