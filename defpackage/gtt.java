package defpackage;

import androidx.compose.foundation.layout.SizeElement;
import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gtt {
    public static final izp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        kis.a(4.0f, 44.0f);
        kis.a(44.0f, 4.0f);
        a = new izp(gtl.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float a(float f, float f2, float f3) {
        float f4 = f2 - f;
        return fddu.e(f4 == 0.0f ? 0.0f : (f3 - f) / f4, 0.0f, 1.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float b(float f, float f2, float f3, float f4, float f5) {
        return kjx.b(f4, f5, a(f, f2, f3));
    }

    /* JADX DEBUG: Class process forced to load method for inline: dvc.a(ics, dvi, dwm, boolean, ebk, boolean, fdau, boolean, int):ics */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final ics icsVar, gtx gtxVar, final boolean z, final ebk ebkVar, final fdau fdauVar, fdau fdauVar2, hml hmlVar, final int i) {
        int i2;
        final gtx gtxVar2;
        fdau fdauVar3;
        boolean z2;
        ico icoVar;
        dwm dwmVar;
        dwm dwmVar2;
        ico icoVar2;
        float f;
        boolean zF;
        Object objS;
        int iA;
        fdat fdatVar;
        boolean zF2;
        Object objS2;
        int iA2;
        int iA3;
        fdau fdauVar4 = fdauVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(898172835);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(gtxVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(ebkVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.F(fdauVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.F(fdauVar4) ? 65536 : 131072;
        }
        int i4 = i2;
        if (hmlVarC.J((74899 & i4) != 74898, i4 & 1)) {
            boolean z3 = hmlVarC.e(jmh.j) == kji.b;
            gtxVar.d = z3;
            if (gtxVar.e == dwm.b && z3) {
                z2 = true;
            } else {
                dwm dwmVar3 = dwm.a;
                z2 = false;
            }
            ico icoVar3 = ics.e;
            ics icsVarC = z ? itf.c(icoVar3, gtxVar, ebkVar, new gts(gtxVar)) : icoVar3;
            dwm dwmVar4 = gtxVar.e;
            boolean zL = gtxVar.l();
            boolean zF3 = hmlVarC.F(gtxVar);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS3 = hmwVar.S();
            if (zF3) {
                icoVar = icoVar3;
            } else {
                icoVar = icoVar3;
                if (objS3 == hmk.a) {
                }
                ics icsVar2 = icsVarC;
                ico icoVar4 = icoVar;
                ics icsVarA = dvc.a(icoVar4, gtxVar, dwmVar4, z, ebkVar, zL, (fdau) objS3, z2, 32);
                boolean z4 = z2;
                gtxVar2 = gtxVar;
                dwm dwmVar5 = gtxVar2.e;
                dwmVar = dwm.a;
                ics icsVarY = dwmVar5 != dwmVar ? egq.y(iwa.a(icoVar4, gsu.a)) : egq.A(iwa.a(icoVar4, gsu.a));
                ics icsVarA2 = gks.a(icsVar);
                dwmVar2 = gtxVar2.e;
                if (dwmVar2 != dwmVar) {
                    icoVar2 = icoVar4;
                    f = 16.0f;
                } else {
                    icoVar2 = icoVar4;
                    f = 4.0f;
                }
                ics icsVarA3 = jsh.c(icsVarA2.a(new SizeElement(f, dwmVar2 != dwmVar ? 4.0f : 16.0f, Float.NaN, Float.NaN, false)), false, new fdap() { // from class: gtf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        jto jtoVar = (jto) obj;
                        izp izpVar = gtt.a;
                        if (!z) {
                            jtk.c(jtoVar);
                        }
                        final gtx gtxVar3 = gtxVar2;
                        fdap fdapVar = new fdap() { // from class: gtk
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                boolean z5;
                                float fFloatValue = ((Float) obj2).floatValue();
                                izp izpVar2 = gtt.a;
                                gtx gtxVar4 = gtxVar3;
                                fddm fddmVar = gtxVar4.i;
                                float fE = fddu.e(fFloatValue, ((Number) fddmVar.c()).floatValue(), ((Number) fddmVar.b()).floatValue());
                                if (fE == gtxVar4.d()) {
                                    z5 = false;
                                } else {
                                    if (fE != gtxVar4.d()) {
                                        fdap fdapVar2 = gtxVar4.b;
                                        if (fdapVar2 != null) {
                                            fdapVar2.invoke(Float.valueOf(fE));
                                        } else {
                                            gtxVar4.k(fE);
                                        }
                                    }
                                    fdae fdaeVar = gtxVar4.a;
                                    if (fdaeVar != null) {
                                        fdaeVar.invoke();
                                    }
                                    z5 = true;
                                }
                                return Boolean.valueOf(z5);
                            }
                        };
                        fdeh[] fdehVarArr = jtk.a;
                        jtoVar.e(jsa.h, new jrn(null, fdapVar));
                        return fctx.a;
                    }
                }).a(hfh.a);
                final float fD = gtxVar2.d();
                fddm fddmVar = gtxVar2.i;
                ics icsVar3 = icsVarY;
                final fddm fddmVar2 = new fddm(((Number) fddmVar.c()).floatValue(), ((Number) fddmVar.b()).floatValue());
                ico icoVar5 = icoVar2;
                ics icsVarA4 = iqk.a(dme.a(jsh.c(icsVarA3, true, new fdap() { // from class: doy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        Float fValueOf = Float.valueOf(fD);
                        fddm fddmVar3 = fddmVar2;
                        jtk.p((jto) obj, new jrv(((Number) fddu.t(fValueOf, fddmVar3)).floatValue(), fddmVar3));
                        return fctx.a;
                    }
                }), z, ebkVar), new gtp(z, gtxVar2.b, fddmVar, z4, gtxVar2.d(), gtxVar2.a)).a(icsVar2).a(icsVarA);
                zF = hmlVarC.F(gtxVar2);
                objS = hmwVar.S();
                if (!zF || objS == hmk.a) {
                    objS = new gtn(gtxVar2);
                    hmwVar.af(objS);
                }
                ixm ixmVar = (ixm) objS;
                iA = hmg.a(hmlVarC);
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVarA4);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                fdat fdatVar2 = jbb.e;
                hsk.b(hmlVarC, ixmVar, fdatVar2);
                fdat fdatVar3 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk, fdatVar3);
                fdatVar = jbb.f;
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                zF2 = hmlVarC.F(gtxVar2);
                objS2 = hmwVar.S();
                if (!zF2 || objS2 == hmk.a) {
                    objS2 = new fdap() { // from class: gti
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            long j = ((kjg) obj).a;
                            izp izpVar = gtt.a;
                            gtx gtxVar3 = gtxVar2;
                            gtxVar3.l.i((int) (j >> 32));
                            gtxVar3.m.i((int) (j & 4294967295L));
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS2);
                }
                ics icsVarA5 = iye.a(icsVar3, (fdap) objS2);
                iby ibyVar = ibw.a;
                ixm ixmVarA = ecz.a(ibyVar, false);
                iA2 = hmg.a(hmlVarC);
                hxi hxiVarAk2 = hmwVar.ak();
                ics icsVarB2 = icj.b(hmlVarC, icsVarA5);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA, fdatVar2);
                hsk.b(hmlVarC, hxiVarAk2, fdatVar3);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                    Integer numValueOf2 = Integer.valueOf(iA2);
                    hmwVar.af(numValueOf2);
                    hmlVarC.h(numValueOf2, fdatVar);
                }
                hsk.b(hmlVarC, icsVarB2, fdatVar4);
                int i5 = (i4 >> 3) & 14;
                fdauVar.a(gtxVar2, hmlVarC, Integer.valueOf(((i4 >> 9) & 112) | i5));
                hmlVarC.n();
                ics icsVarA6 = iwa.a(icoVar5, gsu.b);
                ixm ixmVarA2 = ecz.a(ibyVar, false);
                iA3 = hmg.a(hmlVarC);
                hxi hxiVarAk3 = hmwVar.ak();
                ics icsVarB3 = icj.b(hmlVarC, icsVarA6);
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA2, fdatVar2);
                hsk.b(hmlVarC, hxiVarAk3, fdatVar3);
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA3))) {
                    Integer numValueOf3 = Integer.valueOf(iA3);
                    hmwVar.af(numValueOf3);
                    hmlVarC.h(numValueOf3, fdatVar);
                }
                hsk.b(hmlVarC, icsVarB3, fdatVar4);
                fdau fdauVar5 = fdauVar2;
                fdauVar5.a(gtxVar2, hmlVarC, Integer.valueOf(i5 | ((i4 >> 12) & 112)));
                hmlVarC.n();
                hmlVarC.n();
                fdauVar3 = fdauVar5;
            }
            objS3 = new gto(gtxVar, null);
            hmwVar.af(objS3);
            ics icsVar22 = icsVarC;
            ico icoVar42 = icoVar;
            ics icsVarA7 = dvc.a(icoVar42, gtxVar, dwmVar4, z, ebkVar, zL, (fdau) objS3, z2, 32);
            boolean z42 = z2;
            gtxVar2 = gtxVar;
            dwm dwmVar52 = gtxVar2.e;
            dwmVar = dwm.a;
            if (dwmVar52 != dwmVar) {
            }
            ics icsVarA22 = gks.a(icsVar);
            dwmVar2 = gtxVar2.e;
            if (dwmVar2 != dwmVar) {
            }
            ics icsVarA32 = jsh.c(icsVarA22.a(new SizeElement(f, dwmVar2 != dwmVar ? 4.0f : 16.0f, Float.NaN, Float.NaN, false)), false, new fdap() { // from class: gtf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    jto jtoVar = (jto) obj;
                    izp izpVar = gtt.a;
                    if (!z) {
                        jtk.c(jtoVar);
                    }
                    final gtx gtxVar3 = gtxVar2;
                    fdap fdapVar = new fdap() { // from class: gtk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            boolean z5;
                            float fFloatValue = ((Float) obj2).floatValue();
                            izp izpVar2 = gtt.a;
                            gtx gtxVar4 = gtxVar3;
                            fddm fddmVar3 = gtxVar4.i;
                            float fE = fddu.e(fFloatValue, ((Number) fddmVar3.c()).floatValue(), ((Number) fddmVar3.b()).floatValue());
                            if (fE == gtxVar4.d()) {
                                z5 = false;
                            } else {
                                if (fE != gtxVar4.d()) {
                                    fdap fdapVar2 = gtxVar4.b;
                                    if (fdapVar2 != null) {
                                        fdapVar2.invoke(Float.valueOf(fE));
                                    } else {
                                        gtxVar4.k(fE);
                                    }
                                }
                                fdae fdaeVar2 = gtxVar4.a;
                                if (fdaeVar2 != null) {
                                    fdaeVar2.invoke();
                                }
                                z5 = true;
                            }
                            return Boolean.valueOf(z5);
                        }
                    };
                    fdeh[] fdehVarArr = jtk.a;
                    jtoVar.e(jsa.h, new jrn(null, fdapVar));
                    return fctx.a;
                }
            }).a(hfh.a);
            final float fD2 = gtxVar2.d();
            fddm fddmVar3 = gtxVar2.i;
            ics icsVar32 = icsVarY;
            final fddm fddmVar22 = new fddm(((Number) fddmVar3.c()).floatValue(), ((Number) fddmVar3.b()).floatValue());
            ico icoVar52 = icoVar2;
            ics icsVarA42 = iqk.a(dme.a(jsh.c(icsVarA32, true, new fdap() { // from class: doy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    Float fValueOf = Float.valueOf(fD2);
                    fddm fddmVar32 = fddmVar22;
                    jtk.p((jto) obj, new jrv(((Number) fddu.t(fValueOf, fddmVar32)).floatValue(), fddmVar32));
                    return fctx.a;
                }
            }), z, ebkVar), new gtp(z, gtxVar2.b, fddmVar3, z42, gtxVar2.d(), gtxVar2.a)).a(icsVar22).a(icsVarA7);
            zF = hmlVarC.F(gtxVar2);
            objS = hmwVar.S();
            if (!zF) {
                objS = new gtn(gtxVar2);
                hmwVar.af(objS);
                ixm ixmVar2 = (ixm) objS;
                iA = hmg.a(hmlVarC);
                hxi hxiVarAk4 = hmwVar.ak();
                ics icsVarB4 = icj.b(hmlVarC, icsVarA42);
                fdae fdaeVar2 = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                }
                fdat fdatVar22 = jbb.e;
                hsk.b(hmlVarC, ixmVar2, fdatVar22);
                fdat fdatVar32 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk4, fdatVar32);
                fdatVar = jbb.f;
                if (!hmwVar.z) {
                    Integer numValueOf4 = Integer.valueOf(iA);
                    hmwVar.af(numValueOf4);
                    hmlVarC.h(numValueOf4, fdatVar);
                    fdat fdatVar42 = jbb.c;
                    hsk.b(hmlVarC, icsVarB4, fdatVar42);
                    zF2 = hmlVarC.F(gtxVar2);
                    objS2 = hmwVar.S();
                    if (!zF2) {
                        objS2 = new fdap() { // from class: gti
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                long j = ((kjg) obj).a;
                                izp izpVar = gtt.a;
                                gtx gtxVar3 = gtxVar2;
                                gtxVar3.l.i((int) (j >> 32));
                                gtxVar3.m.i((int) (j & 4294967295L));
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS2);
                        ics icsVarA52 = iye.a(icsVar32, (fdap) objS2);
                        iby ibyVar2 = ibw.a;
                        ixm ixmVarA3 = ecz.a(ibyVar2, false);
                        iA2 = hmg.a(hmlVarC);
                        hxi hxiVarAk22 = hmwVar.ak();
                        ics icsVarB22 = icj.b(hmlVarC, icsVarA52);
                        hmlVarC.x();
                        if (hmwVar.z) {
                        }
                        hsk.b(hmlVarC, ixmVarA3, fdatVar22);
                        hsk.b(hmlVarC, hxiVarAk22, fdatVar32);
                        if (!hmwVar.z) {
                            Integer numValueOf22 = Integer.valueOf(iA2);
                            hmwVar.af(numValueOf22);
                            hmlVarC.h(numValueOf22, fdatVar);
                            hsk.b(hmlVarC, icsVarB22, fdatVar42);
                            int i52 = (i4 >> 3) & 14;
                            fdauVar.a(gtxVar2, hmlVarC, Integer.valueOf(((i4 >> 9) & 112) | i52));
                            hmlVarC.n();
                            ics icsVarA62 = iwa.a(icoVar52, gsu.b);
                            ixm ixmVarA22 = ecz.a(ibyVar2, false);
                            iA3 = hmg.a(hmlVarC);
                            hxi hxiVarAk32 = hmwVar.ak();
                            ics icsVarB32 = icj.b(hmlVarC, icsVarA62);
                            hmlVarC.x();
                            if (hmwVar.z) {
                            }
                            hsk.b(hmlVarC, ixmVarA22, fdatVar22);
                            hsk.b(hmlVarC, hxiVarAk32, fdatVar32);
                            if (!hmwVar.z) {
                                Integer numValueOf32 = Integer.valueOf(iA3);
                                hmwVar.af(numValueOf32);
                                hmlVarC.h(numValueOf32, fdatVar);
                                hsk.b(hmlVarC, icsVarB32, fdatVar42);
                                fdau fdauVar52 = fdauVar2;
                                fdauVar52.a(gtxVar2, hmlVarC, Integer.valueOf(i52 | ((i4 >> 12) & 112)));
                                hmlVarC.n();
                                hmlVarC.n();
                                fdauVar3 = fdauVar52;
                            }
                        }
                    }
                }
            }
        } else {
            gtxVar2 = gtxVar;
            hmlVarC.s();
            fdauVar3 = fdauVar4;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final gtx gtxVar3 = gtxVar2;
            final fdau fdauVar6 = fdauVar3;
            hpxVarL.d = new fdat() { // from class: gtj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    ics icsVar4 = icsVar;
                    gtx gtxVar4 = gtxVar3;
                    boolean z5 = z;
                    ebk ebkVar2 = ebkVar;
                    int i6 = i;
                    gtt.c(icsVar4, gtxVar4, z5, ebkVar2, fdauVar, fdauVar6, hmlVar2, hpy.a(i6 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final float f, final fdap fdapVar, final ics icsVar, final boolean z, final fdae fdaeVar, gst gstVar, final ebk ebkVar, final fdau fdauVar, final fdau fdauVar2, final fddm fddmVar, hml hmlVar, final int i, final int i2) {
        int i3;
        gst gstVar2;
        ebk ebkVar2;
        fdau fdauVar3;
        fdau fdauVar4;
        int i4;
        hml hmlVar2;
        int i5 = i & 6;
        hml hmlVarC = hmlVar.c(985901935);
        if (i5 == 0) {
            i3 = (true != hmlVarC.A(f) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.E(z) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.F(fdaeVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            gstVar2 = gstVar;
            i3 |= true != hmlVarC.D(gstVar2) ? 65536 : 131072;
        } else {
            gstVar2 = gstVar;
        }
        if ((1572864 & i) == 0) {
            ebkVar2 = ebkVar;
            i3 |= true != hmlVarC.D(ebkVar2) ? 524288 : 1048576;
        } else {
            ebkVar2 = ebkVar;
        }
        if ((12582912 & i) == 0) {
            i3 |= true != hmlVarC.B(0) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i) == 0) {
            fdauVar3 = fdauVar;
            i3 |= true != hmlVarC.F(fdauVar3) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        } else {
            fdauVar3 = fdauVar;
        }
        if ((805306368 & i) == 0) {
            fdauVar4 = fdauVar2;
            i3 |= true != hmlVarC.F(fdauVar4) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        } else {
            fdauVar4 = fdauVar2;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (true != hmlVarC.D(fddmVar) ? 2 : 4);
        } else {
            i4 = i2;
        }
        if (hmlVarC.J(((i3 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true, i3 & 1)) {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            int i6 = i3;
            boolean z2 = ((29360128 & i3) == 8388608) | ((((i4 & 14) ^ 6) > 4 && hmlVarC.D(fddmVar)) || (i4 & 6) == 4);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (z2 || objS == hmk.a) {
                objS = new gtx(f, fdaeVar, fddmVar);
                hmwVar.af(objS);
            }
            gtx gtxVar = (gtx) objS;
            gtxVar.a = fdaeVar;
            gtxVar.b = fdapVar;
            gtxVar.k(f);
            int i7 = i6 >> 9;
            hmlVar2 = hmlVarC;
            e(gtxVar, icsVar, z, null, ebkVar2, fdauVar3, fdauVar4, hmlVar2, ((i6 >> 3) & 1008) | ((i6 >> 6) & 57344) | (458752 & i7) | (3670016 & i7));
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            final gst gstVar3 = gstVar2;
            hpxVarL.d = new fdat() { // from class: gth
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar3 = (hml) obj;
                    ((Integer) obj2).intValue();
                    float f2 = f;
                    fdap fdapVar2 = fdapVar;
                    ics icsVar2 = icsVar;
                    boolean z3 = z;
                    fdae fdaeVar2 = fdaeVar;
                    gst gstVar4 = gstVar3;
                    ebk ebkVar3 = ebkVar;
                    fdau fdauVar5 = fdauVar;
                    int i8 = i;
                    gtt.d(f2, fdapVar2, icsVar2, z3, fdaeVar2, gstVar4, ebkVar3, fdauVar5, fdauVar2, fddmVar, hmlVar3, hpy.a(i8 | 1), hpy.a(i2));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final gtx gtxVar, final ics icsVar, final boolean z, gst gstVar, final ebk ebkVar, final fdau fdauVar, final fdau fdauVar2, hml hmlVar, final int i) {
        gtx gtxVar2;
        int i2;
        final gst gstVar2;
        gst gstVarB;
        hml hmlVarC = hmlVar.c(409861960);
        if ((i & 6) == 0) {
            gtxVar2 = gtxVar;
            i2 = (true != hmlVarC.F(gtxVar2) ? 2 : 4) | i;
        } else {
            gtxVar2 = gtxVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(ebkVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.F(fdauVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.F(fdauVar2) ? 524288 : 1048576;
        }
        if (hmlVarC.J((599187 & i2) != 599186, i2 & 1)) {
            int i3 = i2 & (-7169);
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                gte gteVar = gte.a;
                gstVarB = gte.b(glz.a(hmlVarC));
            } else {
                hmlVarC.s();
                gstVarB = gstVar;
            }
            hmlVarC.l();
            int i4 = i3 >> 3;
            c(icsVar, gtxVar2, z, ebkVar, fdauVar, fdauVar2, hmlVarC, (i2 & 896) | ((i3 << 3) & 112) | (i4 & 14) | (i4 & 7168) | (57344 & i4) | (458752 & i4));
            gstVar2 = gstVarB;
        } else {
            hmlVarC.s();
            gstVar2 = gstVar;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gtg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    gtx gtxVar3 = gtxVar;
                    ics icsVar2 = icsVar;
                    boolean z2 = z;
                    gst gstVar3 = gstVar2;
                    ebk ebkVar2 = ebkVar;
                    int i5 = i;
                    gtt.e(gtxVar3, icsVar2, z2, gstVar3, ebkVar2, fdauVar, fdauVar2, hmlVar2, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
