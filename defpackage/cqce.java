package defpackage;

/* compiled from: PG */
@Deprecated
/* loaded from: classes3.dex */
public final class cqce {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/common/Logger");
    public final String b;
    private final cqbs c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private cqce(String str, cqbs cqbsVar) {
        this.b = str;
        this.c = cqbsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static cqce f(String str, final Class cls) {
        return new cqce(str, new cqbs() { // from class: cqcc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqbs
            public final void a(StringBuilder sb) {
                sb.append(cls.getSimpleName());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static cqce g(String str, final String str2) {
        return new cqce(str, new cqbs() { // from class: cqcd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqbs
            public final void a(StringBuilder sb) {
                sb.append(str2);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cqbd u(int i) {
        ThreadLocal threadLocal = cqbd.a;
        cqbd cqbdVar = (cqbd) threadLocal.get();
        if (cqbdVar == null) {
            cqbdVar = new cqbd();
            threadLocal.set(cqbdVar);
        } else {
            cqbdVar.r();
        }
        cqbdVar.t(i, this.b, this.c);
        return cqbdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final cqbd a() {
        return u(3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final cqbd b() {
        return u(6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final cqbd c() {
        return u(4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final cqbd d() {
        return u(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final cqbd e() {
        return u(5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekrd h() {
        ekrd ekrdVar = (ekrd) a.g();
        ekrdVar.X(eksq.a, this.b);
        return ekrdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekrd i() {
        ekrd ekrdVar = (ekrd) a.h();
        ekrdVar.X(eksq.a, this.b);
        return ekrdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekrd j() {
        ekrd ekrdVar = (ekrd) a.i();
        ekrdVar.X(eksq.a, this.b);
        return ekrdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekrd k() {
        ekrd ekrdVar = (ekrd) a.j();
        ekrdVar.X(eksq.a, this.b);
        return ekrdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void l(String str) {
        cqca.c("BugleBattery", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void m(String str) {
        cqbd cqbdVarA = a();
        cqbdVarA.I(str);
        cqbdVarA.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void n(String str) {
        cqbd cqbdVarB = b();
        cqbdVarB.I(str);
        cqbdVarB.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void o(String str, Throwable th) {
        cqbd cqbdVarB = b();
        cqbdVarB.I(str);
        cqbdVarB.s(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void p(String str) {
        cqbd cqbdVarC = c();
        cqbdVarC.I(str);
        cqbdVarC.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void q(String str) {
        cqbd cqbdVarD = d();
        cqbdVarD.I(str);
        cqbdVarD.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void r(String str) {
        cqbd cqbdVarE = e();
        cqbdVarE.I(str);
        cqbdVarE.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void s(String str, Throwable th) {
        cqbd cqbdVarE = e();
        cqbdVarE.I(str);
        cqbdVarE.s(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final boolean t(int i) {
        return cqca.q(this.b, i);
    }
}
