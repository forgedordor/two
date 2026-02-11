package defpackage;

import androidx.car.app.model.Alert;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class etv implements dyb {
    public final ebk A;
    public final hri B;
    private final boolean C;
    private int D;
    private epi E;
    private boolean F;
    private final hox G;
    private final hox H;
    private final hri I;
    private final hox a;
    private final dyb b;
    public boolean c;
    public etd d;
    public final etf e;
    public int f;
    public int g;
    public long h;
    public long i;
    public float j;
    public float k;
    public int l;
    public int m;
    public final hox n;
    public kio o;
    public final epj p;
    public final enc q;
    public final emt r;
    public final hox s;
    public final iyr t;
    public long u;
    public final epf v;
    public final hox w;
    public final hox x;
    public final hox y;
    public final hox z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public etv(int i, float f) {
        double d = f;
        if (d < -0.5d || d > 0.5d) {
            ebs.c("currentPageOffsetFraction " + f + " is not within the range -0.5 to 0.5");
        }
        ihs ihsVar = new ihs(0L);
        hsi hsiVar = hsi.a;
        this.a = new hpl(ihsVar, hsiVar);
        etf etfVar = new etf(i, f, this);
        this.e = etfVar;
        this.f = i;
        this.h = Long.MAX_VALUE;
        this.b = new dtd(new fdap() { // from class: etk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                etd etdVar;
                Float f2 = (Float) obj;
                float fFloatValue = f2.floatValue();
                etv etvVar = this.a;
                long jA = etg.a(etvVar);
                float f3 = etvVar.j + fFloatValue;
                long jD = fdcu.d(f3);
                etvVar.j = f3 - jD;
                if (Math.abs(fFloatValue) >= 1.0E-4f) {
                    long j = jA + jD;
                    long jM = fddu.m(j, etvVar.i, etvVar.h);
                    long j2 = jM - jA;
                    float f4 = j2;
                    etvVar.k = f4;
                    if (Math.abs(j2) != 0) {
                        etvVar.y.b(Boolean.valueOf(f4 > 0.0f));
                        etvVar.z.b(Boolean.valueOf(f4 < 0.0f));
                    }
                    int i2 = (int) j2;
                    int i3 = -i2;
                    etd etdVarC = ((etd) etvVar.n.a()).c(i3);
                    if (etdVarC != null && (etdVar = etvVar.d) != null) {
                        etd etdVarC2 = etdVar.c(i3);
                        if (etdVarC2 != null) {
                            etvVar.d = etdVarC2;
                        } else {
                            etdVarC = null;
                        }
                    }
                    if (etdVarC != null) {
                        etvVar.s(etdVarC, etvVar.c, true);
                        eqs.b(etvVar.w);
                        etvVar.m++;
                    } else {
                        etf etfVar2 = etvVar.e;
                        etfVar2.c(etfVar2.a() + (etfVar2.a.l() != 0 ? i2 / r11.l() : 0.0f));
                        iyq iyqVarP = etvVar.p();
                        if (iyqVarP != null) {
                            iyqVarP.g();
                        }
                        etvVar.l++;
                    }
                    Number numberValueOf = f2;
                    if (j != jM) {
                        numberValueOf = Long.valueOf(j2);
                    }
                    fFloatValue = numberValueOf.floatValue();
                }
                return Float.valueOf(fFloatValue);
            }
        });
        this.C = true;
        this.D = -1;
        etd etdVar = eua.a;
        hpb hpbVar = hpb.a;
        this.n = new hpl(etdVar, hpbVar);
        this.o = eua.b;
        this.A = new ebk();
        this.I = new hph(-1);
        this.B = new hph(i);
        fdae fdaeVar = new fdae() { // from class: etl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                etv etvVar = this.a;
                return Integer.valueOf(etvVar.i() ? etvVar.B.c() : etvVar.j());
            }
        };
        hxn hxnVar = hrp.a;
        new hnt(fdaeVar, hsiVar);
        new hnt(new fdae() { // from class: etm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                etv etvVar = this.a;
                return Integer.valueOf(etvVar.f(!etvVar.i() ? etvVar.j() : etvVar.n() != -1 ? etvVar.n() : Math.abs(etvVar.c()) >= Math.abs(etvVar.d()) ? etvVar.v() ? etvVar.f + 1 : etvVar.f : etvVar.j()));
            }
        }, hsiVar);
        this.p = new epj(new fdap() { // from class: etn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                etv etvVar = this.a;
                eph ephVar = (eph) obj;
                hzg hzgVarA = hzf.a();
                fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
                hzg hzgVarB = hzf.b(hzgVarA);
                try {
                    ephVar.a(etvVar.f);
                    hzf.e(hzgVarA, hzgVarB, fdapVarK);
                    return fctx.a;
                } catch (Throwable th) {
                    hzf.e(hzgVarA, hzgVarB, fdapVarK);
                    throw th;
                }
            }
        });
        this.q = new enc();
        this.r = new emt();
        this.s = new hpl(null, hsiVar);
        this.t = new etr(this);
        this.u = kim.k(0, 0, 0, 15);
        this.v = new epf();
        eoz eozVar = etfVar.d;
        fctx fctxVar = fctx.a;
        this.w = new hpl(fctxVar, hpbVar);
        this.x = new hpl(fctxVar, hpbVar);
        this.G = new hpl(false, hsiVar);
        this.H = new hpl(false, hsiVar);
        this.y = new hpl(false, hsiVar);
        this.z = new hpl(false, hsiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void B(int i) {
        this.I.i(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int C(boolean z, etd etdVar) {
        if (!z) {
            return (((erx) fcva.N(etdVar.a)).a - etdVar.h) - 1;
        }
        int i = etdVar.h + 1;
        return i < 0 ? Alert.DURATION_SHOW_INDEFINITELY : ((erx) fcva.S(etdVar.a)).a + i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        if (r8.e(r6, r7, r0) == r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object r(etv etvVar, dod dodVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        ett ettVar;
        fdat fdatVar2;
        Object obj;
        Object obj2;
        if (fcxyVar instanceof ett) {
            ettVar = (ett) fcxyVar;
            int i = ettVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ettVar.e = i - Integer.MIN_VALUE;
            } else {
                ettVar = new ett(etvVar, fcxyVar);
            }
        }
        Object obj3 = ettVar.c;
        Object obj4 = fcyl.a;
        int i2 = ettVar.e;
        if (i2 == 0) {
            fctl.b(obj3);
            ettVar.a = etvVar;
            ettVar.f = dodVar;
            ettVar.b = fdatVar;
            ettVar.e = 1;
            Object objQ = etvVar.q(ettVar);
            obj = etvVar;
            fdatVar2 = fdatVar;
            if (objQ != obj4) {
            }
            return obj4;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj5 = ettVar.a;
            fctl.b(obj3);
            obj2 = obj5;
            ((etv) obj2).B(-1);
            return fctx.a;
        }
        Object obj6 = ettVar.b;
        dodVar = ettVar.f;
        Object obj7 = ettVar.a;
        fctl.b(obj3);
        obj = obj7;
        fdatVar2 = obj6;
        etv etvVar2 = (etv) obj;
        if (!etvVar2.i()) {
            etvVar2.B.i(etvVar2.j());
        }
        dyb dybVar = etvVar2.b;
        ettVar.a = obj;
        ettVar.f = null;
        ettVar.b = null;
        ettVar.e = 2;
        obj2 = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object z(etv etvVar, int i, ddz ddzVar, fcxy fcxyVar, int i2) {
        if ((i2 & 4) != 0) {
            ddzVar = dea.b(0.0f, 0.0f, null, 7);
        }
        return etvVar.y(i, ddzVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void A(int i) {
        B(f(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyb
    public final float a(float f) {
        return this.b.a(f);
    }

    public abstract int b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float c() {
        return this.e.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float d() {
        kio kioVar = this.o;
        etd etdVar = eua.a;
        return Math.min(kioVar.en(56.0f), k() / 2.0f) / k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyb
    public final Object e(dod dodVar, fdat fdatVar, fcxy fcxyVar) {
        return r(this, dodVar, fdatVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int f(int i) {
        if (b() > 0) {
            return fddu.i(i, 0, b() - 1);
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyb
    public final boolean g() {
        return ((Boolean) this.H.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyb
    public final boolean h() {
        return ((Boolean) this.G.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyb
    public final boolean i() {
        return this.b.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int j() {
        return this.e.e.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int k() {
        return ((etd) this.n.a()).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int l() {
        return k() + m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int m() {
        return ((etd) this.n.a()).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int n() {
        return this.I.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long o() {
        return ((ihs) this.a.a()).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final iyq p() {
        return (iyq) this.s.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object q(fcxy fcxyVar) throws Throwable {
        Object objD = this.r.d(fcxyVar);
        return objD == fcyl.a ? objD : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010f A[Catch: all -> 0x01e0, TryCatch #0 {all -> 0x01e0, blocks: (B:51:0x00ab, B:55:0x00bd, B:58:0x00c6, B:61:0x00d3, B:63:0x00df, B:72:0x0116, B:78:0x0125, B:80:0x012b, B:82:0x0131, B:84:0x0135, B:86:0x0139, B:88:0x013d, B:89:0x0140, B:92:0x0161, B:94:0x0177, B:96:0x017b, B:97:0x017f, B:99:0x0190, B:101:0x0194, B:69:0x010f, B:66:0x00f7), top: B:114:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(etd etdVar, boolean z, boolean z2) {
        char c;
        boolean z3;
        float f;
        epi epiVar;
        epi epiVar2;
        epi epiVar3;
        List list = etdVar.a;
        epj epjVar = this.p;
        epjVar.e = list.size();
        boolean z4 = true;
        if (z) {
            this.c = true;
        } else if (this.c) {
            this.d = etdVar;
            return;
        }
        if (z2) {
            this.e.c(etdVar.k);
        } else {
            etf etfVar = this.e;
            erx erxVar = etdVar.j;
            etfVar.c = erxVar != null ? erxVar.d : null;
            if (etfVar.b || !list.isEmpty()) {
                etfVar.b = true;
                etfVar.d(erxVar != null ? erxVar.a : 0, etdVar.k);
            }
            if (this.D != -1 && !list.isEmpty()) {
                if (this.D != C(this.F, etdVar)) {
                    this.D = -1;
                    epi epiVar4 = this.E;
                    if (epiVar4 != null) {
                        epiVar4.a();
                    }
                    this.E = null;
                }
            }
        }
        this.n.b(etdVar);
        this.G.b(Boolean.valueOf(etdVar.m));
        erx erxVar2 = etdVar.i;
        this.H.b(Boolean.valueOf(((erxVar2 == null || erxVar2.a == 0) && etdVar.l == 0) ? false : true));
        if (erxVar2 != null) {
            this.f = erxVar2.a;
        }
        this.g = etdVar.l;
        hzg hzgVarA = hzf.a();
        fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
        hzg hzgVarB = hzf.b(hzgVarA);
        try {
            if (this.C && etdVar.h < b() && Math.abs(this.k) > 0.5f) {
                float f2 = this.k;
                if (x().e == dwm.a) {
                    if (Math.signum(f2) != Math.signum(-Float.intBitsToFloat((int) (o() & 4294967295L)))) {
                        if (!w()) {
                            hzf.e(hzgVarA, hzgVarB, fdapVarK);
                            c = ' ';
                        }
                    }
                    float f3 = this.k;
                    if (list.isEmpty()) {
                        c = ' ';
                    } else {
                        if (f3 <= 0.0f) {
                            z4 = false;
                        }
                        int iC = C(z4, etdVar);
                        if (iC >= 0 && iC < b()) {
                            if (iC != this.D) {
                                if (this.F != z4 && (epiVar3 = this.E) != null) {
                                    epiVar3.a();
                                }
                                this.F = z4;
                                this.D = iC;
                                z3 = z4;
                                c = ' ';
                                f = f3;
                                this.E = epjVar.a(iC, this.u, true, null);
                            } else {
                                z3 = z4;
                                c = ' ';
                                f = f3;
                            }
                            if (z3) {
                                if ((((erx) fcva.S(list)).h + (etdVar.b + etdVar.c)) - etdVar.g < f && (epiVar2 = this.E) != null) {
                                    epiVar2.b();
                                }
                            } else if (etdVar.f - ((erx) fcva.N(list)).h < (-f) && (epiVar = this.E) != null) {
                                epiVar.b();
                            }
                        }
                    }
                } else {
                    if (Math.signum(f2) == Math.signum(-Float.intBitsToFloat((int) (o() >> 32)))) {
                    }
                    float f32 = this.k;
                    if (list.isEmpty()) {
                    }
                }
            } else {
                hzf.e(hzgVarA, hzgVarB, fdapVarK);
                c = ' ';
            }
            this.h = eua.a(etdVar, b());
            int iB = b();
            int iB2 = (int) (etdVar.e == dwm.b ? etdVar.b() >> c : etdVar.b() & 4294967295L);
            this.i = fddu.i(etdVar.n.a(iB2, etdVar.b, etdVar.a(), etdVar.d, 0, iB), 0, iB2);
        } finally {
            hzf.e(hzgVarA, hzgVarB, fdapVarK);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t(long j) {
        this.a.b(new ihs(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void u(int i, float f, boolean z) {
        etf etfVar = this.e;
        etfVar.d(i, f);
        etfVar.c = null;
        if (!z) {
            eqs.b(this.x);
            return;
        }
        iyq iyqVarP = p();
        if (iyqVarP != null) {
            iyqVarP.g();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean v() {
        return ((Boolean) this.y.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean w() {
        return ((int) Float.intBitsToFloat((int) (o() >> 32))) == 0 && ((int) Float.intBitsToFloat((int) (o() & 4294967295L))) == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final etd x() {
        return (etd) this.n.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v2, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if (e(defpackage.dod.a, r5, r0) != r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(int i, ddz ddzVar, fcxy fcxyVar) throws Throwable {
        eto etoVar;
        ddz ddzVar2;
        if (fcxyVar instanceof eto) {
            etoVar = (eto) fcxyVar;
            int i2 = etoVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                etoVar.e = i2 - Integer.MIN_VALUE;
            } else {
                etoVar = new eto(this, fcxyVar);
            }
        }
        Object obj = etoVar.c;
        Object obj2 = fcyl.a;
        int i3 = etoVar.e;
        if (i3 == 0) {
            fctl.b(obj);
            if ((i != j() || c() != 0.0f) && b() != 0) {
                etoVar.b = ddzVar;
                etoVar.a = i;
                etoVar.e = 1;
                ddzVar2 = ddzVar;
                if (q(etoVar) != obj2) {
                    etq etqVar = new etq(this, f(i), l() * 0.0f, ddzVar2, null);
                    etoVar.b = null;
                    etoVar.e = 2;
                }
                return obj2;
            }
            return fctx.a;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        i = etoVar.a;
        Object obj3 = etoVar.b;
        fctl.b(obj);
        ddzVar2 = obj3;
        etq etqVar2 = new etq(this, f(i), l() * 0.0f, ddzVar2, null);
        etoVar.b = null;
        etoVar.e = 2;
    }
}
