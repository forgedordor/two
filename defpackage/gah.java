package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gah implements fdat {
    final /* synthetic */ gsp a;
    final /* synthetic */ fdat b;
    final /* synthetic */ fdjx c;
    final /* synthetic */ boolean d;
    final /* synthetic */ fdau e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gah(gsp gspVar, fdat fdatVar, fdjx fdjxVar, boolean z, fdau fdauVar) {
        this.a = gspVar;
        this.b = fdatVar;
        this.c = fdjxVar;
        this.d = z;
        this.e = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0166  */
    @Override // defpackage.fdat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        edp edpVar;
        fdat fdatVar;
        boolean zD;
        Object objF;
        fdat fdatVar2;
        fdat fdatVar3;
        fdat fdatVar4;
        int iA;
        hml hmlVar = (hml) obj;
        int iIntValue = ((Number) obj2).intValue();
        int i = iIntValue & 3;
        if (hmlVar.J(i != 2, iIntValue & 1)) {
            ico icoVar = ics.e;
            ics icsVarD = egq.d(icoVar, 1.0f);
            final gsp gspVar = this.a;
            ics icsVarA = gaj.a(icsVarD, gspVar);
            fdat fdatVar5 = this.b;
            final fdjx fdjxVar = this.c;
            final boolean z = this.d;
            fdau fdauVar = this.e;
            ixm ixmVarA = edl.a(ecr.c, ibw.j, hmlVar, 0);
            int iA2 = hmg.a(hmlVar);
            hxi hxiVarN = hmlVar.N();
            ics icsVarB = icj.b(hmlVar, icsVarA);
            fdae fdaeVar = jbb.a;
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
                hmlVar.j(fdaeVar);
            } else {
                hmlVar.z();
            }
            fdat fdatVar6 = jbb.e;
            hsk.b(hmlVar, ixmVarA, fdatVar6);
            fdat fdatVar7 = jbb.d;
            hsk.b(hmlVar, hxiVarN, fdatVar7);
            fdat fdatVar8 = jbb.f;
            if (hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(iA2))) {
                Integer numValueOf = Integer.valueOf(iA2);
                hmlVar.y(numValueOf);
                hmlVar.h(numValueOf, fdatVar8);
            }
            fdat fdatVar9 = jbb.c;
            hsk.b(hmlVar, icsVarB, fdatVar9);
            edp edpVar2 = edp.a;
            if (fdatVar5 != null) {
                hmlVar.v(-1044081427);
                final String strB = hjw.b(R.string.m3c_bottom_sheet_collapse_description, hmlVar);
                final String strB2 = hjw.b(R.string.m3c_bottom_sheet_dismiss_description, hmlVar);
                final String strB3 = hjw.b(R.string.m3c_bottom_sheet_expand_description, hmlVar);
                ics icsVarA2 = edp.a(icoVar, ibw.k);
                boolean zD2 = hmlVar.D(gspVar) | hmlVar.F(fdjxVar);
                Object objF2 = hmlVar.f();
                if (zD2) {
                    fdatVar = fdatVar8;
                } else {
                    fdatVar = fdatVar8;
                    if (objF2 == hmk.a) {
                    }
                    ics icsVarG = icj.g(icsVarA2, new dlf((fdae) objF2));
                    zD = hmlVar.D(gspVar) | hmlVar.E(z) | hmlVar.D(strB3) | hmlVar.F(fdjxVar) | hmlVar.D(strB) | hmlVar.D(strB2);
                    objF = hmlVar.f();
                    if (!zD || objF == hmk.a) {
                        fdatVar2 = fdatVar6;
                        fdatVar3 = fdatVar7;
                        edpVar = edpVar2;
                        fdatVar4 = fdatVar;
                        fdap fdapVar = new fdap() { // from class: gaa
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                final gsp gspVar2 = gspVar;
                                jto jtoVar = (jto) obj3;
                                if (gspVar2.d.p().a.size() > 1 && z) {
                                    final fdjx fdjxVar2 = fdjxVar;
                                    gsq gsqVarC = gspVar2.c();
                                    gsq gsqVar = gsq.c;
                                    if (gsqVarC == gsqVar) {
                                        if (((Boolean) gspVar2.d.b.invoke(gsq.b)).booleanValue()) {
                                            jtk.f(jtoVar, strB3, new fdae() { // from class: fzw
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdae
                                                public final Object invoke() {
                                                    fdil.d(fdjxVar2, null, null, new gae(gspVar2, null), 3);
                                                    return true;
                                                }
                                            });
                                        }
                                    } else if (((Boolean) gspVar2.d.b.invoke(gsqVar)).booleanValue()) {
                                        jtk.a(jtoVar, strB, new fdae() { // from class: fzx
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                fdil.d(fdjxVar2, null, null, new gaf(gspVar2, null), 3);
                                                return true;
                                            }
                                        });
                                    }
                                    if (!gspVar2.b) {
                                        jtk.d(jtoVar, strB2, new fdae() { // from class: fzy
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                fdil.d(fdjxVar2, null, null, new gag(gspVar2, null), 3);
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
                        fdatVar2 = fdatVar6;
                        fdatVar3 = fdatVar7;
                        edpVar = edpVar2;
                        fdatVar4 = fdatVar;
                    }
                    ics icsVarC = jsh.c(icsVarG, true, (fdap) objF);
                    ixm ixmVarA2 = ecz.a(ibw.a, false);
                    iA = hmg.a(hmlVar);
                    hxi hxiVarN2 = hmlVar.N();
                    ics icsVarB2 = icj.b(hmlVar, icsVarC);
                    hmlVar.M();
                    hmlVar.x();
                    if (hmlVar.H()) {
                        hmlVar.z();
                    } else {
                        hmlVar.j(fdaeVar);
                    }
                    hsk.b(hmlVar, ixmVarA2, fdatVar2);
                    hsk.b(hmlVar, hxiVarN2, fdatVar3);
                    if (!hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(iA))) {
                        Integer numValueOf2 = Integer.valueOf(iA);
                        hmlVar.y(numValueOf2);
                        hmlVar.h(numValueOf2, fdatVar4);
                    }
                    hsk.b(hmlVar, icsVarB2, fdatVar9);
                    fdatVar5.a(hmlVar, 0);
                    hmlVar.n();
                    hmlVar.o();
                }
                objF2 = new fdae() { // from class: fzz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        gsp gspVar2 = gspVar;
                        int iOrdinal = gspVar2.c().ordinal();
                        fdjx fdjxVar2 = fdjxVar;
                        if (iOrdinal == 1) {
                            fdil.d(fdjxVar2, null, null, new gab(gspVar2, null), 3);
                        } else if (iOrdinal != 2) {
                            fdil.d(fdjxVar2, null, null, new gad(gspVar2, null), 3);
                        } else {
                            fdil.d(fdjxVar2, null, null, new gac(gspVar2, null), 3);
                        }
                        return fctx.a;
                    }
                };
                hmlVar.y(objF2);
                ics icsVarG2 = icj.g(icsVarA2, new dlf((fdae) objF2));
                zD = hmlVar.D(gspVar) | hmlVar.E(z) | hmlVar.D(strB3) | hmlVar.F(fdjxVar) | hmlVar.D(strB) | hmlVar.D(strB2);
                objF = hmlVar.f();
                if (zD) {
                    fdatVar2 = fdatVar6;
                    fdatVar3 = fdatVar7;
                    edpVar = edpVar2;
                    fdatVar4 = fdatVar;
                    fdap fdapVar2 = new fdap() { // from class: gaa
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj3) {
                            final gsp gspVar2 = gspVar;
                            jto jtoVar = (jto) obj3;
                            if (gspVar2.d.p().a.size() > 1 && z) {
                                final fdjx fdjxVar2 = fdjxVar;
                                gsq gsqVarC = gspVar2.c();
                                gsq gsqVar = gsq.c;
                                if (gsqVarC == gsqVar) {
                                    if (((Boolean) gspVar2.d.b.invoke(gsq.b)).booleanValue()) {
                                        jtk.f(jtoVar, strB3, new fdae() { // from class: fzw
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdae
                                            public final Object invoke() {
                                                fdil.d(fdjxVar2, null, null, new gae(gspVar2, null), 3);
                                                return true;
                                            }
                                        });
                                    }
                                } else if (((Boolean) gspVar2.d.b.invoke(gsqVar)).booleanValue()) {
                                    jtk.a(jtoVar, strB, new fdae() { // from class: fzx
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            fdil.d(fdjxVar2, null, null, new gaf(gspVar2, null), 3);
                                            return true;
                                        }
                                    });
                                }
                                if (!gspVar2.b) {
                                    jtk.d(jtoVar, strB2, new fdae() { // from class: fzy
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            fdil.d(fdjxVar2, null, null, new gag(gspVar2, null), 3);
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
                    ics icsVarB22 = icj.b(hmlVar, icsVarC2);
                    hmlVar.M();
                    hmlVar.x();
                    if (hmlVar.H()) {
                    }
                    hsk.b(hmlVar, ixmVarA22, fdatVar2);
                    hsk.b(hmlVar, hxiVarN22, fdatVar3);
                    if (!hmlVar.H()) {
                        Integer numValueOf22 = Integer.valueOf(iA);
                        hmlVar.y(numValueOf22);
                        hmlVar.h(numValueOf22, fdatVar4);
                        hsk.b(hmlVar, icsVarB22, fdatVar9);
                        fdatVar5.a(hmlVar, 0);
                        hmlVar.n();
                        hmlVar.o();
                    }
                }
            } else {
                edpVar = edpVar2;
                hmlVar.v(-1040685253);
                hmlVar.o();
            }
            fdauVar.a(edpVar, hmlVar, 6);
            hmlVar.n();
        } else {
            hmlVar.s();
        }
        return fctx.a;
    }
}
