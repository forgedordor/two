package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afsp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final afrs afrsVar, final aftp aftpVar, final oxm oxmVar, final afts aftsVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        fcxy fcxyVar;
        hmw hmwVar;
        hpx hpxVarL;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(546411321);
        if (i3 == 0) {
            i2 = (true != ((i & 8) == 0 ? hmlVarC.D(afrsVar) : hmlVarC.F(afrsVar)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(aftpVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? hmlVarC.D(oxmVar) : hmlVarC.F(oxmVar)) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(aftsVar) ? 1024 : 2048;
        }
        if ((i2 & 1171) != 1170 || !hmlVarC.I()) {
            final List list = aftpVar.b;
            ejy ejyVarA = ekb.a(0, hmlVarC, 3);
            hmlVarC.v(1849434622);
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS = hmwVar2.S();
            Object obj = hmk.a;
            if (objS == obj) {
                fdae fdaeVar = new fdae() { // from class: afrw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        oxm oxmVar2 = oxmVar;
                        int iA = oxmVar2.a();
                        boolean z = oxmVar2.b().a instanceof orn;
                        boolean z2 = true;
                        if (iA <= 0 && z) {
                            z2 = false;
                        }
                        return Boolean.valueOf(z2);
                    }
                };
                hxn hxnVar = hrp.a;
                hnt hntVar = new hnt(fdaeVar, null);
                hmwVar2.af(hntVar);
                objS = hntVar;
            }
            hmwVar2.ab();
            if (((Boolean) ((hsf) objS).a()).booleanValue() && aftpVar.c) {
                hmlVarC.v(1115290695);
                kio kioVar = (kio) hmlVarC.e(jmh.e);
                float fEl = kioVar.el(ehv.f(hmlVarC).a(kioVar));
                hmwVar2.ab();
                egc egcVarH = efy.h(0.0f, 0.0f, 0.0f, fEl, 7);
                hmlVarC.v(1115298023);
                ico icoVar = ics.e;
                ics icsVarD = egq.d(icoVar, 1.0f);
                if (!aftsVar.b) {
                    icsVarD = dlbf.a(icsVarD, ejyVarA, new fdap() { // from class: afrz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: E */
                        /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: E */
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            int iMin;
                            eji ejiVar = (eji) obj2;
                            ejiVar.getClass();
                            ekgb ekgbVar = aftsVar.a;
                            int size = ekgbVar.size() - 1;
                            int i4 = 0;
                            while (true) {
                                if (i4 > size) {
                                    iMin = Math.min(i4, ekgbVar.size() - 1);
                                    break;
                                }
                                int i5 = ejiVar.a;
                                iMin = (i4 + size) / 2;
                                ajov ajovVar = (ajov) ekgbVar.get(iMin);
                                if (i5 <= ajovVar.d) {
                                    if (i5 >= ajovVar.b) {
                                        break;
                                    }
                                    size = iMin - 1;
                                } else {
                                    i4 = iMin + 1;
                                }
                            }
                            E e = ekgbVar.get(iMin);
                            e.getClass();
                            return ((ajov) e).a;
                        }
                    }, new dlbg(Float.valueOf(0.1f)), afrsVar.f);
                }
                afrr afrrVar = afrsVar.g;
                ics icsVarA = joj.a(icsVarD, "multi_share_list_");
                if (afrrVar.a) {
                    icsVarA = icsVarA.a(dkl.a(icoVar, glz.a(hmlVarC).F, ikj.a));
                }
                hmwVar2.ab();
                hmlVarC.v(-1224400529);
                int i4 = i2 & 14;
                boolean zF = hmlVarC.F(list) | (i4 == 4 || ((i2 & 8) != 0 && hmlVarC.F(afrsVar)));
                boolean z = (i2 & 112) == 32;
                int i5 = i2 & 896;
                boolean z2 = i5 == 256 || ((i2 & 512) != 0 && hmlVarC.F(oxmVar));
                boolean z3 = zF | z;
                Object objS2 = hmwVar2.S();
                if ((z3 | z2) || objS2 == obj) {
                    objS2 = new fdap() { // from class: afrx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            eio eioVar = (eio) obj2;
                            eioVar.getClass();
                            final List list2 = list;
                            int size = list2.size();
                            fdap fdapVar = new fdap() { // from class: afrt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj3) {
                                    return ((aftc) list2.get(((Integer) obj3).intValue())).a;
                                }
                            };
                            afrs afrsVar2 = afrsVar;
                            ejk.b(eioVar, size, fdapVar, new hxd(512959648, true, new afsa(list2, afrsVar2)), 4);
                            aftb aftbVar = aftpVar.a;
                            if (aftbVar != null) {
                                ejk.a(eioVar, "load_text", new hxd(-1294776472, true, new afsc(aftbVar)), 2);
                            }
                            oxm oxmVar2 = oxmVar;
                            ejk.b(eioVar, oxmVar2.a(), new oxi(new fdap() { // from class: afru
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj3) {
                                    afss afssVar = (afss) obj3;
                                    afssVar.getClass();
                                    return "list_".concat(afssVar.a);
                                }
                            }, oxmVar2), new hxd(-312620023, true, new afsd(oxmVar2, afrsVar2)), 4);
                            return fctx.a;
                        }
                    };
                    hmwVar2.af(objS2);
                }
                hmwVar2.ab();
                boolean z4 = false;
                eig.a(icsVarA, ejyVarA, egcVarH, false, null, null, null, false, null, (fdap) objS2, hmlVarC, 0, 504);
                hmlVar2 = hmlVarC;
                fctx fctxVar = fctx.a;
                hmlVar2.v(-1746271574);
                boolean zD = (i5 == 256 || ((i2 & 512) != 0 && hmlVar2.F(oxmVar))) | hmlVar2.D(ejyVarA) | (i4 == 4 || ((i2 & 8) != 0 && hmlVar2.F(afrsVar)));
                Object objS3 = hmwVar2.S();
                if (zD || objS3 == obj) {
                    fcxyVar = null;
                    objS3 = new afsl(afrsVar, ejyVarA, oxmVar, null);
                    hmwVar = hmwVar2;
                    hmwVar.af(objS3);
                } else {
                    hmwVar = hmwVar2;
                    fcxyVar = null;
                }
                hmwVar.ab();
                hob.g(fctxVar, (fdat) objS3, hmlVar2);
                hmlVar2.v(-1633490746);
                boolean zD2 = hmlVar2.D(ejyVarA);
                if (i4 == 4 || ((i2 & 8) != 0 && hmlVar2.F(afrsVar))) {
                    z4 = true;
                }
                boolean z5 = zD2 | z4;
                Object objS4 = hmwVar.S();
                if (z5 || objS4 == obj) {
                    objS4 = new afso(ejyVarA, afrsVar, fcxyVar);
                    hmwVar.af(objS4);
                }
                hmwVar.ab();
                hob.g(ejyVarA, (fdat) objS4, hmlVar2);
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: afry
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj2, Object obj3) {
                        ((Integer) obj3).intValue();
                        afrs afrsVar2 = afrsVar;
                        aftp aftpVar2 = aftpVar;
                        oxm oxmVar2 = oxmVar;
                        afsp.a(afrsVar2, aftpVar2, oxmVar2, aftsVar, (hml) obj2, hpy.a(i | 1));
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        hmlVarC.s();
        hmlVar2 = hmlVarC;
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(afrs afrsVar, hml hmlVar, final int i) {
        int i2;
        final afrs afrsVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-915801987);
        if (i3 == 0) {
            i2 = (true != ((i & 8) == 0 ? hmlVarC.D(afrsVar) : hmlVarC.F(afrsVar)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
            afrsVar2 = afrsVar;
        } else {
            fcyh fcyhVar = ((auut) hmlVarC.e(auwg.a)).a;
            afrsVar2 = afrsVar;
            a(afrsVar2, (aftp) hro.a(afrsVar.a, hmlVarC).a(), oxr.a(afrsVar.b, fcyhVar, hmlVarC, 0), (afts) hro.a(afrsVar.c, hmlVarC).a(), hmlVarC, (i2 & 14) | 520);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: afrv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    afsp.b(afrsVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
