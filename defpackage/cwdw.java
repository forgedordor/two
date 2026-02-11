package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cwdw implements fdav {
    final /* synthetic */ cwem a;
    final /* synthetic */ dbs b;
    final /* synthetic */ hox c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwdw(cwem cwemVar, dbs dbsVar, hox hoxVar) {
        this.a = cwemVar;
        this.b = dbsVar;
        this.c = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0169  */
    @Override // defpackage.fdav
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        cxa cxaVar;
        int i;
        int iA;
        Object objF;
        cxa cxaVar2 = (cxa) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        hml hmlVar = (hml) obj3;
        int iIntValue = ((Number) obj4).intValue() << 6;
        cxaVar2.getClass();
        int i2 = iIntValue & 896;
        if (zBooleanValue) {
            hmlVar.v(-509724875);
            cwhc.d(this.b, this.a.f, cxaVar2, hmlVar, i2 | 64);
            hmlVar.o();
        } else {
            hmlVar.v(-511020086);
            ico icoVar = ics.e;
            ics icsVarA = joj.a(icoVar, "mini_cdp");
            hmlVar.v(1849434622);
            Object objF2 = hmlVar.f();
            Object obj5 = hmk.a;
            if (objF2 == obj5) {
                objF2 = new ebk();
                hmlVar.y(objF2);
            }
            ebk ebkVar = (ebk) objF2;
            hmlVar.o();
            hmlVar.v(5004770);
            final cwem cwemVar = this.a;
            boolean zD = hmlVar.D(cwemVar);
            Object objF3 = hmlVar.f();
            if (zD || objF3 == obj5) {
                objF3 = new fdae() { // from class: cwdu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        cwemVar.e.invoke();
                        return fctx.a;
                    }
                };
                hmlVar.y(objF3);
            }
            hmlVar.o();
            ics icsVarC = dli.c(icsVarA, ebkVar, null, false, null, null, (fdae) objF3, 28);
            int i3 = cwemVar.g - 1;
            ics icsVarI = efy.i(icsVarC, ((i3 == 1 || i3 == 3) ? 56.0f : 28.0f) + 8.0f, 0.0f, 2);
            dbs dbsVar = this.b;
            final hox hoxVar = this.c;
            ixm ixmVarA = ecz.a(ibw.a, false);
            int iA2 = cwdt.a(hmg.b(hmlVar));
            hxi hxiVarN = hmlVar.N();
            ics icsVarB = icj.b(hmlVar, icsVarI);
            fdae fdaeVar = jbb.a;
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
                hmlVar.j(fdaeVar);
            } else {
                hmlVar.z();
            }
            fdat fdatVar = jbb.e;
            hsk.b(hmlVar, ixmVarA, fdatVar);
            fdat fdatVar2 = jbb.d;
            hsk.b(hmlVar, hxiVarN, fdatVar2);
            fdat fdatVar3 = jbb.f;
            if (hmlVar.H()) {
                cxaVar = cxaVar2;
                i = i2;
            } else {
                cxaVar = cxaVar2;
                i = i2;
                if (!fdbq.f(hmlVar.f(), Integer.valueOf(iA2))) {
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVar, icsVarB, fdatVar4);
                ics icsVarD = egq.d(icoVar, i3 == 2 ? 0.85f : 0.7f);
                ixm ixmVarA2 = edl.a(ecr.e, ibw.j, hmlVar, 54);
                iA = cwdt.a(hmg.b(hmlVar));
                hxi hxiVarN2 = hmlVar.N();
                ics icsVarB2 = icj.b(hmlVar, icsVarD);
                hmlVar.M();
                hmlVar.x();
                if (hmlVar.H()) {
                    hmlVar.z();
                } else {
                    hmlVar.j(fdaeVar);
                }
                hsk.b(hmlVar, ixmVarA2, fdatVar);
                hsk.b(hmlVar, hxiVarN2, fdatVar2);
                if (!hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmlVar.y(numValueOf);
                    hmlVar.h(numValueOf, fdatVar3);
                }
                hsk.b(hmlVar, icsVarB2, fdatVar4);
                cwcv cwcvVar = cwemVar.a;
                hmlVar.v(5004770);
                objF = hmlVar.f();
                if (objF == obj5) {
                    objF = new fdap() { // from class: cwdv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj6) {
                            hoxVar.b(Integer.valueOf((int) (((kjg) obj6).a & 4294967295L)));
                            return fctx.a;
                        }
                    };
                    hmlVar.y(objF);
                }
                hmlVar.o();
                cwcy.a(dbsVar, cwcvVar, cxaVar, egq.w(iye.a(icoVar, (fdap) objF), 0.0f, 0.0f, 200.0f, 200.0f, 3), hmlVar, i);
                cwch.d(cwemVar.b, cwemVar.e, hmlVar, 0);
                hmlVar.n();
                hmlVar.n();
                hmlVar.o();
            }
            Integer numValueOf2 = Integer.valueOf(iA2);
            hmlVar.y(numValueOf2);
            hmlVar.h(numValueOf2, fdatVar3);
            fdat fdatVar42 = jbb.c;
            hsk.b(hmlVar, icsVarB, fdatVar42);
            ics icsVarD2 = egq.d(icoVar, i3 == 2 ? 0.85f : 0.7f);
            ixm ixmVarA22 = edl.a(ecr.e, ibw.j, hmlVar, 54);
            iA = cwdt.a(hmg.b(hmlVar));
            hxi hxiVarN22 = hmlVar.N();
            ics icsVarB22 = icj.b(hmlVar, icsVarD2);
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
            }
            hsk.b(hmlVar, ixmVarA22, fdatVar);
            hsk.b(hmlVar, hxiVarN22, fdatVar2);
            if (!hmlVar.H()) {
                Integer numValueOf3 = Integer.valueOf(iA);
                hmlVar.y(numValueOf3);
                hmlVar.h(numValueOf3, fdatVar3);
                hsk.b(hmlVar, icsVarB22, fdatVar42);
                cwcv cwcvVar2 = cwemVar.a;
                hmlVar.v(5004770);
                objF = hmlVar.f();
                if (objF == obj5) {
                }
                hmlVar.o();
                cwcy.a(dbsVar, cwcvVar2, cxaVar, egq.w(iye.a(icoVar, (fdap) objF), 0.0f, 0.0f, 200.0f, 200.0f, 3), hmlVar, i);
                cwch.d(cwemVar.b, cwemVar.e, hmlVar, 0);
                hmlVar.n();
                hmlVar.n();
                hmlVar.o();
            }
        }
        return fctx.a;
    }
}
