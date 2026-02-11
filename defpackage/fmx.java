package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fmx {
    public final fdy a;
    public kel b;
    public fdap c;
    public faj d;
    public final hox e;
    public kfp f;
    public fdae g;
    public fdjx h;
    public iqa i;
    public igr j;
    public final hox k;
    public final hox l;
    public long m;
    public Integer n;
    public long o;
    public kew p;
    public final fbh q;
    public final fic r;
    public jgu s;
    public jkd t;
    private final hox u;
    private final hox v;
    private int w;
    private fjz x;
    private final hox y;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fmx() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean I() {
        return !jyo.i(f().c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean J() {
        return this.f instanceof ken;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean A() {
        return ((Boolean) this.l.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void D() {
        fdjx fdjxVar = this.h;
        if (fdjxVar != null) {
            fdil.d(fdjxVar, null, fdjz.d, new fmi(this, null), 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void G() {
        fdjx fdjxVar = this.h;
        if (fdjxVar != null) {
            fdil.d(fdjxVar, null, fdjz.d, new fml(this, null), 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void H(boolean z) {
        fdjx fdjxVar = this.h;
        if (fdjxVar != null) {
            fdil.d(fdjxVar, null, fdjz.d, new fmg(this, z, null), 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a(boolean z) {
        fda fdaVarD;
        jyi jyiVar;
        juo juoVarE;
        faj fajVar = this.d;
        if (fajVar == null || (fdaVarD = fajVar.d()) == null || (jyiVar = fdaVarD.a) == null || (juoVarE = e()) == null) {
            return 9205357640488583168L;
        }
        if (fdbq.f(juoVarE.b, jyiVar.a.a.b)) {
            return fns.a(jyiVar, this.b.a(z ? jyo.e(f().c) : jyo.a(f().c)), z, jyo.j(f().c));
        }
        return 9205357640488583168L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long b(kew kewVar, long j, boolean z, boolean z2, fit fitVar, boolean z3) {
        fda fdaVarD;
        long j2;
        fil filVar;
        boolean z4;
        boolean z5;
        iqa iqaVar;
        int i;
        faj fajVar = this.d;
        if (fajVar == null || (fdaVarD = fajVar.d()) == null) {
            return jyo.a;
        }
        kel kelVar = this.b;
        long j3 = kewVar.c;
        long jA = jyp.a(kelVar.a(jyo.e(j3)), this.b.a(jyo.a(j3)));
        int iA = fdaVarD.a(j, false);
        int iE = (z2 || z) ? iA : jyo.e(jA);
        int iA2 = (!z2 || z) ? iA : jyo.a(jA);
        fjz fjzVar = this.x;
        int i2 = (z || fjzVar == null || (i = this.w) == -1) ? -1 : i;
        jyi jyiVar = fdaVarD.a;
        if (z) {
            j2 = j3;
            filVar = null;
        } else {
            j2 = j3;
            filVar = new fil(new fik(fkc.b(jyiVar, jyo.e(jA)), jyo.e(jA), 1L), new fik(fkc.b(jyiVar, jyo.a(jA)), jyo.a(jA), 1L), jyo.j(jA));
        }
        fmd fmdVar = new fmd(z2, 1, 1, filVar, new fij(1L, 1, iE, iA2, i2, jyiVar));
        if (!fmdVar.m(fjzVar)) {
            return j2;
        }
        this.x = fmdVar;
        this.w = iA;
        fil filVarA = fitVar.a(fmdVar);
        long jA2 = jyp.a(this.b.b(filVarA.a.a), this.b.b(filVarA.b.a));
        long j4 = j2;
        if (jyo.h(jA2, j4)) {
            return j4;
        }
        boolean z6 = jyo.j(jA2) != jyo.j(j4) && jyo.h(jyp.a(jyo.a(jA2), jyo.e(jA2)), j4);
        boolean z7 = jyo.i(jA2) && jyo.i(j4);
        if (z3 && kewVar.a().length() > 0 && !z6 && !z7 && (iqaVar = this.i) != null) {
            iqaVar.a(9);
        }
        this.c.invoke(new kew(kewVar.b, jA2));
        if (!z3) {
            t(!jyo.i(jA2));
        }
        faj fajVar2 = this.d;
        if (fajVar2 != null) {
            fajVar2.i(z3);
        }
        faj fajVar3 = this.d;
        if (fajVar3 != null) {
            fajVar3.o(!jyo.i(jA2) && fnb.a(this, true));
        }
        faj fajVar4 = this.d;
        if (fajVar4 != null) {
            if (jyo.i(jA2)) {
                z4 = false;
            } else {
                z4 = false;
                if (fnb.a(this, false)) {
                    z5 = true;
                }
                fajVar4.n(z5);
            }
            z5 = z4;
            fajVar4.n(z5);
        } else {
            z4 = false;
        }
        faj fajVar5 = this.d;
        if (fajVar5 != null) {
            if (jyo.i(jA2) && fnb.a(this, true)) {
                z4 = true;
            }
            fajVar5.l(z4);
        }
        return jA2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ezl c() {
        return (ezl) this.u.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ihs d() {
        return (ihs) this.v.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final juo e() {
        fbf fbfVar;
        faj fajVar = this.d;
        if (fajVar == null || (fbfVar = fajVar.a) == null) {
            return null;
        }
        return fbfVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kew f() {
        return (kew) this.e.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        fmw fmwVar;
        jlf jlfVar;
        fmx fmxVar;
        if (fcxyVar instanceof fmw) {
            fmwVar = (fmw) fcxyVar;
            int i = fmwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fmwVar.c = i - Integer.MIN_VALUE;
            } else {
                fmwVar = new fmw(this, fcxyVar);
            }
        }
        Object objA = fmwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fmwVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            jgu jguVar = this.s;
            if (jguVar == null) {
                jlfVar = null;
                fmxVar = this;
                fmxVar.y.b(jlfVar);
                return fctx.a;
            }
            fmwVar.d = this;
            fmwVar.c = 1;
            objA = jguVar.a();
            if (objA == fcylVar) {
                return fcylVar;
            }
            fmxVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fmxVar = fmwVar.d;
            fctl.b(objA);
        }
        jlfVar = (jlf) objA;
        fmxVar.y.b(jlfVar);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        fdae fdaeVar = this.g;
        if (fdaeVar != null) {
            fdaeVar.invoke();
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: fda.e(fda, long):int */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(ihs ihsVar) {
        if (!jyo.i(f().c)) {
            faj fajVar = this.d;
            fda fdaVarD = fajVar != null ? fajVar.d() : null;
            int iC = (ihsVar == null || fdaVarD == null) ? jyo.c(f().c) : this.b.b(fdaVarD.a(ihsVar.a, true));
            this.c.invoke(kew.b(f(), null, jyp.a(iC, iC), 5));
        }
        q((ihsVar == null || f().a().length() <= 0) ? ezm.a : ezm.c);
        t(false);
    }

    /* JADX DEBUG: Class process forced to load method for inline: igr.b(igr):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(boolean z) {
        igr igrVar;
        faj fajVar = this.d;
        if (fajVar != null && !fajVar.p() && (igrVar = this.j) != null) {
            igrVar.a(new igq());
        }
        this.p = f();
        t(z);
        q(ezm.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        t(false);
        q(ezm.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l() {
        jkd jkdVar = this.t;
        if (jkdVar == null || jkdVar.b != 1) {
            return;
        }
        jkdVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        juo juoVar = f().b;
        long jA = jyp.a(0, f().a().length());
        long j = jyo.a;
        kew kewVar = new kew(juoVar, jA);
        this.c.invoke(kewVar);
        this.p = kew.b(this.p, null, kewVar.c, 5);
        j(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(ihs ihsVar) {
        this.v.b(ihsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(long j) {
        faj fajVar = this.d;
        if (fajVar != null) {
            fajVar.g(j);
        }
        faj fajVar2 = this.d;
        if (fajVar2 != null) {
            fajVar2.k(jyo.a);
        }
        if (jyo.i(j)) {
            return;
        }
        k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(ezl ezlVar) {
        this.u.b(ezlVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(ezm ezmVar) {
        faj fajVar = this.d;
        if (fajVar != null) {
            if (fajVar.c() == ezmVar) {
                fajVar = null;
            }
            if (fajVar != null) {
                fajVar.h(ezmVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void r(long j) {
        faj fajVar = this.d;
        if (fajVar != null) {
            fajVar.k(j);
        }
        faj fajVar2 = this.d;
        if (fajVar2 != null) {
            fajVar2.g(jyo.a);
        }
        if (jyo.i(j)) {
            return;
        }
        k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        if (r4.s() != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s() {
        hzg hzgVarA = hzf.a();
        fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
        hzg hzgVarB = hzf.b(hzgVarA);
        try {
            if (A()) {
                faj fajVar = this.d;
                if (fajVar != null) {
                }
                hzf.e(hzgVarA, hzgVarB, fdapVarK);
                fdjx fdjxVar = this.h;
                if (fdjxVar != null) {
                    fdil.d(fdjxVar, null, fdjz.d, new fmu(this, null), 1);
                }
            }
        } finally {
            hzf.e(hzgVarA, hzgVarB, fdapVarK);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t(boolean z) {
        faj fajVar = this.d;
        if (fajVar != null) {
            fajVar.m(z);
        }
        if (z) {
            s();
        } else {
            l();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean u() {
        return z() && jyo.i(f().c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean v() {
        return I() && !J();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean w() {
        return I() && z() && !J();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean x() {
        jlf jlfVar;
        return z() && (jlfVar = (jlf) this.y.a()) != null && jlfVar.a.getDescription().hasMimeType("text/*");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean y() {
        return jyo.b(f().c) != f().a().length();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean z() {
        return ((Boolean) this.k.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public fmx(fdy fdyVar) {
        this.a = fdyVar;
        this.b = fea.a;
        this.c = new fdap() { // from class: fmf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return fctx.a;
            }
        };
        kew kewVar = new kew((String) null, 0L, 7);
        hsi hsiVar = hsi.a;
        this.e = new hpl(kewVar, hsiVar);
        this.f = kfo.a;
        this.k = new hpl(true, hsiVar);
        this.l = new hpl(true, hsiVar);
        this.m = 0L;
        this.o = 0L;
        this.u = new hpl(null, hsiVar);
        this.v = new hpl(null, hsiVar);
        this.w = -1;
        this.p = new kew((String) null, 0L, 7);
        this.y = new hpl(null, hsiVar);
        this.q = new fmv(this);
        this.r = new fmk(this);
    }
}
