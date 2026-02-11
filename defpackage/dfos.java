package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfos extends dfoc {
    private static volatile dfos a;
    private static final Object b = new Object();
    private final dfor e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfos() {
        super("MultiSimSettings__");
        this.e = new dfor(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfos a() {
        if (a == null) {
            c();
        }
        return a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c() {
        synchronized (b) {
            if (a == null) {
                a = new dfos();
                a.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        return ekgb.r(this.e.a);
    }
}
