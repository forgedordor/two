package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfow extends dfoc {
    private static volatile dfow b;
    private static final Object e = new Object();
    public final dfov a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfow() {
        super("RbmInteropVodafonePlatform__");
        this.a = new dfov(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfow a() {
        if (b == null) {
            c();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c() {
        synchronized (e) {
            if (b == null) {
                b = new dfow();
                b.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfov dfovVar = this.a;
        return ekgb.s(dfovVar.a, dfovVar.b);
    }
}
