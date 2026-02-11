package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfpa extends dfoc {
    public static volatile dfpa a;
    private static final Object b = new Object();
    private final dfoz e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfpa() {
        super("RbmSpecificRcsOverrides__");
        this.e = new dfoz(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a() {
        synchronized (b) {
            if (a == null) {
                a = new dfpa();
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
