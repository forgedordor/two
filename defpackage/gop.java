package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gop implements fdat {
    final /* synthetic */ fdat a;
    final /* synthetic */ ddp b;
    final /* synthetic */ gsp c;
    final /* synthetic */ fdat d;
    final /* synthetic */ fdae e;
    final /* synthetic */ fdjx f;
    final /* synthetic */ boolean g;
    final /* synthetic */ fdau h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gop(fdat fdatVar, ddp ddpVar, gsp gspVar, fdat fdatVar2, fdae fdaeVar, fdjx fdjxVar, boolean z, fdau fdauVar) {
        this.a = fdatVar;
        this.b = ddpVar;
        this.c = gspVar;
        this.d = fdatVar2;
        this.e = fdaeVar;
        this.f = fdjxVar;
        this.g = z;
        this.h = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01bd  */
    /* JADX WARN: Type inference failed for: r5v2, types: [ehc, java.lang.Object] */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        fdau fdauVar;
        edp edpVar;
        boolean zE;
        Object objF;
        fdat fdatVar;
        fdat fdatVar2;
        fdat fdatVar3;
        int iA;
        hml hmlVar = (hml) obj;
        int iIntValue = ((Number) obj2).intValue();
        int i = iIntValue & 3;
        if (hmlVar.J(i != 2, iIntValue & 1)) {
            ico icoVar = ics.e;
            ics icsVarB = ehm.b(egq.d(icoVar, 1.0f), this.a.a(hmlVar, 0));
            final ddp ddpVar = this.b;
            boolean zF = hmlVar.F(ddpVar);
            Object objF2 = hmlVar.f();
            if (zF || objF2 == hmk.a) {
                objF2 = new fdap() { // from class: goi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        ikl iklVar = (ikl) obj3;
                        float fFloatValue = ((Number) ddpVar.d()).floatValue();
                        float fB = gos.b(iklVar, fFloatValue);
                        float fC = gos.c(iklVar, fFloatValue);
                        iklVar.y(fC == 0.0f ? 1.0f : fB / fC);
                        iklVar.C(gos.a);
                        return fctx.a;
                    }
                };
                hmlVar.y(objF2);
            }
            ics icsVarA = ijn.a(icsVarB, (fdap) objF2);
            final gsp gspVar = this.c;
            ics icsVarA2 = gaj.a(icsVarA, gspVar);
            fdat fdatVar4 = this.d;
            final fdae fdaeVar = this.e;
            final fdjx fdjxVar = this.f;
            final boolean z = this.g;
            fdau fdauVar2 = this.h;
            ixm ixmVarA = edl.a(ecr.c, ibw.j, hmlVar, 0);
            int iA2 = hmg.a(hmlVar);
            hxi hxiVarN = hmlVar.N();
            ics icsVarB2 = icj.b(hmlVar, icsVarA2);
            fdae fdaeVar2 = jbb.a;
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
                hmlVar.j(fdaeVar2);
            } else {
                hmlVar.z();
            }
            fdat fdatVar5 = jbb.e;
            hsk.b(hmlVar, ixmVarA, fdatVar5);
            fdat fdatVar6 = jbb.d;
            hsk.b(hmlVar, hxiVarN, fdatVar6);
            fdat fdatVar7 = jbb.f;
            if (hmlVar.H()) {
                fdauVar = fdauVar2;
            } else {
                fdauVar = fdauVar2;
                if (!fdbq.f(hmlVar.f(), Integer.valueOf(iA2))) {
                }
                fdat fdatVar8 = jbb.c;
                hsk.b(hmlVar, icsVarB2, fdatVar8);
                edp edpVar2 = edp.a;
                if (fdatVar4 == null) {
                    hmlVar.v(1352929185);
                    final String strB = hjw.b(R.string.m3c_bottom_sheet_collapse_description, hmlVar);
                    final String strB2 = hjw.b(R.string.m3c_bottom_sheet_dismiss_description, hmlVar);
                    final String strB3 = hjw.b(R.string.m3c_bottom_sheet_expand_description, hmlVar);
                    ics icsVarA3 = edp.a(icoVar, ibw.k);
                    boolean zD = hmlVar.D(gspVar) | hmlVar.D(fdaeVar) | hmlVar.F(fdjxVar);
                    Object objF3 = hmlVar.f();
                    if (zD) {
                        edpVar = edpVar2;
                    } else {
                        edpVar = edpVar2;
                        if (objF3 == hmk.a) {
                        }
                        ics icsVarG = icj.g(icsVarA3, new dlf((fdae) objF3));
                        zE = hmlVar.E(z) | hmlVar.D(gspVar) | hmlVar.D(strB2) | hmlVar.D(fdaeVar) | hmlVar.D(strB3) | hmlVar.F(fdjxVar) | hmlVar.D(strB);
                        objF = hmlVar.f();
                        if (!zE || objF == hmk.a) {
                            fdatVar = fdatVar6;
                            fdatVar2 = fdatVar4;
                            fdatVar3 = fdatVar7;
                            fdap fdapVar = new fdap() { // from class: gok
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj3) {
                                    jto jtoVar = (jto) obj3;
                                    if (z) {
                                        final fdjx fdjxVar2 = fdjxVar;
                                        final fdae fdaeVar3 = fdaeVar;
                                        String str = strB2;
                                        final gsp gspVar2 = gspVar;
                                        jtk.d(jtoVar, str, new fdae() { // from class: gof
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                fdaeVar3.invoke();
                                                return true;
                                            }
                                        });
                                        if (gspVar2.c() == gsq.c) {
                                            jtk.f(jtoVar, strB3, new fdae() { // from class: gog
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdae
                                                public final Object invoke() {
                                                    if (((Boolean) gspVar2.d.b.invoke(gsq.b)).booleanValue()) {
                                                        fdil.d(fdjxVar2, null, null, new gon(gspVar2, null), 3);
                                                    }
                                                    return true;
                                                }
                                            });
                                        } else if (gspVar2.j()) {
                                            jtk.a(jtoVar, strB, new fdae() { // from class: goh
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdae
                                                public final Object invoke() {
                                                    gsp gspVar3 = gspVar2;
                                                    if (((Boolean) gspVar3.d.b.invoke(gsq.c)).booleanValue()) {
                                                        fdil.d(fdjxVar2, null, null, new goo(gspVar3, null), 3);
                                                    }
                                                    return true;
                                                }
                                            });
                                        }
                                    }
                                    return fctx.a;
                                }
                            };
                            hmlVar.y(fdapVar);
                            objF = fdapVar;
                        } else {
                            fdatVar = fdatVar6;
                            fdatVar2 = fdatVar4;
                            fdatVar3 = fdatVar7;
                        }
                        ics icsVarC = jsh.c(icsVarG, true, (fdap) objF);
                        ixm ixmVarA2 = ecz.a(ibw.a, false);
                        iA = hmg.a(hmlVar);
                        hxi hxiVarN2 = hmlVar.N();
                        ics icsVarB3 = icj.b(hmlVar, icsVarC);
                        hmlVar.M();
                        hmlVar.x();
                        if (hmlVar.H()) {
                            hmlVar.z();
                        } else {
                            hmlVar.j(fdaeVar2);
                        }
                        hsk.b(hmlVar, ixmVarA2, fdatVar5);
                        hsk.b(hmlVar, hxiVarN2, fdatVar);
                        if (!hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(iA))) {
                            Integer numValueOf = Integer.valueOf(iA);
                            hmlVar.y(numValueOf);
                            hmlVar.h(numValueOf, fdatVar3);
                        }
                        hsk.b(hmlVar, icsVarB3, fdatVar8);
                        fdatVar2.a(hmlVar, 0);
                        hmlVar.n();
                        hmlVar.o();
                    }
                    objF3 = new fdae() { // from class: goj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            gsp gspVar2 = gspVar;
                            int iOrdinal = gspVar2.c().ordinal();
                            fdjx fdjxVar2 = fdjxVar;
                            if (iOrdinal == 1) {
                                fdaeVar.invoke();
                            } else if (iOrdinal != 2) {
                                fdil.d(fdjxVar2, null, null, new gom(gspVar2, null), 3);
                            } else {
                                fdil.d(fdjxVar2, null, null, new gol(gspVar2, null), 3);
                            }
                            return fctx.a;
                        }
                    };
                    hmlVar.y(objF3);
                    ics icsVarG2 = icj.g(icsVarA3, new dlf((fdae) objF3));
                    zE = hmlVar.E(z) | hmlVar.D(gspVar) | hmlVar.D(strB2) | hmlVar.D(fdaeVar) | hmlVar.D(strB3) | hmlVar.F(fdjxVar) | hmlVar.D(strB);
                    objF = hmlVar.f();
                    if (zE) {
                        fdatVar = fdatVar6;
                        fdatVar2 = fdatVar4;
                        fdatVar3 = fdatVar7;
                        fdap fdapVar2 = new fdap() { // from class: gok
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                jto jtoVar = (jto) obj3;
                                if (z) {
                                    final fdjx fdjxVar2 = fdjxVar;
                                    final fdae fdaeVar3 = fdaeVar;
                                    String str = strB2;
                                    final gsp gspVar2 = gspVar;
                                    jtk.d(jtoVar, str, new fdae() { // from class: gof
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            fdaeVar3.invoke();
                                            return true;
                                        }
                                    });
                                    if (gspVar2.c() == gsq.c) {
                                        jtk.f(jtoVar, strB3, new fdae() { // from class: gog
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                if (((Boolean) gspVar2.d.b.invoke(gsq.b)).booleanValue()) {
                                                    fdil.d(fdjxVar2, null, null, new gon(gspVar2, null), 3);
                                                }
                                                return true;
                                            }
                                        });
                                    } else if (gspVar2.j()) {
                                        jtk.a(jtoVar, strB, new fdae() { // from class: goh
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                gsp gspVar3 = gspVar2;
                                                if (((Boolean) gspVar3.d.b.invoke(gsq.c)).booleanValue()) {
                                                    fdil.d(fdjxVar2, null, null, new goo(gspVar3, null), 3);
                                                }
                                                return true;
                                            }
                                        });
                                    }
                                }
                                return fctx.a;
                            }
                        };
                        hmlVar.y(fdapVar2);
                        objF = fdapVar2;
                        ics icsVarC2 = jsh.c(icsVarG2, true, (fdap) objF);
                        ixm ixmVarA22 = ecz.a(ibw.a, false);
                        iA = hmg.a(hmlVar);
                        hxi hxiVarN22 = hmlVar.N();
                        ics icsVarB32 = icj.b(hmlVar, icsVarC2);
                        hmlVar.M();
                        hmlVar.x();
                        if (hmlVar.H()) {
                        }
                        hsk.b(hmlVar, ixmVarA22, fdatVar5);
                        hsk.b(hmlVar, hxiVarN22, fdatVar);
                        if (!hmlVar.H()) {
                            Integer numValueOf2 = Integer.valueOf(iA);
                            hmlVar.y(numValueOf2);
                            hmlVar.h(numValueOf2, fdatVar3);
                            hsk.b(hmlVar, icsVarB32, fdatVar8);
                            fdatVar2.a(hmlVar, 0);
                            hmlVar.n();
                            hmlVar.o();
                        }
                    }
                } else {
                    edpVar = edpVar2;
                    hmlVar.v(1355831405);
                    hmlVar.o();
                }
                fdauVar.a(edpVar, hmlVar, 6);
                hmlVar.n();
            }
            Integer numValueOf3 = Integer.valueOf(iA2);
            hmlVar.y(numValueOf3);
            hmlVar.h(numValueOf3, fdatVar7);
            fdat fdatVar82 = jbb.c;
            hsk.b(hmlVar, icsVarB2, fdatVar82);
            edp edpVar22 = edp.a;
            if (fdatVar4 == null) {
            }
            fdauVar.a(edpVar, hmlVar, 6);
            hmlVar.n();
        } else {
            hmlVar.s();
        }
        return fctx.a;
    }
}
