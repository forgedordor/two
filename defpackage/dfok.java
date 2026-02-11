package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfok extends dfoc {
    private static volatile dfok b;
    private static final Object e = new Object();
    public final dfoj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfok() {
        super("Etouffee__");
        this.a = new dfoj(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfok a() {
        if (b == null) {
            c();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void c() {
        synchronized (e) {
            if (b == null) {
                b = new dfok();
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
