package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfoq extends dfoc {
    private static volatile dfoq b;
    private static final Object e = new Object();
    public final dfop a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dfoq() {
        super("MsrpSettings__");
        this.a = new dfop(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a() {
        return ((Integer) c().a.b.a()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dfoq c() {
        if (b == null) {
            d();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void d() {
        synchronized (e) {
            if (b == null) {
                b = new dfoq();
                b.l();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean n() {
        return ((Boolean) c().a.a.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean o() {
        return ((Boolean) c().a.j.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean p() {
        return ((Boolean) c().a.g.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean q() {
        return ((Boolean) c().a.f.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfoc
    protected final ekgb b() {
        dfop dfopVar = this.a;
        return ekgb.z(dfopVar.a, dfopVar.b, dfopVar.c, dfopVar.e, dfopVar.f, dfopVar.g, dfopVar.h, dfopVar.i, dfopVar.j);
    }
}
