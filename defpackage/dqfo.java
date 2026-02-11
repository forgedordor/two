package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dqfo implements fdau {
    final /* synthetic */ dqix a;
    final /* synthetic */ dqfz b;
    final /* synthetic */ boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqfo(dqix dqixVar, dqfz dqfzVar, boolean z) {
        this.a = dqixVar;
        this.b = dqfzVar;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017c  */
    @Override // defpackage.fdau
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        edk edkVar = (edk) obj;
        hml hmlVar = (hml) obj2;
        int iIntValue = ((Number) obj3).intValue();
        edkVar.getClass();
        boolean z = true;
        if ((iIntValue & 6) == 0) {
            iIntValue |= true != hmlVar.D(edkVar) ? 2 : 4;
        }
        if ((iIntValue & 19) == 18 && hmlVar.I()) {
            hmlVar.s();
        } else {
            float fD = edkVar.d();
            ics icsVarD = egq.d(egq.e(ics.e, 56.0f), 1.0f);
            final dqix dqixVar = this.a;
            final dqfz dqfzVar = this.b;
            boolean z2 = this.c;
            ixm ixmVarA = egk.a(ecr.g(8.0f), ibw.n, hmlVar, 54);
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
            boolean z3 = dqixVar instanceof dqiv;
            egp egpVar = egp.a;
            if (z3) {
                hmlVar.v(1990569241);
                hmlVar.v(5004770);
                boolean zF = hmlVar.F(dqfzVar);
                Object objF = hmlVar.f();
                if (zF || objF == hmk.a) {
                    objF = new fdae() { // from class: dqfj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            dqfy.a(dqfzVar, false, true, null, 4);
                            return fctx.a;
                        }
                    };
                    hmlVar.y(objF);
                }
                hmlVar.o();
                dqfp.c(egpVar, (fdae) objF, hmlVar, 6);
                hmlVar.o();
            } else {
                hmlVar.v(1990675788);
                hmlVar.v(5004770);
                boolean zF2 = hmlVar.F(dqfzVar);
                Object objF2 = hmlVar.f();
                if (zF2 || objF2 == hmk.a) {
                    objF2 = new fdae() { // from class: dqfk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            dqfy.a(dqfzVar, false, false, null, 6);
                            return fctx.a;
                        }
                    };
                    hmlVar.y(objF2);
                }
                hmlVar.o();
                dqfp.e(egpVar, (fdae) objF2, hmlVar, 6);
                hmlVar.o();
            }
            if (z3) {
                hmlVar.v(-2013990024);
                hmlVar.v(5004770);
                boolean zF3 = hmlVar.F(dqfzVar);
                Object objF3 = hmlVar.f();
                if (zF3 || objF3 == hmk.a) {
                    objF3 = new fdae() { // from class: dqfl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            dqfzVar.b();
                            return fctx.a;
                        }
                    };
                    hmlVar.y(objF3);
                }
                hmlVar.o();
                dqfp.d(egpVar, fD, (fdae) objF3, hmlVar, 6);
                hmlVar.o();
            } else if (dqixVar instanceof dqiw) {
                hmlVar.v(-2013986811);
                hmlVar.v(5004770);
                boolean zF4 = hmlVar.F(dqfzVar);
                Object objF4 = hmlVar.f();
                if (zF4 || objF4 == hmk.a) {
                    objF4 = new fdae() { // from class: dqfm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            dqfzVar.c();
                            return fctx.a;
                        }
                    };
                    hmlVar.y(objF4);
                }
                hmlVar.o();
                dqfp.f(egpVar, true, fD, (fdae) objF4, hmlVar, 54, 0);
                hmlVar.o();
            } else {
                if (!(dqixVar instanceof dqiu)) {
                    hmlVar.v(-2013991453);
                    hmlVar.o();
                    throw new fctg();
                }
                hmlVar.v(-2013980952);
                dqfp.f(egpVar, false, fD, null, hmlVar, 54, 4);
                hmlVar.o();
            }
            if (!z3) {
                if (dqixVar instanceof dqiw) {
                    if (z2) {
                        z = false;
                    }
                } else if (!(dqixVar instanceof dqiu)) {
                    throw new fctg();
                }
                hmlVar.v(-1633490746);
                boolean zD = hmlVar.D(dqixVar) | hmlVar.F(dqfzVar);
                Object objF5 = hmlVar.f();
                if (zD || objF5 == hmk.a) {
                    objF5 = new fdae() { // from class: dqfn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            dqix dqixVar2 = dqixVar;
                            boolean z4 = dqixVar2 instanceof dqiw;
                            dqfz dqfzVar2 = dqfzVar;
                            if (z4) {
                                dqfzVar2.d(null);
                            } else {
                                if (!(dqixVar2 instanceof dqiu)) {
                                    throw new IllegalStateException("Should not attach a file to draft when in pre-recording state.");
                                }
                                dqiu dqiuVar = (dqiu) dqixVar2;
                                dqbw dqbwVar = dqiuVar.g;
                                dqiuVar.f.a();
                                dqfzVar2.d(dqbwVar);
                            }
                            return fctx.a;
                        }
                    };
                    hmlVar.y(objF5);
                }
                hmlVar.o();
                dqfp.b(egpVar, z, (fdae) objF5, hmlVar, 6);
                hmlVar.n();
            }
        }
        return fctx.a;
    }
}
