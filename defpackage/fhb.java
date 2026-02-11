package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fhb extends icr implements jcd, jbp, jfy {
    public juo a;
    public jyq b;
    public kbi c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public ijh h;
    public fdap i;
    public fha j;
    private fdap k;
    private List l;
    private fdap m;
    private fgr n;
    private Map o;
    private fgl p;
    private fdap q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ fhb(juo juoVar, jyq jyqVar, kbi kbiVar, fdap fdapVar, int i, boolean z, int i2, int i3, List list, fdap fdapVar2, fgr fgrVar, ijh ijhVar, fdap fdapVar3) {
        this.a = juoVar;
        this.b = jyqVar;
        this.c = kbiVar;
        this.k = fdapVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.l = list;
        this.m = fdapVar2;
        this.n = fgrVar;
        this.h = ijhVar;
        this.i = fdapVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fgl q(kio kioVar) {
        fgl fglVar;
        fha fhaVar = this.j;
        if (fhaVar != null && fhaVar.c && (fglVar = fhaVar.d) != null) {
            fglVar.g(kioVar);
            return fglVar;
        }
        fgl fglVarA = a();
        fglVarA.g(kioVar);
        return fglVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fgl a() {
        if (this.p == null) {
            this.p = new fgl(this.a, this.b, this.c, this.d, this.e, this.f, this.l);
        }
        fgl fglVar = this.p;
        fglVar.getClass();
        return fglVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008a A[Catch: all -> 0x0117, TryCatch #0 {all -> 0x0117, blocks: (B:3:0x0005, B:26:0x0072, B:28:0x007d, B:30:0x008a, B:32:0x0091, B:33:0x0094, B:35:0x0098, B:37:0x009e, B:39:0x00ac, B:40:0x00b3, B:41:0x00bc, B:43:0x00c0, B:44:0x00c6, B:45:0x00e6, B:47:0x00ea, B:48:0x00ef, B:6:0x0018, B:8:0x0022, B:10:0x0028, B:22:0x0055, B:25:0x0066, B:13:0x0031, B:15:0x003b, B:17:0x0045, B:19:0x0050), top: B:54:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea A[Catch: all -> 0x0117, TryCatch #0 {all -> 0x0117, blocks: (B:3:0x0005, B:26:0x0072, B:28:0x007d, B:30:0x008a, B:32:0x0091, B:33:0x0094, B:35:0x0098, B:37:0x009e, B:39:0x00ac, B:40:0x00b3, B:41:0x00bc, B:43:0x00c0, B:44:0x00c6, B:45:0x00e6, B:47:0x00ea, B:48:0x00ef, B:6:0x0018, B:8:0x0022, B:10:0x0028, B:22:0x0055, B:25:0x0066, B:13:0x0031, B:15:0x003b, B:17:0x0045, B:19:0x0050), top: B:54:0x0005 }] */
    @Override // defpackage.jcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ixn b(ixp ixpVar, ixk ixkVar, long j) {
        boolean z;
        fdap fdapVar;
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            fgl fglVarQ = q(ixpVar);
            kji kjiVarQ = ixpVar.q();
            fglVarQ.f(3L);
            jyi jyiVar = fglVarQ.b;
            if (jyiVar != null) {
                jvc jvcVar = jyiVar.b;
                if (!jvcVar.a.c()) {
                    jyh jyhVar = jyiVar.a;
                    if (kjiVarQ == jyhVar.h) {
                        long j2 = jyhVar.j;
                        if (kil.g(j, j2) || (kil.b(j) == kil.b(j2) && kil.d(j) == kil.d(j2) && kil.a(j) >= jvcVar.e && !jvcVar.c)) {
                            jyi jyiVar2 = fglVarQ.b;
                            jyiVar2.getClass();
                            if (kil.g(j, jyiVar2.a.j)) {
                                z = false;
                            } else {
                                jyiVar2.getClass();
                                fglVarQ.b = fglVarQ.e(kjiVarQ, j, jyiVar2.b);
                            }
                        }
                        z = true;
                    }
                }
                jyi jyiVarD = fglVarQ.d();
                jyiVarD.b.a.c();
                if (z) {
                    jci.a(this);
                    fdap fdapVar2 = this.k;
                    if (fdapVar2 != null) {
                        fdapVar2.invoke(jyiVarD);
                    }
                    fgr fgrVar = this.n;
                    if (fgrVar != null) {
                        jyi jyiVar3 = fgrVar.d.c;
                        if (jyiVar3 != null && !fdbq.f(jyiVar3.a.a, jyiVarD.a.a)) {
                            fgrVar.b.d(fgrVar.a);
                        }
                        fgrVar.d = fgu.a(fgrVar.d, null, jyiVarD, 1);
                    }
                    Map linkedHashMap = this.o;
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap(2);
                    }
                    linkedHashMap.put(iuc.a, Integer.valueOf(Math.round(jyiVarD.d)));
                    linkedHashMap.put(iuc.b, Integer.valueOf(Math.round(jyiVarD.e)));
                    this.o = linkedHashMap;
                }
                fdapVar = this.m;
                if (fdapVar != null) {
                    fdapVar.invoke(jyiVarD.f);
                }
                long j3 = jyiVarD.c;
                long j4 = j3 >> 32;
                int i = (int) (j3 & 4294967295L);
                int i2 = (int) j4;
                final iyl iylVarE = ixkVar.e(kik.b(i2, i2, i, i));
                Map map = this.o;
                map.getClass();
                return ixpVar.ej(i2, i, map, new fdap() { // from class: fgv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        ((iyk) obj).s(iylVarE, 0, 0, 0.0f);
                        return fctx.a;
                    }
                });
            }
            fglVarQ.b = fglVarQ.e(kjiVarQ, j, fglVarQ.b(j, kjiVarQ));
            z = true;
            jyi jyiVarD2 = fglVarQ.d();
            jyiVarD2.b.a.c();
            if (z) {
            }
            fdapVar = this.m;
            if (fdapVar != null) {
            }
            long j32 = jyiVarD2.c;
            long j42 = j32 >> 32;
            int i3 = (int) (j32 & 4294967295L);
            int i22 = (int) j42;
            final iyl iylVarE2 = ixkVar.e(kik.b(i22, i22, i3, i3));
            Map map2 = this.o;
            map2.getClass();
            return ixpVar.ej(i22, i3, map2, new fdap() { // from class: fgv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ((iyk) obj).s(iylVarE2, 0, 0, 0.0f);
                    return fctx.a;
                }
            });
        } finally {
            Trace.endSection();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final boolean dN() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final /* synthetic */ boolean dP() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final void dQ(jto jtoVar) {
        fdap fdapVar = this.q;
        if (fdapVar == null) {
            fdapVar = new fdap() { // from class: fgw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    jyi jyiVarP;
                    fhb fhbVar = this.a;
                    List list = (List) obj;
                    jyi jyiVar = fhbVar.a().b;
                    if (jyiVar != null) {
                        jyq jyqVar = fhbVar.b;
                        ijh ijhVar = fhbVar.h;
                        jyq jyqVarZ = jyq.z(jyqVar, ijhVar != null ? ijhVar.a() : ije.h, 0L, null, null, 0L, 0, 0L, 16777214);
                        jyh jyhVar = jyiVar.a;
                        jyiVarP = jyiVar.p(new jyh(jyhVar.a, jyqVarZ, jyhVar.c, jyhVar.d, jyhVar.e, jyhVar.f, jyhVar.g, jyhVar.h, jyhVar.i, jyhVar.j), jyiVar.c);
                        list.add(jyiVarP);
                    } else {
                        jyiVarP = null;
                    }
                    return Boolean.valueOf(jyiVarP != null);
                }
            };
            this.q = fdapVar;
        }
        jtk.v(jtoVar, this.a);
        fha fhaVar = this.j;
        if (fhaVar != null) {
            jtk.x(jtoVar, fhaVar.b);
            jtk.s(jtoVar, fhaVar.c);
        }
        jtoVar.e(jsa.k, new jrn(null, new fdap() { // from class: fgx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                fhb fhbVar = this.a;
                juo juoVar = (juo) obj;
                fha fhaVar2 = fhbVar.j;
                if (fhaVar2 == null) {
                    fha fhaVar3 = new fha(fhbVar.a, juoVar);
                    fgl fglVar = new fgl(juoVar, fhbVar.b, fhbVar.c, fhbVar.d, fhbVar.e, fhbVar.f, fcvo.a);
                    fglVar.g(fhbVar.a().a);
                    fhaVar3.d = fglVar;
                    fhbVar.j = fhaVar3;
                } else if (!fdbq.f(juoVar, fhaVar2.b)) {
                    fhaVar2.b = juoVar;
                    fgl fglVar2 = fhaVar2.d;
                    if (fglVar2 != null) {
                        fglVar2.h(juoVar, fhbVar.b, fhbVar.c, fhbVar.d, fhbVar.e, fhbVar.f, fcvo.a);
                    }
                }
                fhbVar.k();
                return true;
            }
        }));
        jtoVar.e(jsa.l, new jrn(null, new fdap() { // from class: fgy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                boolean z;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                fhb fhbVar = this.a;
                fha fhaVar2 = fhbVar.j;
                if (fhaVar2 == null) {
                    z = false;
                } else {
                    fdap fdapVar2 = fhbVar.i;
                    if (fdapVar2 != null) {
                        fdapVar2.invoke(fhaVar2);
                    }
                    fha fhaVar3 = fhbVar.j;
                    if (fhaVar3 != null) {
                        fhaVar3.c = zBooleanValue;
                    }
                    fhbVar.k();
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }));
        jtoVar.e(jsa.m, new jrn(null, new fdae() { // from class: fgz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                fhb fhbVar = this.a;
                fhbVar.i();
                fhbVar.k();
                return true;
            }
        }));
        jtoVar.e(jsa.a, new jrn(null, fdapVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int e(ivu ivuVar, ivt ivtVar, int i) {
        return q(ivuVar).a(i, ivuVar.q());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int f(ivu ivuVar, ivt ivtVar, int i) {
        return fbg.a(q(ivuVar).c(ivuVar.q()).a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int g(ivu ivuVar, ivt ivtVar, int i) {
        return q(ivuVar).a(i, ivuVar.q());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int h(ivu ivuVar, ivt ivtVar, int i) {
        return fbg.a(((Number) q(ivuVar).c(ivuVar.q()).c.a()).floatValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        this.j = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(boolean z, boolean z2, boolean z3, boolean z4) {
        if (z2 || z3 || z4) {
            a().h(this.a, this.b, this.c, this.d, this.e, this.f, this.l);
        }
        if (this.C) {
            if (z2 || (z && this.q != null)) {
                jfz.a(this);
            }
            if (z2 || z3 || z4) {
                jci.b(this);
                jbq.a(this);
            }
            if (z) {
                jbq.a(this);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        jfz.a(this);
        jci.b(this);
        jbq.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(fdap fdapVar, fdap fdapVar2, fgr fgrVar, fdap fdapVar3) {
        boolean z;
        if (this.k != fdapVar) {
            this.k = fdapVar;
            z = true;
        } else {
            z = false;
        }
        if (this.m != fdapVar2) {
            this.m = fdapVar2;
            z = true;
        }
        if (!fdbq.f(this.n, fgrVar)) {
            this.n = fgrVar;
            z = true;
        }
        if (this.i == fdapVar3) {
            return z;
        }
        this.i = fdapVar3;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean n(ijh ijhVar, jyq jyqVar) {
        boolean zF = fdbq.f(ijhVar, this.h);
        this.h = ijhVar;
        return (zF && jyqVar.w(this.b)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o(juo juoVar) {
        boolean zF = fdbq.f(this.a.b, juoVar.b);
        boolean zF2 = fdbq.f(this.a.a, juoVar.a);
        boolean z = true;
        if (zF && zF2) {
            z = false;
        }
        if (z) {
            this.a = juoVar;
        }
        if (!zF) {
            i();
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean p(jyq jyqVar, List list, int i, int i2, boolean z, kbi kbiVar, int i3) {
        boolean z2 = !this.b.x(jyqVar);
        this.b = jyqVar;
        if (!fdbq.f(this.l, list)) {
            this.l = list;
            z2 = true;
        }
        if (this.g != i) {
            this.g = i;
            z2 = true;
        }
        if (this.f != i2) {
            this.f = i2;
            z2 = true;
        }
        if (this.e != z) {
            this.e = z;
            z2 = true;
        }
        if (!fdbq.f(this.c, kbiVar)) {
            this.c = kbiVar;
            z2 = true;
        }
        if (!khx.a(this.d, i3)) {
            this.d = i3;
            z2 = true;
        }
        if (fdbq.f(null, null)) {
            return z2;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    @Override // defpackage.jbp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(imw imwVar) throws Throwable {
        long j;
        List list;
        fil filVar;
        long j2;
        if (this.C) {
            fgr fgrVar = this.n;
            boolean z = false;
            if (fgrVar == null || (filVar = (fil) fgrVar.b.b().a(fgrVar.a)) == null) {
                j = 4294967295L;
            } else {
                boolean z2 = filVar.c;
                int i = !z2 ? filVar.a.a : filVar.b.a;
                int i2 = !z2 ? filVar.b.a : filVar.a.a;
                if (i != i2) {
                    fii fiiVar = fgrVar.e;
                    int iE = fiiVar != null ? fiiVar.e() : 0;
                    int iG = fddu.g(i, iE);
                    int iG2 = fddu.g(i2, iE);
                    jyi jyiVar = fgrVar.d.c;
                    ikd ikdVarO = jyiVar != null ? jyiVar.o(iG, iG2) : null;
                    if (ikdVarO != null) {
                        jyi jyiVar2 = fgrVar.d.c;
                        if (jyiVar2 == null || khx.a(jyiVar2.a.f, 3) || !jyiVar2.r()) {
                            j = 4294967295L;
                            imy.h(imwVar, ikdVarO, fgrVar.c, null, 60);
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (imwVar.b() >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (imwVar.b() & 4294967295L));
                            imt imtVarT = imwVar.t();
                            long jA = imtVarT.a();
                            imtVarT.b().l();
                            try {
                                j = 4294967295L;
                                j2 = jA;
                                try {
                                    imtVarT.c.b(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, 1);
                                    imy.h(imwVar, ikdVarO, fgrVar.c, null, 60);
                                    imtVarT.b().j();
                                    imtVarT.h(j2);
                                } catch (Throwable th) {
                                    th = th;
                                    imtVarT.b().j();
                                    imtVarT.h(j2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j2 = jA;
                            }
                        }
                    }
                }
            }
            ijb ijbVarB = imwVar.t().b();
            jyi jyiVarD = q(imwVar).d();
            jvc jvcVar = jyiVarD.b;
            if (jyiVarD.r() && !khx.a(this.d, 3)) {
                z = true;
            }
            if (z) {
                long j3 = jyiVarD.c;
                ihu ihuVarA = ihv.a(0L, (Float.floatToRawIntBits((int) (j3 & j)) & j) | (Float.floatToRawIntBits((int) (j3 >> 32)) << 32));
                ijbVarB.l();
                ijbVarB.s(ihuVarA);
            }
            try {
                khl khlVarT = this.b.t();
                if (khlVarT == null) {
                    khlVarT = khl.a;
                }
                khl khlVar = khlVarT;
                iko ikoVarK = this.b.k();
                if (ikoVarK == null) {
                    ikoVarK = iko.a;
                }
                iko ikoVar = ikoVarK;
                ina inaVarL = this.b.l();
                if (inaVarL == null) {
                    inaVarL = inc.a;
                }
                ina inaVar = inaVarL;
                iiy iiyVarJ = this.b.j();
                if (iiyVarJ != null) {
                    jvc.p(jvcVar, ijbVarB, iiyVarJ, this.b.a(), ikoVar, khlVar, inaVar);
                } else {
                    ijh ijhVar = this.h;
                    long jA2 = ijhVar != null ? ijhVar.a() : ije.h;
                    if (jA2 == 16) {
                        jA2 = this.b.f() != 16 ? this.b.f() : ije.a;
                    }
                    jvc.o(jvcVar, ijbVarB, jA2, ikoVar, khlVar, inaVar);
                }
                fha fhaVar = this.j;
                if (((fhaVar == null || !fhaVar.c) && fhc.a(this.a)) || !((list = this.l) == null || list.isEmpty())) {
                    imwVar.p();
                }
            } finally {
                if (z) {
                    ijbVarB.j();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfy
    public final /* synthetic */ boolean u() {
        return false;
    }

    @Override // defpackage.jbp
    public final /* synthetic */ void t() {
    }
}
