package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfom extends dfoc {
    private static volatile dfom b;
    private static final Object e = new Object();
    public final dfol a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfom() {
        super("InstanceIdInProvisioning__");
        this.a = new dfol(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfom a() {
        if (b == null) {
            c();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c() {
        synchronized (e) {
            if (b == null) {
                b = new dfom();
                b.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        return ekgb.r(this.a.a);
    }
}
