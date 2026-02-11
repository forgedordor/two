package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfoo extends dfoc {
    private static volatile dfoo b;
    private static final Object e = new Object();
    public final dfon a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfoo() {
        super("JibeServiceLifecyclePercents__");
        this.a = new dfon(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfoo a() {
        if (b == null) {
            c();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c() {
        synchronized (e) {
            if (b == null) {
                b = new dfoo();
                b.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfon dfonVar = this.a;
        return ekgb.w(dfonVar.a, dfonVar.b, dfonVar.c, dfonVar.d, dfonVar.e, dfonVar.f);
    }
}
