package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fmv implements fbh {
    final /* synthetic */ fmx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fmv(fmx fmxVar) {
        this.a = fmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g() {
        fmx fmxVar = this.a;
        fmxVar.p(null);
        fmxVar.n(null);
        fmxVar.t(true);
        fmxVar.n = null;
        boolean zI = jyo.i(fmxVar.f().c);
        fmxVar.q(zI ? ezm.c : ezm.b);
        faj fajVar = fmxVar.d;
        if (fajVar != null) {
            fajVar.o(!zI && fnb.a(fmxVar, true));
        }
        faj fajVar2 = fmxVar.d;
        if (fajVar2 != null) {
            fajVar2.n(!zI && fnb.a(fmxVar, false));
        }
        faj fajVar3 = fmxVar.d;
        if (fajVar3 != null) {
            fajVar3.l(zI && fnb.a(fmxVar, true));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbh
    public final void a() {
        g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    @Override // defpackage.fbh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(long j) {
        fda fdaVarD;
        fmx fmxVar = this.a;
        if (!fmxVar.A() || fmxVar.f().a().length() == 0) {
            return;
        }
        fmxVar.o = ihs.e(fmxVar.o, j);
        faj fajVar = fmxVar.d;
        if (fajVar != null && (fdaVarD = fajVar.d()) != null) {
            fmxVar.n(new ihs(ihs.e(fmxVar.m, fmxVar.o)));
            if (fmxVar.n == null) {
                ihs ihsVarD = fmxVar.d();
                ihsVarD.getClass();
                if (fdaVarD.d(ihsVarD.a)) {
                    Integer num = fmxVar.n;
                    int iIntValue = num != null ? num.intValue() : fdaVarD.a(fmxVar.m, false);
                    ihs ihsVarD2 = fmxVar.d();
                    ihsVarD2.getClass();
                    int iA = fdaVarD.a(ihsVarD2.a, false);
                    if (fmxVar.n == null && iIntValue == iA) {
                        return;
                    }
                    kew kewVarF = fmxVar.f();
                    ihs ihsVarD3 = fmxVar.d();
                    ihsVarD3.getClass();
                    fmxVar.b(kewVarF, ihsVarD3.a, false, false, fis.b, true);
                } else {
                    int iB = fmxVar.b.b(fdaVarD.a(fmxVar.m, true));
                    kel kelVar = fmxVar.b;
                    ihs ihsVarD4 = fmxVar.d();
                    ihsVarD4.getClass();
                    fit fitVar = iB == kelVar.b(fdaVarD.a(ihsVarD4.a, true)) ? fis.a : fis.b;
                    kew kewVarF2 = fmxVar.f();
                    ihs ihsVarD5 = fmxVar.d();
                    ihsVarD5.getClass();
                    fmxVar.b(kewVarF2, ihsVarD5.a, false, false, fitVar, true);
                }
                long j2 = jyo.a;
            }
        }
        fmxVar.t(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbh
    public final void c(long j) {
        fmx fmxVar;
        long j2;
        fda fdaVarD;
        fda fdaVarD2;
        fmx fmxVar2 = this.a;
        if (fmxVar2.A() && fmxVar2.c() == null) {
            fmxVar2.p(ezl.c);
            fmxVar2.w = -1;
            fmxVar2.l();
            faj fajVar = fmxVar2.d;
            if (fajVar == null || (fdaVarD2 = fajVar.d()) == null || !fdaVarD2.d(j)) {
                fmxVar = fmxVar2;
                j2 = j;
                faj fajVar2 = fmxVar.d;
                if (fajVar2 != null && (fdaVarD = fajVar2.d()) != null) {
                    int iB = fmxVar.b.b(fdaVarD.a(j2, true));
                    juo juoVar = fmxVar.f().b;
                    long jA = jyp.a(iB, iB);
                    long j3 = jyo.a;
                    kew kewVar = new kew(juoVar, jA);
                    fmxVar.j(false);
                    iqa iqaVar = fmxVar.i;
                    if (iqaVar != null) {
                        iqaVar.a(9);
                    }
                    fmxVar.c.invoke(kewVar);
                }
            } else {
                if (fmxVar2.f().a().length() == 0) {
                    return;
                }
                fmxVar2.j(false);
                long jB = fmxVar2.b(kew.b(fmxVar2.f(), null, jyo.a, 5), j, true, false, fis.b, true);
                fmxVar = fmxVar2;
                j2 = j;
                fmxVar.n = Integer.valueOf(jyo.e(jB));
            }
            fmxVar.q(ezm.a);
            fmxVar.m = j2;
            fmxVar.n(new ihs(j2));
            fmxVar.o = 0L;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbh
    public final void d() {
        g();
    }

    @Override // defpackage.fbh
    public final void e() {
    }

    @Override // defpackage.fbh
    public final void f() {
    }
}
