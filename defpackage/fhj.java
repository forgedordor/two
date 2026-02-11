package defpackage;

import android.os.Trace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fhj extends icr implements jcd, jbp, jfy {
    public String a;
    public jyq b;
    public kbi c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public ijh h;
    public fdap i;
    public fhi j;
    private Map k;
    private fgm l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhj(String str, jyq jyqVar, kbi kbiVar, int i, boolean z, int i2, int i3, ijh ijhVar) {
        this.a = str;
        this.b = jyqVar;
        this.c = kbiVar;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = ijhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fgm k(ivu ivuVar) {
        fgm fgmVarL = l();
        fgmVarL.e(ivuVar);
        return fgmVarL;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fgm l() {
        fgm fgmVar;
        fhi fhiVar = this.j;
        if (fhiVar != null) {
            if (true != fhiVar.b) {
                fhiVar = null;
            }
            if (fhiVar != null && (fgmVar = fhiVar.c) != null) {
                return fgmVar;
            }
        }
        return a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fgm a() {
        if (this.l == null) {
            this.l = new fgm(this.a, this.b, this.c, this.d, this.e, this.f);
        }
        fgm fgmVar = this.l;
        fgmVar.getClass();
        return fgmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:5:0x001e  */
    @Override // defpackage.jcd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ixn b(ixp ixpVar, ixk ixkVar, long j) {
        jvl jvlVar;
        long j2;
        boolean z;
        Trace.beginSection("TextStringSimpleNode::measure");
        try {
            fgm fgmVarK = k(ixpVar);
            kji kjiVarQ = ixpVar.q();
            fgmVarK.d(3L);
            jvi jviVar = fgmVarK.g;
            boolean z2 = false;
            if (jviVar != null && (jvlVar = fgmVarK.j) != null && !jvlVar.c() && kjiVarQ == fgmVarK.k) {
                long j3 = fgmVarK.l;
                if (!kil.g(j, j3) && (kil.b(j) != kil.b(j3) || kil.d(j) != kil.d(j3) || kil.a(j) < jviVar.b() || jviVar.j())) {
                    j2 = 4294967295L;
                    jvi jviVarB = fgmVarK.b(j, kjiVarQ);
                    fgmVarK.l = j;
                    fgmVarK.i = kim.e(j, (fbg.a(jviVarB.b()) & 4294967295L) | (fbg.a(jviVarB.f()) << 32));
                    if (!khx.a(fgmVarK.c, 3) && (((int) (r2 >> 32)) < jviVarB.f() || ((int) (r2 & 4294967295L)) < jviVarB.b())) {
                        z2 = true;
                    }
                    fgmVarK.h = z2;
                    fgmVarK.g = jviVarB;
                    z = true;
                } else {
                    if (kil.g(j, fgmVarK.l)) {
                        j2 = 4294967295L;
                    } else {
                        jvi jviVar2 = fgmVarK.g;
                        jviVar2.getClass();
                        j2 = 4294967295L;
                        long jE = kim.e(j, (fbg.a(jviVar2.b()) & 4294967295L) | (fbg.a(Math.min(((juh) jviVar2).a.a(), jviVar2.f())) << 32));
                        fgmVarK.i = jE;
                        fgmVarK.h = !khx.a(fgmVarK.c, 3) && (((float) ((int) (jE >> 32))) < jviVar2.f() || ((float) ((int) (jE & 4294967295L))) < jviVar2.b());
                        fgmVarK.l = j;
                    }
                    z = false;
                }
            }
            jvl jvlVar2 = fgmVarK.j;
            if (jvlVar2 != null) {
                jvlVar2.c();
            }
            jvi jviVar3 = fgmVarK.g;
            jviVar3.getClass();
            long j4 = fgmVarK.i;
            if (z) {
                jci.a(this);
                Map map = this.k;
                if (map == null) {
                    map = new HashMap(2);
                    this.k = map;
                }
                map.put(iuc.a, Integer.valueOf(Math.round(jviVar3.a())));
                map.put(iuc.b, Integer.valueOf(Math.round(jviVar3.d())));
            }
            int i = (int) (j4 & j2);
            int i2 = (int) (j4 >> 32);
            final iyl iylVarE = ixkVar.e(kik.b(i2, i2, i, i));
            Map map2 = this.k;
            map2.getClass();
            return ixpVar.ej(i2, i, map2, new fdap() { // from class: fhh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ((iyk) obj).s(iylVarE, 0, 0, 0.0f);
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
        fdap fdapVar = this.i;
        if (fdapVar == null) {
            fdapVar = new fdap() { // from class: fhd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
                @Override // defpackage.fdap
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj) {
                    kio kioVar;
                    jyi jyiVar;
                    fhj fhjVar = this.a;
                    List list = (List) obj;
                    fgm fgmVarA = fhjVar.a();
                    jyq jyqVar = fhjVar.b;
                    ijh ijhVar = fhjVar.h;
                    jyq jyqVarZ = jyq.z(jyqVar, ijhVar != null ? ijhVar.a() : ije.h, 0L, null, null, 0L, 0, 0L, 16777214);
                    kji kjiVar = fgmVarA.k;
                    jyi jyiVar2 = null;
                    if (kjiVar != null && (kioVar = fgmVarA.f) != null) {
                        juo juoVar = new juo(fgmVarA.a);
                        if (fgmVarA.g == null || fgmVarA.j == null) {
                            jyiVar = null;
                        } else {
                            long j = fgmVarA.l & (-8589934589L);
                            fcvo fcvoVar = fcvo.a;
                            jyiVar = new jyi(new jyh(juoVar, jyqVarZ, fcvoVar, fgmVarA.e, fgmVarA.d, fgmVarA.c, kioVar, kjiVar, fgmVarA.b, j), new jvc(new jvf(juoVar, jyqVarZ, fcvoVar, kioVar, fgmVarA.b), j, fgmVarA.e, fgmVarA.c), fgmVarA.i);
                        }
                    }
                    if (jyiVar != null) {
                        list.add(jyiVar);
                        jyiVar2 = jyiVar;
                    }
                    return Boolean.valueOf(jyiVar2 != null);
                }
            };
            this.i = fdapVar;
        }
        jtk.v(jtoVar, new juo(this.a));
        fhi fhiVar = this.j;
        if (fhiVar != null) {
            jtk.s(jtoVar, fhiVar.b);
            jtk.x(jtoVar, new juo(fhiVar.a));
        }
        jtoVar.e(jsa.k, new jrn(null, new fdap() { // from class: fhe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                String str = ((juo) obj).b;
                fhj fhjVar = this.a;
                fhi fhiVar2 = fhjVar.j;
                if (fhiVar2 == null) {
                    fhi fhiVar3 = new fhi(fhjVar.a, str);
                    fgm fgmVar = new fgm(str, fhjVar.b, fhjVar.c, fhjVar.d, fhjVar.e, fhjVar.f);
                    fgmVar.e(fhjVar.a().f);
                    fhiVar3.c = fgmVar;
                    fhjVar.j = fhiVar3;
                } else if (!fdbq.f(str, fhiVar2.a)) {
                    fhiVar2.a = str;
                    fgm fgmVar2 = fhiVar2.c;
                    if (fgmVar2 != null) {
                        fgmVar2.f(str, fhjVar.b, fhjVar.c, fhjVar.d, fhjVar.e, fhjVar.f);
                    }
                }
                fhjVar.j();
                return true;
            }
        }));
        jtoVar.e(jsa.l, new jrn(null, new fdap() { // from class: fhf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                boolean z;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                fhj fhjVar = this.a;
                fhi fhiVar2 = fhjVar.j;
                if (fhiVar2 == null) {
                    z = false;
                } else {
                    fhiVar2.b = zBooleanValue;
                    fhjVar.j();
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }));
        jtoVar.e(jsa.m, new jrn(null, new fdae() { // from class: fhg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                fhj fhjVar = this.a;
                fhjVar.i();
                fhjVar.j();
                return true;
            }
        }));
        jtoVar.e(jsa.a, new jrn(null, fdapVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int e(ivu ivuVar, ivt ivtVar, int i) {
        return k(ivuVar).a(i, ivuVar.q());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int f(ivu ivuVar, ivt ivtVar, int i) {
        return fbg.a(k(ivuVar).c(ivuVar.q()).a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int g(ivu ivuVar, ivt ivtVar, int i) {
        return k(ivuVar).a(i, ivuVar.q());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final int h(ivu ivuVar, ivt ivtVar, int i) {
        return fbg.a(k(ivuVar).c(ivuVar.q()).b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        this.j = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        jfz.a(this);
        jci.b(this);
        jbq.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jbp
    public final void r(imw imwVar) {
        if (this.C) {
            fgm fgmVarL = l();
            jvi jviVar = fgmVarL.g;
            if (jviVar == null) {
                ebs.a("Internal Error: ParagraphLayoutCache could not provide a Paragraph during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: (layoutCache=" + this.l + ", textSubstitution=" + this.j + ')');
                throw new fcta();
            }
            ijb ijbVarB = imwVar.t().b();
            boolean z = fgmVarL.h;
            if (z) {
                long j = fgmVarL.i;
                ijbVarB.l();
                ijbVarB.a(0.0f, 0.0f, (int) (j >> 32), (int) (j & 4294967295L), 1);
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
                    jviVar.n(ijbVarB, iiyVarJ, this.b.a(), ikoVar, khlVar, inaVar);
                } else {
                    ijh ijhVar = this.h;
                    long jA = ijhVar != null ? ijhVar.a() : ije.h;
                    if (jA == 16) {
                        jA = this.b.f() != 16 ? this.b.f() : ije.a;
                    }
                    jviVar.m(ijbVarB, jA, ikoVar, khlVar, inaVar);
                }
                if (z) {
                    ijbVarB.j();
                }
            } catch (Throwable th) {
                if (z) {
                    ijbVarB.j();
                }
                throw th;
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
