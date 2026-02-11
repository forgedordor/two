package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gxu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final kew kewVar, final fdap fdapVar, final ics icsVar, final boolean z, final jyq jyqVar, final fdat fdatVar, final fdat fdatVar2, final fdat fdatVar3, final boolean z2, final kfp kfpVar, final fae faeVar, final fad fadVar, final int i, final int i2, final ikp ikpVar, final gxi gxiVar, hml hmlVar, final int i3, final int i4, final int i5) {
        int i6;
        fdap fdapVar2;
        ics icsVar2;
        int i7;
        int i8;
        fdat fdatVar4;
        fdat fdatVar5;
        fdat fdatVar6;
        boolean z3;
        boolean z4;
        int i9;
        int i10;
        hml hmlVar2;
        hml hmlVarC = hmlVar.c(-1126989771);
        if ((i3 & 6) == 0) {
            i6 = (true != hmlVarC.D(kewVar) ? 2 : 4) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            fdapVar2 = fdapVar;
            i6 |= true != hmlVarC.F(fdapVar2) ? 16 : 32;
        } else {
            fdapVar2 = fdapVar;
        }
        if ((i3 & 384) == 0) {
            icsVar2 = icsVar;
            i6 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
        } else {
            icsVar2 = icsVar;
        }
        if ((i3 & 3072) == 0) {
            i6 |= true != hmlVarC.E(z) ? 1024 : 2048;
        }
        if ((i3 & 24576) == 0) {
            i6 |= true != hmlVarC.E(false) ? 8192 : 16384;
        }
        if ((i3 & 196608) == 0) {
            i7 = 196608;
            i6 |= true != hmlVarC.D(jyqVar) ? 65536 : 131072;
        } else {
            i7 = 196608;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= true != hmlVarC.F(null) ? 524288 : 1048576;
        }
        if ((i3 & 12582912) == 0) {
            i8 = 12582912;
            fdatVar4 = fdatVar;
            i6 |= true != hmlVarC.F(fdatVar4) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        } else {
            i8 = 12582912;
            fdatVar4 = fdatVar;
        }
        if ((100663296 & i3) == 0) {
            i6 |= true != hmlVarC.F(null) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i3) == 0) {
            fdatVar5 = fdatVar2;
            i6 |= true != hmlVarC.F(fdatVar5) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        } else {
            fdatVar5 = fdatVar2;
        }
        int i11 = i4 | 54;
        if ((i4 & 384) == 0) {
            fdatVar6 = fdatVar3;
            z3 = true;
            i11 |= true != hmlVarC.F(fdatVar6) ? 128 : 256;
        } else {
            fdatVar6 = fdatVar3;
            z3 = true;
        }
        if ((i4 & 3072) == 0) {
            i11 |= z3 == hmlVarC.E(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i11 |= z3 == hmlVarC.D(kfpVar) ? 16384 : 8192;
        }
        if ((i4 & i7) == 0) {
            i11 |= z3 != hmlVarC.D(faeVar) ? 65536 : 131072;
        }
        if ((i4 & 1572864) == 0) {
            i11 |= z3 != hmlVarC.D(fadVar) ? 524288 : 1048576;
        }
        if ((i4 & i8) == 0) {
            i11 |= z3 != hmlVarC.E(z3) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((i4 & 100663296) == 0) {
            i11 |= true != hmlVarC.B(i) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((i4 & 805306368) == 0) {
            i11 |= true != hmlVarC.B(i2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        }
        if ((i5 & 6) == 0) {
            z4 = true;
            i9 = i5 | (true != hmlVarC.D(null) ? 2 : 4);
        } else {
            z4 = true;
            i9 = i5;
        }
        int i12 = i9;
        if ((i5 & 48) == 0) {
            i10 = i12 | (z4 != hmlVarC.D(ikpVar) ? 16 : 32);
        } else {
            i10 = i12;
        }
        if ((i5 & 384) == 0) {
            i10 |= true == hmlVarC.D(gxiVar) ? 256 : 128;
        }
        if (hmlVarC.J(((306783379 & i6) == 306783378 && (306783379 & i11) == 306783378 && (i10 & 147) == 146) ? false : true, i6 & 1)) {
            hmlVarC.t();
            if ((i3 & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            hmlVarC.v(-391702586);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = new ebk();
                hmwVar.af(objS);
            }
            ebk ebkVar = (ebk) objS;
            hmwVar.ab();
            hmlVarC.v(-705366769);
            long jF = jyqVar.f();
            if (jF == 16) {
                jF = gxiVar.d(z, z2, ((Boolean) ebg.a(ebkVar, hmlVarC, 0).a()).booleanValue());
            }
            hmwVar.ab();
            hmlVar2 = hmlVarC;
            hnj.a(fnr.a.c(gxiVar.a), hxe.d(-306109195, new gxt(icsVar2, z2, gxiVar, kewVar, fdapVar2, z, jyqVar.m(new jyq(jF, 0L, null, null, 0L, 0, 0L, 16777214)), faeVar, fadVar, i, i2, kfpVar, ebkVar, fdatVar4, fdatVar5, fdatVar6, ikpVar), hmlVar2), hmlVar2, 56);
        } else {
            hmlVar2 = hmlVarC;
            hmlVar2.s();
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: gxp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    kew kewVar2 = kewVar;
                    fdap fdapVar3 = fdapVar;
                    ics icsVar3 = icsVar;
                    boolean z5 = z;
                    jyq jyqVar2 = jyqVar;
                    fdat fdatVar7 = fdatVar;
                    fdat fdatVar8 = fdatVar2;
                    fdat fdatVar9 = fdatVar3;
                    boolean z6 = z2;
                    kfp kfpVar2 = kfpVar;
                    fae faeVar2 = faeVar;
                    fad fadVar2 = fadVar;
                    int i13 = i;
                    int i14 = i2;
                    int i15 = i3;
                    ikp ikpVar2 = ikpVar;
                    int i16 = i4;
                    int iA = hpy.a(i15 | 1);
                    int iA2 = hpy.a(i16);
                    gxu.a(kewVar2, fdapVar3, icsVar3, z5, jyqVar2, fdatVar7, fdatVar8, fdatVar9, z6, kfpVar2, faeVar2, fadVar2, i13, i14, ikpVar2, gxiVar, (hml) obj, iA, iA2, hpy.a(i5));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final ics icsVar, fdat fdatVar, final fdat fdatVar2, fdau fdauVar, final fdat fdatVar3, final boolean z, final gxw gxwVar, final hil hilVar, final fdat fdatVar4, fdat fdatVar5, final egc egcVar, hml hmlVar, final int i, final int i2) {
        int i3;
        gxw gxwVar2;
        boolean z2;
        int i4;
        int i5;
        fdat fdatVar6;
        fdau fdauVar2;
        fdat fdatVar7;
        hmw hmwVar;
        hmw hmwVar2;
        int iA;
        fdat fdatVar8;
        int iA2;
        final hil hilVar2 = hilVar;
        int i6 = i & 6;
        hml hmlVarC = hmlVar.c(-1086465551);
        if (i6 == 0) {
            i3 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != hmlVarC.F(fdatVar2) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.F(fdauVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.F(null) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i3 |= true != hmlVarC.F(fdatVar3) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i3 |= true != hmlVarC.F(null) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i3 |= true != hmlVarC.F(null) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i) == 0) {
            i3 |= true != hmlVarC.E(z) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i) == 0) {
            gxwVar2 = gxwVar;
            i3 |= true != hmlVarC.D(gxwVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        } else {
            gxwVar2 = gxwVar;
        }
        int i7 = i3;
        if ((i2 & 6) == 0) {
            z2 = true;
            i4 = (true != ((i2 & 8) == 0 ? hmlVarC.D(hilVar2) : hmlVarC.F(hilVar2)) ? 2 : 4) | i2;
        } else {
            z2 = true;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= z2 == hmlVarC.F(fdatVar4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 = i4 | (true == hmlVarC.F(fdatVar5) ? 256 : 128);
        } else {
            i5 = i4;
        }
        if ((i2 & 3072) == 0) {
            i5 |= true == hmlVarC.D(egcVar) ? 2048 : 1024;
        }
        int i8 = i5;
        if (hmlVarC.J(((i7 & 306783379) == 306783378 && (i8 & 1171) == 1170) ? false : true, i7 & 1)) {
            float f = hlb.f(hmlVarC);
            boolean z3 = (i7 & 234881024) == 67108864;
            int i9 = i8 & 14;
            boolean z4 = (i7 & 1879048192) == 536870912;
            boolean zA = z3 | z4 | (i9 == 4 || ((i8 & 8) != 0 && hmlVarC.D(hilVar2))) | ((i8 & 7168) == 2048) | hmlVarC.A(f);
            hmw hmwVar3 = (hmw) hmlVarC;
            Object objS = hmwVar3.S();
            if (zA) {
                hmwVar = hmwVar3;
            } else {
                hmwVar = hmwVar3;
                if (objS != hmk.a) {
                    hmwVar2 = hmwVar;
                }
                gyc gycVar = (gyc) objS;
                kji kjiVar = (kji) hmlVarC.e(jmh.j);
                iA = hmg.a(hmlVarC);
                hxi hxiVarAk = hmwVar2.ak();
                ics icsVarB = icj.b(hmlVarC, icsVar);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar2.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                fdat fdatVar9 = jbb.e;
                hsk.b(hmlVarC, gycVar, fdatVar9);
                fdat fdatVar10 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk, fdatVar10);
                fdatVar8 = jbb.f;
                if (!hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar2.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar8);
                }
                fdat fdatVar11 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar11);
                fdatVar4.a(hmlVarC, Integer.valueOf((i8 >> 3) & 14));
                hmlVarC.v(-1444936070);
                hmwVar2.ab();
                if (fdatVar3 == null) {
                    hmlVarC.v(-1444893383);
                    ics icsVarA = gks.a(iwa.a(ics.e, "Trailing"));
                    ixm ixmVarA = ecz.a(ibw.e, false);
                    int iA3 = hmg.a(hmlVarC);
                    hxi hxiVarAk2 = hmwVar2.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarA);
                    hmlVarC.x();
                    if (hmwVar2.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    hsk.b(hmlVarC, ixmVarA, fdatVar9);
                    hsk.b(hmlVarC, hxiVarAk2, fdatVar10);
                    if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA3))) {
                        Integer numValueOf2 = Integer.valueOf(iA3);
                        hmwVar2.af(numValueOf2);
                        hmlVarC.h(numValueOf2, fdatVar8);
                    }
                    hsk.b(hmlVarC, icsVarB2, fdatVar11);
                    fdatVar3.a(hmlVarC, Integer.valueOf((i7 >> 15) & 14));
                    hmlVarC.n();
                    hmwVar2.ab();
                } else {
                    hmlVarC.v(-1444646406);
                    hmwVar2.ab();
                }
                float fB = efy.b(egcVar, kjiVar);
                float fA = efy.a(egcVar, kjiVar);
                float fG = hlb.g(hmlVarC);
                if (fdatVar3 != null) {
                    fA = fddu.c(fA - fG, 0.0f);
                }
                float f2 = fA;
                hmlVarC.v(-1443542310);
                hmwVar2.ab();
                hmlVarC.v(-1443173286);
                hmwVar2.ab();
                ico icoVar = ics.e;
                ics icsVarJ = efy.j(icoVar, fB, 0.0f, f2, 0.0f, 10);
                if (fdatVar2 == null) {
                    int i10 = i7 >> 6;
                    hmlVarC.v(-1442673473);
                    ics icsVarA2 = iwa.a(icoVar, "Label");
                    boolean z5 = i9 == 4 || ((i8 & 8) != 0 && hmlVarC.F(hilVar2));
                    Object objS2 = hmwVar2.S();
                    if (z5 || objS2 == hmk.a) {
                        objS2 = new fdae() { // from class: gxq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return new kir(kjx.b(24.0f, 16.0f, hilVar2.a()));
                            }
                        };
                        hmwVar2.af(objS2);
                    }
                    ics icsVarA3 = egq.y(hlb.c(icsVarA2, (fdae) objS2)).a(icsVarJ);
                    ixm ixmVarA2 = ecz.a(ibw.a, false);
                    int iA4 = hmg.a(hmlVarC);
                    hxi hxiVarAk3 = hmwVar2.ak();
                    ics icsVarB3 = icj.b(hmlVarC, icsVarA3);
                    hmlVarC.x();
                    if (hmwVar2.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    hsk.b(hmlVarC, ixmVarA2, fdatVar9);
                    hsk.b(hmlVarC, hxiVarAk3, fdatVar10);
                    if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA4))) {
                        Integer numValueOf3 = Integer.valueOf(iA4);
                        hmwVar2.af(numValueOf3);
                        hmlVarC.h(numValueOf3, fdatVar8);
                    }
                    hsk.b(hmlVarC, icsVarB3, fdatVar11);
                    fdatVar2.a(hmlVarC, Integer.valueOf(i10 & 14));
                    hmlVarC.n();
                    hmwVar2.ab();
                } else {
                    hmlVarC.v(-1442278502);
                    hmwVar2.ab();
                }
                ics icsVarJ2 = efy.j(egq.y(egq.u(icoVar, 24.0f, 0.0f, 2)), fB, 0.0f, f2, 0.0f, 10);
                if (fdauVar == null) {
                    hmlVarC.v(-1441908517);
                    fdauVar2 = fdauVar;
                    fdauVar2.a(iwa.a(icoVar, "Hint").a(icsVarJ2), hmlVarC, Integer.valueOf((i7 >> 6) & 112));
                    hmwVar2.ab();
                } else {
                    fdauVar2 = fdauVar;
                    hmlVarC.v(-1441817222);
                    hmwVar2.ab();
                }
                ics icsVarA4 = iwa.a(icoVar, "TextField").a(icsVarJ2);
                iby ibyVar = ibw.a;
                ixm ixmVarA3 = ecz.a(ibyVar, true);
                iA2 = hmg.a(hmlVarC);
                hxi hxiVarAk4 = hmwVar2.ak();
                ics icsVarB4 = icj.b(hmlVarC, icsVarA4);
                hmlVarC.x();
                if (hmwVar2.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                hsk.b(hmlVarC, ixmVarA3, fdatVar9);
                hsk.b(hmlVarC, hxiVarAk4, fdatVar10);
                if (!hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA2))) {
                    Integer numValueOf4 = Integer.valueOf(iA2);
                    hmwVar2.af(numValueOf4);
                    hmlVarC.h(numValueOf4, fdatVar8);
                }
                hsk.b(hmlVarC, icsVarB4, fdatVar11);
                fdatVar7 = fdatVar;
                fdatVar7.a(hmlVarC, Integer.valueOf((i7 >> 3) & 14));
                hmlVarC.n();
                if (fdatVar5 == null) {
                    hmlVarC.v(-1441568571);
                    ics icsVarC = efy.c(egq.y(egq.u(iwa.a(icoVar, "Supporting"), 16.0f, 0.0f, 2)), new egd(16.0f, 4.0f, 16.0f, 0.0f));
                    ixm ixmVarA4 = ecz.a(ibyVar, false);
                    int iA5 = hmg.a(hmlVarC);
                    hxi hxiVarAk5 = hmwVar2.ak();
                    ics icsVarB5 = icj.b(hmlVarC, icsVarC);
                    hmlVarC.x();
                    if (hmwVar2.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    hsk.b(hmlVarC, ixmVarA4, fdatVar9);
                    hsk.b(hmlVarC, hxiVarAk5, fdatVar10);
                    if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA5))) {
                        Integer numValueOf5 = Integer.valueOf(iA5);
                        hmwVar2.af(numValueOf5);
                        hmlVarC.h(numValueOf5, fdatVar8);
                    }
                    hsk.b(hmlVarC, icsVarB5, fdatVar11);
                    fdatVar6 = fdatVar5;
                    fdatVar6.a(hmlVarC, Integer.valueOf((i8 >> 6) & 14));
                    hmlVarC.n();
                    hmwVar2.ab();
                } else {
                    fdatVar6 = fdatVar5;
                    hmlVarC.v(-1441179366);
                    hmwVar2.ab();
                }
                hmlVarC.n();
            }
            hmwVar2 = hmwVar;
            objS = new gyc(z, gxwVar2, hilVar2, egcVar, f);
            hilVar2 = hilVar2;
            hmwVar2.af(objS);
            gyc gycVar2 = (gyc) objS;
            kji kjiVar2 = (kji) hmlVarC.e(jmh.j);
            iA = hmg.a(hmlVarC);
            hxi hxiVarAk6 = hmwVar2.ak();
            ics icsVarB6 = icj.b(hmlVarC, icsVar);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar2.z) {
            }
            fdat fdatVar92 = jbb.e;
            hsk.b(hmlVarC, gycVar2, fdatVar92);
            fdat fdatVar102 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk6, fdatVar102);
            fdatVar8 = jbb.f;
            if (!hmwVar2.z) {
                Integer numValueOf6 = Integer.valueOf(iA);
                hmwVar2.af(numValueOf6);
                hmlVarC.h(numValueOf6, fdatVar8);
                fdat fdatVar112 = jbb.c;
                hsk.b(hmlVarC, icsVarB6, fdatVar112);
                fdatVar4.a(hmlVarC, Integer.valueOf((i8 >> 3) & 14));
                hmlVarC.v(-1444936070);
                hmwVar2.ab();
                if (fdatVar3 == null) {
                }
                float fB2 = efy.b(egcVar, kjiVar2);
                float fA2 = efy.a(egcVar, kjiVar2);
                float fG2 = hlb.g(hmlVarC);
                if (fdatVar3 != null) {
                }
                float f22 = fA2;
                hmlVarC.v(-1443542310);
                hmwVar2.ab();
                hmlVarC.v(-1443173286);
                hmwVar2.ab();
                ico icoVar2 = ics.e;
                ics icsVarJ3 = efy.j(icoVar2, fB2, 0.0f, f22, 0.0f, 10);
                if (fdatVar2 == null) {
                }
                ics icsVarJ22 = efy.j(egq.y(egq.u(icoVar2, 24.0f, 0.0f, 2)), fB2, 0.0f, f22, 0.0f, 10);
                if (fdauVar == null) {
                }
                ics icsVarA42 = iwa.a(icoVar2, "TextField").a(icsVarJ22);
                iby ibyVar2 = ibw.a;
                ixm ixmVarA32 = ecz.a(ibyVar2, true);
                iA2 = hmg.a(hmlVarC);
                hxi hxiVarAk42 = hmwVar2.ak();
                ics icsVarB42 = icj.b(hmlVarC, icsVarA42);
                hmlVarC.x();
                if (hmwVar2.z) {
                }
                hsk.b(hmlVarC, ixmVarA32, fdatVar92);
                hsk.b(hmlVarC, hxiVarAk42, fdatVar102);
                if (!hmwVar2.z) {
                    Integer numValueOf42 = Integer.valueOf(iA2);
                    hmwVar2.af(numValueOf42);
                    hmlVarC.h(numValueOf42, fdatVar8);
                    hsk.b(hmlVarC, icsVarB42, fdatVar112);
                    fdatVar7 = fdatVar;
                    fdatVar7.a(hmlVarC, Integer.valueOf((i7 >> 3) & 14));
                    hmlVarC.n();
                    if (fdatVar5 == null) {
                    }
                    hmlVarC.n();
                }
            }
        } else {
            fdatVar6 = fdatVar5;
            fdauVar2 = fdauVar;
            fdatVar7 = fdatVar;
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final fdat fdatVar12 = fdatVar7;
            final fdau fdauVar3 = fdauVar2;
            final fdat fdatVar13 = fdatVar6;
            hpxVarL.d = new fdat() { // from class: gxr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar2 = (hml) obj;
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    fdat fdatVar14 = fdatVar12;
                    fdat fdatVar15 = fdatVar2;
                    fdau fdauVar4 = fdauVar3;
                    fdat fdatVar16 = fdatVar3;
                    boolean z6 = z;
                    gxw gxwVar3 = gxwVar;
                    hil hilVar3 = hilVar;
                    fdat fdatVar17 = fdatVar4;
                    fdat fdatVar18 = fdatVar13;
                    int i11 = i;
                    gxu.b(icsVar2, fdatVar14, fdatVar15, fdauVar4, fdatVar16, z6, gxwVar3, hilVar3, fdatVar17, fdatVar18, egcVar, hmlVar2, hpy.a(i11 | 1), hpy.a(i2));
                    return fctx.a;
                }
            };
        }
    }
}
