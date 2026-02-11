package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzfj {
    private static final dzfj b;
    private static volatile boolean c;
    private static volatile dzfj d;
    public final dzfk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dzfj dzfjVar = new dzfj(new dzfi());
        b = dzfjVar;
        c = true;
        d = dzfjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzfj(dzfk dzfkVar) {
        dzfkVar.getClass();
        this.a = dzfkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dzfj a() {
        if (d == b && c) {
            c = false;
            ekrd ekrdVar = (ekrd) dzfq.a.j();
            ekrdVar.Z(Math.random() < 0.01d ? eksk.FULL : eksk.NONE);
            ((ekrd) ekrdVar.h("com/google/android/libraries/performance/primes/Primes", "get", 179, "Primes.java")).q("Primes not initialized, returning default (no-op) Primes instance which will ignore all calls. Please call Primes.initialize(...) before using any Primes API.");
        }
        return d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static synchronized void d(dzfj dzfjVar) {
        if (d != b) {
            ((ekrd) ((ekrd) dzfq.a.e()).h("com/google/android/libraries/performance/primes/Primes", "cache", 139, "Primes.java")).q("Primes cached more than once. This call will be ignored.");
        } else {
            d = dzfjVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i() {
        return d != b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dzqg b() {
        return this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dzub c() {
        return this.a.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(dzfh dzfhVar) {
        f(dzfhVar, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(dzfh dzfhVar, feeg feegVar) {
        this.a.e(dzfhVar, feegVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(dzrm dzrmVar) {
        this.a.f(dzrmVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(dzub dzubVar, dzfh dzfhVar, dzua dzuaVar) {
        this.a.i(dzubVar, dzfhVar, null, dzuaVar);
    }
}
