package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wdl implements fdaw {
    final /* synthetic */ wdq a;
    final /* synthetic */ hox b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wdl(wdq wdqVar, hox hoxVar) {
        this.a = wdqVar;
        this.b = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0062  */
    @Override // defpackage.fdaw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        float f;
        dpmc dpmcVar = (dpmc) obj;
        ics icsVar = (ics) obj2;
        wel welVar = (wel) obj3;
        hml hmlVar = (hml) obj4;
        ((Number) obj5).intValue();
        dpmcVar.getClass();
        icsVar.getClass();
        welVar.getClass();
        yby ybyVar = ((wau) hro.a(welVar.d, hmlVar).a()).a;
        kio kioVar = (kio) hmlVar.e(jmh.e);
        hmlVar.v(480951659);
        hsf hsfVarA = hsc.a(new kir(new efj(ehv.d(hmlVar), kioVar).a()), hmlVar);
        hmlVar.o();
        hmlVar.v(1827426559);
        hmlVar.v(1827427237);
        boolean zA = wem.a(welVar, hmlVar);
        hmlVar.o();
        if (zA) {
            f = 0.0f;
        } else {
            hmlVar.v(1827428478);
            boolean zL = this.a.l(welVar, hmlVar);
            hmlVar.o();
            if (zL) {
                f = 10.0f;
            }
        }
        hmlVar.o();
        hmlVar.v(1827435144);
        wdq wdqVar = this.a;
        float fK = wdqVar.l(welVar, hmlVar) ? wdq.k(dpmcVar, hmlVar) : 0.0f;
        hmlVar.o();
        ics icsVarD = egq.d(efy.j(icsVar, 0.0f, 0.0f, 0.0f, ((kir) fddu.n(new kir(((kir) ddu.b(fK, dea.c(500, 0, new den(0.2f, 0.0f, 0.0f, 1.0f), 2), hmlVar, 48, 12).a()).a + f + (true == wdj.a(hmlVar) ? 8.0f : 0.0f)), new kir(((kir) hsfVarA.a()).a))).a, 7), 1.0f);
        if (!wem.a(welVar, hmlVar)) {
            icsVarD = icsVarD.a(ehr.b(ics.e));
        }
        final hox hoxVar = this.b;
        ixm ixmVarA = egk.a(ecr.g, ibw.n, hmlVar, 54);
        long jB = hmg.b(hmlVar);
        long j = jB ^ (jB >>> 32);
        hxi hxiVarN = hmlVar.N();
        ics icsVarB = icj.b(hmlVar, icsVarD);
        fdae fdaeVar = jbb.a;
        hmlVar.M();
        hmlVar.x();
        if (hmlVar.H()) {
            hmlVar.j(fdaeVar);
        } else {
            hmlVar.z();
        }
        int i = (int) j;
        hsk.b(hmlVar, ixmVarA, jbb.e);
        hsk.b(hmlVar, hxiVarN, jbb.d);
        fdat fdatVar = jbb.f;
        if (hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(i))) {
            Integer numValueOf = Integer.valueOf(i);
            hmlVar.y(numValueOf);
            hmlVar.h(numValueOf, fdatVar);
        }
        hsk.b(hmlVar, icsVarB, jbb.c);
        hmlVar.v(-190413575);
        hmlVar.v(479063330);
        boolean z = (((List) hro.a(welVar.c, hmlVar).a()).isEmpty() || wem.a(welVar, hmlVar)) ? false : true;
        hmlVar.o();
        if (z) {
            hmlVar.v(-190407355);
            if (wdj.a(hmlVar)) {
                egt.a(egq.o(ics.e, 8.0f), hmlVar);
                hmlVar.v(5004770);
                boolean zD = hmlVar.D(hoxVar);
                Object objF = hmlVar.f();
                if (zD || objF == hmk.a) {
                    objF = new fdae() { // from class: wdk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            hoxVar.b(true);
                            return fctx.a;
                        }
                    };
                    hmlVar.y(objF);
                }
                hmlVar.o();
                wdqVar.d((fdae) objF, hmlVar, 0);
            }
            hmlVar.o();
            ybw.c(ybyVar, null, null, hmlVar, 8);
        }
        hmlVar.o();
        hmlVar.n();
        return fctx.a;
    }
}
