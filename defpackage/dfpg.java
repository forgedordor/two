package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfpg extends dfoc {
    private static volatile dfpg b;
    private static final Object e = new Object();
    public final dfpf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfpg() {
        super("RcsGroupManagementFlags__");
        this.a = new dfpf(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfpg a() {
        if (b == null) {
            c();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c() {
        synchronized (e) {
            if (b == null) {
                b = new dfpg();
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
        return ((Boolean) a().a.c.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfpf dfpfVar = this.a;
        return ekgb.t(dfpfVar.a, dfpfVar.b, dfpfVar.c);
    }
}
