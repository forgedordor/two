package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qrj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final qsa a(hox hoxVar) {
        return (qsa) hoxVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final qnm qnmVar, final fdae fdaeVar, ics icsVar, int i, qsa qsaVar, iby ibyVar, iva ivaVar, boolean z, hml hmlVar, final int i2, final int i3, final int i4) {
        int i5;
        final fdae fdaeVar2;
        int i6;
        int i7;
        int i8;
        int i9;
        qsa qsaVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        ics icsVar2;
        final qsa qsaVar3;
        iby ibyVar2;
        boolean z3;
        hmw hmwVar;
        Object objS;
        Object obj;
        Object objS2;
        boolean zD;
        Object objS3;
        iby ibyVar3;
        boolean z4;
        hpx hpxVarL;
        final boolean z5;
        ics icsVar3;
        ics icsVar4;
        final int i15;
        final qsa qsaVar4;
        final iva ivaVar2;
        final iby ibyVar4;
        final ics icsVar5;
        hpx hpxVarL2;
        fdaeVar.getClass();
        int i16 = i4 & 1;
        hml hmlVarC = hmlVar.c(1413992462);
        if (i16 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = (true != hmlVarC.F(qnmVar) ? 2 : 4) | i2;
        } else {
            i5 = i2;
        }
        if ((i4 & 2) != 0) {
            i5 |= 48;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i2 & 48) == 0) {
                i5 |= true != hmlVarC.F(fdaeVar2) ? 16 : 32;
            }
        }
        int i17 = i4 & 4;
        if (i17 != 0) {
            i5 |= 384;
        } else {
            if ((i2 & 384) == 0) {
                i5 |= true != hmlVarC.D(icsVar) ? 128 : 256;
            }
            if ((i4 & 8) == 0) {
                i5 |= 3072;
            } else if ((i2 & 3072) == 0) {
                i5 |= true != hmlVarC.E(false) ? 1024 : 2048;
            }
            if ((i4 & 16) == 0) {
                i5 |= 24576;
            } else if ((i2 & 24576) == 0) {
                i5 |= true != hmlVarC.E(false) ? 8192 : 16384;
            }
            if ((i4 & 32) == 0) {
                i5 |= 196608;
            } else if ((i2 & 196608) == 0) {
                i5 |= true != hmlVarC.E(false) ? 65536 : 131072;
            }
            i6 = i4 & 64;
            if (i6 != 0) {
                if ((i2 & 1572864) == 0) {
                    if (i == 0) {
                        i7 = -1;
                        i8 = 0;
                    } else {
                        i7 = i - 1;
                        i8 = i;
                    }
                    i5 |= true != hmlVarC.B(i7) ? 524288 : 1048576;
                }
                if ((i4 & 128) != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    i5 |= true != hmlVarC.E(false) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                }
                i9 = i4 & 256;
                if (i9 != 0) {
                    i5 |= 100663296;
                    qsaVar2 = qsaVar;
                } else {
                    qsaVar2 = qsaVar;
                    if ((i2 & 100663296) == 0) {
                        i5 |= true != hmlVarC.F(qsaVar2) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                    }
                }
                i10 = i4 & 512;
                if (i10 != 0) {
                    i5 |= 805306368;
                } else {
                    int i18 = i5;
                    if ((i2 & 805306368) == 0) {
                        i5 = i18 | (true != hmlVarC.D(ibyVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912);
                    }
                }
                i11 = i4 & 1024;
                if (i11 != 0) {
                    i12 = i3 | 6;
                } else if ((i3 & 6) == 0) {
                    i12 = i3 | (true != hmlVarC.D(ivaVar) ? 2 : 4);
                } else {
                    i12 = i3;
                }
                i13 = i4 & 2048;
                boolean z6 = i13 == 0;
                if (i13 != 0) {
                    i12 |= 48;
                } else if ((i3 & 48) == 0) {
                    i12 |= true != hmlVarC.E(z) ? 16 : 32;
                }
                int i19 = i12;
                if ((i4 & 4096) != 0) {
                    i14 = i19 | 384;
                } else if ((i3 & 384) == 0) {
                    i14 = i19 | (true != hmlVarC.F(null) ? 128 : 256);
                } else {
                    i14 = i19;
                }
                z2 = z6;
                if ((306783379 & i5) == 306783378 && (i14 & 147) == 146 && hmlVarC.I()) {
                    hmlVarC.s();
                    icsVar5 = icsVar;
                    ibyVar4 = ibyVar;
                    ivaVar2 = ivaVar;
                    z5 = z;
                    qsaVar4 = qsaVar2;
                    i15 = i8;
                } else {
                    icsVar2 = i17 == 0 ? ics.e : icsVar;
                    int i20 = i6 == 0 ? 1 : i8;
                    qsaVar3 = i9 == 0 ? null : qsaVar2;
                    ibyVar2 = i10 == 0 ? ibw.e : ibyVar;
                    iva ivaVar3 = i11 == 0 ? iuz.b : ivaVar;
                    z3 = (!z2) | z;
                    hmlVarC.v(1849434622);
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    int i21 = i14;
                    obj = hmk.a;
                    if (objS == obj) {
                        objS = new qof();
                        hmwVar.af(objS);
                    }
                    final qof qofVar = (qof) objS;
                    hmwVar.ab();
                    final int i22 = i20;
                    hmlVarC.v(1849434622);
                    objS2 = hmwVar.S();
                    if (objS2 == obj) {
                        objS2 = new Matrix();
                        hmwVar.af(objS2);
                    }
                    final Matrix matrix = (Matrix) objS2;
                    hmwVar.ab();
                    final iva ivaVar4 = ivaVar3;
                    hmlVarC.v(5004770);
                    zD = hmlVarC.D(qnmVar);
                    objS3 = hmwVar.S();
                    if (!zD || objS3 == obj) {
                        ibyVar3 = ibyVar2;
                        z4 = z3;
                        hpl hplVar = new hpl(null, hsi.a);
                        hmwVar.af(hplVar);
                        objS3 = hplVar;
                    } else {
                        ibyVar3 = ibyVar2;
                        z4 = z3;
                    }
                    final hox hoxVar = (hox) objS3;
                    hmwVar.ab();
                    hmlVarC.v(1637116185);
                    if (qnmVar != null || qnmVar.a() == 0.0f) {
                        final iby ibyVar5 = ibyVar3;
                        final boolean z7 = z4;
                        final ics icsVar6 = icsVar2;
                        final qsa qsaVar5 = qsaVar3;
                        ecz.b(icsVar6, hmlVarC, (i5 >> 6) & 14);
                        hmwVar.ab();
                        hpxVarL = hmlVarC.L();
                        if (hpxVarL == null) {
                            hpxVarL.d = new fdat() { // from class: qrg
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdat
                                public final Object a(Object obj2, Object obj3) {
                                    hml hmlVar2 = (hml) obj2;
                                    ((Integer) obj3).intValue();
                                    qnm qnmVar2 = qnmVar;
                                    fdae fdaeVar3 = fdaeVar;
                                    ics icsVar7 = icsVar6;
                                    int i23 = i22;
                                    qsa qsaVar6 = qsaVar5;
                                    iby ibyVar6 = ibyVar5;
                                    iva ivaVar5 = ivaVar4;
                                    int i24 = i2;
                                    qrj.b(qnmVar2, fdaeVar3, icsVar7, i23, qsaVar6, ibyVar6, ivaVar5, z7, hmlVar2, hpy.a(i24 | 1), hpy.a(i3), i4);
                                    return fctx.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    hmwVar.ab();
                    float fA = qwz.a();
                    ics icsVarM = egq.m(icsVar2, qnmVar.i.width() / fA, qnmVar.i.height() / fA);
                    hmlVarC.v(-1224400529);
                    ics icsVar7 = icsVar2;
                    boolean zF = ((3670016 & i5) == 1048576) | hmlVarC.F(qnmVar) | ((i21 & 14) == 4) | ((1879048192 & i5) == 536870912) | hmlVarC.F(matrix) | hmlVarC.F(qofVar) | ((458752 & i5) == 131072) | hmlVarC.F(null) | hmlVarC.F(qsaVar3) | hmlVarC.D(hoxVar);
                    boolean z8 = (i5 & 7168) == 2048;
                    boolean z9 = (57344 & i5) == 16384;
                    boolean z10 = (29360128 & i5) == 8388608;
                    boolean z11 = (i21 & 112) == 32;
                    boolean z12 = (i5 & 112) == 32;
                    Object objS4 = hmwVar.S();
                    if (((zF | z8 | z9 | z10 | z11) || z12) || objS4 == obj) {
                        final iby ibyVar6 = ibyVar3;
                        z5 = z4;
                        icsVar3 = icsVarM;
                        icsVar4 = icsVar7;
                        fdap fdapVar = new fdap() { // from class: qrh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) throws Throwable {
                                imz imzVar = (imz) obj2;
                                imzVar.getClass();
                                ijb ijbVarB = imzVar.t().b();
                                qnm qnmVar2 = qnmVar;
                                float fWidth = qnmVar2.i.width();
                                float fHeight = qnmVar2.i.height();
                                long jFloatToRawIntBits = Float.floatToRawIntBits(fWidth);
                                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fHeight);
                                int iB = fdcu.b(Float.intBitsToFloat((int) (imzVar.b() >> 32)));
                                int iB2 = fdcu.b(Float.intBitsToFloat((int) (imzVar.b() & 4294967295L)));
                                long j = (jFloatToRawIntBits2 & 4294967295L) | (jFloatToRawIntBits << 32);
                                long jA = ivaVar4.a(j, imzVar.b());
                                int i23 = (int) (jA >> 32);
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) * Float.intBitsToFloat(i23);
                                int i24 = (int) (jA & 4294967295L);
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) * Float.intBitsToFloat(i24);
                                kji kjiVarQ = imzVar.q();
                                long jA2 = ibyVar6.a((((int) fIntBitsToFloat) << 32) | (((int) fIntBitsToFloat2) & 4294967295L), (iB << 32) | (iB2 & 4294967295L), kjiVarQ);
                                Matrix matrix2 = matrix;
                                matrix2.reset();
                                matrix2.preTranslate(kjb.a(jA2), kjb.b(jA2));
                                matrix2.preScale(Float.intBitsToFloat(i23), Float.intBitsToFloat(i24));
                                qof qofVar2 = qofVar;
                                qofVar2.i(false);
                                qofVar2.w(i22);
                                qofVar2.v(qnmVar2);
                                hox hoxVar2 = hoxVar;
                                qsa qsaVar6 = qsaVar3;
                                if (qsaVar6 != qrj.a(hoxVar2)) {
                                    qsa qsaVarA = qrj.a(hoxVar2);
                                    if (qsaVarA != null) {
                                        qofVar2.getClass();
                                        for (qse qseVar : qsaVarA.a) {
                                            qofVar2.g(qseVar.b, qseVar.a, null);
                                        }
                                        for (qse qseVar2 : qsaVarA.b) {
                                            qofVar2.g(qseVar2.b, qseVar2.a, null);
                                        }
                                        for (qse qseVar3 : qsaVarA.c) {
                                            qofVar2.g(qseVar3.b, qseVar3.a, null);
                                        }
                                        for (qse qseVar4 : qsaVarA.d) {
                                            qofVar2.g(qseVar4.b, qseVar4.a, null);
                                        }
                                        for (qse qseVar5 : qsaVarA.e) {
                                            qofVar2.g(qseVar5.b, qseVar5.a, null);
                                        }
                                        for (qse qseVar6 : qsaVarA.f) {
                                            qofVar2.g(qseVar6.b, qseVar6.a, null);
                                        }
                                        for (qse qseVar7 : qsaVarA.g) {
                                            qofVar2.g(qseVar7.b, qseVar7.a, null);
                                        }
                                        for (qse qseVar8 : qsaVarA.h) {
                                            qofVar2.g(qseVar8.b, qseVar8.a, null);
                                        }
                                        for (qse qseVar9 : qsaVarA.i) {
                                            qofVar2.g(qseVar9.b, qseVar9.a, null);
                                        }
                                    }
                                    if (qsaVar6 != null) {
                                        qofVar2.getClass();
                                        for (qse qseVar10 : qsaVar6.a) {
                                            qofVar2.g(qseVar10.b, qseVar10.a, new qsb(qseVar10.c));
                                        }
                                        for (qse qseVar11 : qsaVar6.b) {
                                            qofVar2.g(qseVar11.b, qseVar11.a, new qsb(qseVar11.c));
                                        }
                                        for (qse qseVar12 : qsaVar6.c) {
                                            qofVar2.g(qseVar12.b, qseVar12.a, new qsb(qseVar12.c));
                                        }
                                        for (qse qseVar13 : qsaVar6.d) {
                                            qofVar2.g(qseVar13.b, qseVar13.a, new qsb(qseVar13.c));
                                        }
                                        for (qse qseVar14 : qsaVar6.e) {
                                            qofVar2.g(qseVar14.b, qseVar14.a, new qsb(qseVar14.c));
                                        }
                                        for (qse qseVar15 : qsaVar6.f) {
                                            qofVar2.g(qseVar15.b, qseVar15.a, new qsb(qseVar15.c));
                                        }
                                        for (qse qseVar16 : qsaVar6.g) {
                                            qofVar2.g(qseVar16.b, qseVar16.a, new qsb(qseVar16.c));
                                        }
                                        for (qse qseVar17 : qsaVar6.h) {
                                            qofVar2.g(qseVar17.b, qseVar17.a, new qsb(qseVar17.c));
                                        }
                                        for (qse qseVar18 : qsaVar6.i) {
                                            qofVar2.g(qseVar18.b, qseVar18.a, new qsb(qseVar18.c));
                                        }
                                    }
                                    hoxVar2.b(qsaVar6);
                                }
                                fdae fdaeVar3 = fdaeVar2;
                                qofVar2.n(z5);
                                qofVar2.s(((Number) fdaeVar3.invoke()).floatValue());
                                qofVar2.setBounds(0, 0, qnmVar2.i.width(), qnmVar2.i.height());
                                Canvas canvasA = iid.a(ijbVarB);
                                qui quiVar = qofVar2.j;
                                qnm qnmVar3 = qofVar2.a;
                                if (quiVar != null && qnmVar3 != null) {
                                    if (qofVar2.l) {
                                        canvasA.save();
                                        canvasA.concat(matrix2);
                                        qofVar2.l(canvasA, quiVar);
                                        canvasA.restore();
                                    } else {
                                        quiVar.b(canvasA, matrix2, qofVar2.k);
                                    }
                                    qofVar2.m = false;
                                }
                                return fctx.a;
                            }
                        };
                        i15 = i22;
                        qsaVar4 = qsaVar3;
                        ivaVar2 = ivaVar4;
                        ibyVar4 = ibyVar6;
                        hmwVar.af(fdapVar);
                        objS4 = fdapVar;
                    } else {
                        i15 = i22;
                        z5 = z4;
                        icsVar3 = icsVarM;
                        qsaVar4 = qsaVar3;
                        icsVar4 = icsVar7;
                        ivaVar2 = ivaVar4;
                        ibyVar4 = ibyVar3;
                    }
                    hmwVar.ab();
                    dlb.a(icsVar3, (fdap) objS4, hmlVarC, 0);
                    icsVar5 = icsVar4;
                }
                hpxVarL2 = hmlVarC.L();
                if (hpxVarL2 != null) {
                    hpxVarL2.d = new fdat() { // from class: qri
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj2, Object obj3) {
                            hml hmlVar2 = (hml) obj2;
                            ((Integer) obj3).intValue();
                            qnm qnmVar2 = qnmVar;
                            fdae fdaeVar3 = fdaeVar;
                            ics icsVar8 = icsVar5;
                            int i23 = i15;
                            qsa qsaVar6 = qsaVar4;
                            iby ibyVar7 = ibyVar4;
                            iva ivaVar5 = ivaVar2;
                            int i24 = i2;
                            qrj.b(qnmVar2, fdaeVar3, icsVar8, i23, qsaVar6, ibyVar7, ivaVar5, z5, hmlVar2, hpy.a(i24 | 1), hpy.a(i3), i4);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i5 |= 1572864;
            i8 = i;
            if ((i4 & 128) != 0) {
            }
            i9 = i4 & 256;
            if (i9 != 0) {
            }
            i10 = i4 & 512;
            if (i10 != 0) {
            }
            i11 = i4 & 1024;
            if (i11 != 0) {
            }
            i13 = i4 & 2048;
            if (i13 == 0) {
            }
            if (i13 != 0) {
            }
            int i192 = i12;
            if ((i4 & 4096) != 0) {
            }
            z2 = z6;
            if ((306783379 & i5) == 306783378) {
                if (i17 == 0) {
                }
                if (i6 == 0) {
                }
                if (i9 == 0) {
                }
                if (i10 == 0) {
                }
                if (i11 == 0) {
                }
                z3 = (!z2) | z;
                hmlVarC.v(1849434622);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                int i212 = i14;
                obj = hmk.a;
                if (objS == obj) {
                }
                final qof qofVar2 = (qof) objS;
                hmwVar.ab();
                final int i222 = i20;
                hmlVarC.v(1849434622);
                objS2 = hmwVar.S();
                if (objS2 == obj) {
                }
                final Matrix matrix2 = (Matrix) objS2;
                hmwVar.ab();
                final iva ivaVar42 = ivaVar3;
                hmlVarC.v(5004770);
                zD = hmlVarC.D(qnmVar);
                objS3 = hmwVar.S();
                if (zD) {
                    ibyVar3 = ibyVar2;
                    z4 = z3;
                    hpl hplVar2 = new hpl(null, hsi.a);
                    hmwVar.af(hplVar2);
                    objS3 = hplVar2;
                    final hox hoxVar2 = (hox) objS3;
                    hmwVar.ab();
                    hmlVarC.v(1637116185);
                    if (qnmVar != null) {
                    }
                    final iby ibyVar52 = ibyVar3;
                    final boolean z72 = z4;
                    final ics icsVar62 = icsVar2;
                    final qsa qsaVar52 = qsaVar3;
                    ecz.b(icsVar62, hmlVarC, (i5 >> 6) & 14);
                    hmwVar.ab();
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                    }
                }
            }
            hpxVarL2 = hmlVarC.L();
            if (hpxVarL2 != null) {
            }
        }
        if ((i4 & 8) == 0) {
        }
        if ((i4 & 16) == 0) {
        }
        if ((i4 & 32) == 0) {
        }
        i6 = i4 & 64;
        if (i6 != 0) {
        }
        i8 = i;
        if ((i4 & 128) != 0) {
        }
        i9 = i4 & 256;
        if (i9 != 0) {
        }
        i10 = i4 & 512;
        if (i10 != 0) {
        }
        i11 = i4 & 1024;
        if (i11 != 0) {
        }
        i13 = i4 & 2048;
        if (i13 == 0) {
        }
        if (i13 != 0) {
        }
        int i1922 = i12;
        if ((i4 & 4096) != 0) {
        }
        z2 = z6;
        if ((306783379 & i5) == 306783378) {
        }
        hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final qnm qnmVar, ics icsVar, boolean z, boolean z2, qrn qrnVar, float f, int i, int i2, qsa qsaVar, iby ibyVar, iva ivaVar, boolean z3, hml hmlVar, final int i3, final int i4, final int i5) {
        qnm qnmVar2;
        int i6;
        ics icsVar2;
        int i7;
        int i8;
        int i9;
        final qrn qrnVar2;
        int i10;
        float f2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        final qrk qrkVarA;
        boolean zD;
        hmw hmwVar;
        Object objS;
        hml hmlVar2;
        final boolean z4;
        final ics icsVar3;
        final iva ivaVar2;
        final int i21;
        final boolean z5;
        final iby ibyVar2;
        final float f3;
        final boolean z6;
        final qsa qsaVar2;
        final int i22;
        hpx hpxVarL;
        int i23 = i5 & 1;
        hml hmlVarC = hmlVar.c(626429631);
        if (i23 != 0) {
            i6 = i3 | 6;
            qnmVar2 = qnmVar;
        } else if ((i3 & 6) == 0) {
            qnmVar2 = qnmVar;
            i6 = (true != hmlVarC.F(qnmVar2) ? 2 : 4) | i3;
        } else {
            qnmVar2 = qnmVar;
            i6 = i3;
        }
        int i24 = i5 & 2;
        if (i24 != 0) {
            i6 |= 48;
        } else {
            if ((i3 & 48) == 0) {
                icsVar2 = icsVar;
                i6 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i7 = i5 & 4;
            boolean z7 = i7 != 0;
            if (i7 == 0) {
                i6 |= 384;
            } else if ((i3 & 384) == 0) {
                i6 |= true != hmlVarC.E(z) ? 128 : 256;
            }
            i8 = i5 & 8;
            boolean z8 = i8 != 0;
            if (i8 == 0) {
                i6 |= 3072;
            } else if ((i3 & 3072) == 0) {
                i6 |= true != hmlVarC.E(z2) ? 1024 : 2048;
            }
            i9 = i5 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    qrnVar2 = qrnVar;
                    i6 |= true != hmlVarC.D(qrnVar2) ? 8192 : 16384;
                }
                i10 = i5 & 32;
                if (i10 != 0) {
                    i6 |= 196608;
                    f2 = f;
                } else {
                    f2 = f;
                    if ((i3 & 196608) == 0) {
                        i6 |= true != hmlVarC.A(f2) ? 65536 : 131072;
                    }
                }
                i11 = i5 & 64;
                if (i11 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    i6 |= true != hmlVarC.B(i) ? 524288 : 1048576;
                }
                if ((i5 & 128) != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    i6 |= true != hmlVarC.E(false) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                }
                if ((i5 & 256) != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    i6 |= true != hmlVarC.E(false) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                }
                if ((i5 & 512) != 0) {
                    i6 |= 805306368;
                } else if ((i3 & 805306368) == 0) {
                    i6 |= true != hmlVarC.E(false) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                }
                i12 = i5 & 1024;
                if (i12 != 0) {
                    i13 = i12;
                    i15 = i4 | 6;
                    i14 = i2;
                } else if ((i4 & 6) == 0) {
                    if (i2 == 0) {
                        i13 = i12;
                        i16 = -1;
                        i14 = 0;
                    } else {
                        i13 = i12;
                        i14 = 1;
                        i16 = 0;
                    }
                    i15 = i4 | (true != hmlVarC.B(i16) ? 2 : 4);
                } else {
                    i13 = i12;
                    i14 = i2;
                    i15 = i4;
                }
                if ((i5 & 2048) != 0) {
                    i15 |= 48;
                } else {
                    int i25 = i15;
                    if ((i4 & 48) == 0) {
                        i15 = i25 | (true != hmlVarC.E(false) ? 16 : 32);
                    }
                }
                if ((i5 & 4096) != 0) {
                    i15 |= 384;
                } else {
                    int i26 = i15;
                    if ((i4 & 384) == 0) {
                        i15 = i26 | (true == hmlVarC.E(false) ? 256 : 128);
                    }
                }
                i17 = i5 & 8192;
                if (i17 != 0) {
                    i19 = i15 | 3072;
                    i18 = i14;
                } else {
                    int i27 = i15;
                    if ((i4 & 3072) == 0) {
                        i18 = i14;
                        i19 = i27 | (true == hmlVarC.F(qsaVar) ? 2048 : 1024);
                    } else {
                        i18 = i14;
                        i19 = i27;
                    }
                }
                i20 = i19 | 14376960;
                if ((306783379 & i6) == 306783378 && (i20 & 4793491) == 4793490 && hmlVarC.I()) {
                    hmlVarC.s();
                    z5 = z2;
                    i21 = i;
                    i22 = i18;
                    qsaVar2 = qsaVar;
                    z6 = z3;
                    hmlVar2 = hmlVarC;
                    f3 = f2;
                    icsVar3 = icsVar2;
                    z4 = z;
                    ibyVar2 = ibyVar;
                    ivaVar2 = ivaVar;
                } else {
                    ics icsVar4 = i24 == 0 ? ics.e : icsVar2;
                    boolean z9 = (!z7) | z;
                    boolean z10 = (!z8) | z2;
                    if (i9 != 0) {
                        qrnVar2 = null;
                    }
                    float f4 = i10 == 0 ? 1.0f : f2;
                    int i28 = i11 == 0 ? 1 : i;
                    int i29 = ((i13 == 0 ? 0 : 1) ^ 1) | i18;
                    qsa qsaVar3 = i17 == 0 ? qsaVar : null;
                    int i30 = i6 & 14;
                    int i31 = i6 >> 3;
                    ics icsVar5 = icsVar4;
                    iby ibyVar3 = ibw.e;
                    iva ivaVar3 = iuz.b;
                    qrkVarA = qqp.a(qnmVar2, z9, z10, qrnVar2, f4, i28, hmlVarC, ((i20 << 6) & 7168) | i30 | (i31 & 112) | (i31 & 896) | (i6 & 57344) | (i6 & 458752) | (i6 & 3670016), 896);
                    hmlVarC.v(5004770);
                    zD = hmlVarC.D(qrkVarA);
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    if (!zD || objS == hmk.a) {
                        objS = new fdae() { // from class: qre
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return Float.valueOf(((Number) qrkVarA.a()).floatValue());
                            }
                        };
                        hmwVar.af(objS);
                    }
                    hmwVar.ab();
                    int i32 = (i6 << 3) & 896;
                    int i33 = i6 >> 12;
                    int i34 = i20 << 15;
                    qsa qsaVar4 = qsaVar3;
                    b(qnmVar, (fdae) objS, icsVar5, i29, qsaVar4, ibyVar3, ivaVar3, true, hmlVarC, i30 | i32 | (i33 & 7168) | (57344 & i33) | (i33 & 458752) | ((i20 << 18) & 3670016) | (i34 & 29360128) | (i34 & 234881024) | (i34 & 1879048192), (i20 >> 15) & 1022, 0);
                    hmlVar2 = hmlVarC;
                    z4 = z9;
                    icsVar3 = icsVar5;
                    ivaVar2 = ivaVar3;
                    i21 = i28;
                    z5 = z10;
                    ibyVar2 = ibyVar3;
                    f3 = f4;
                    z6 = true;
                    qsaVar2 = qsaVar4;
                    i22 = i29;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: qrf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            qnm qnmVar3 = qnmVar;
                            ics icsVar6 = icsVar3;
                            boolean z11 = z4;
                            boolean z12 = z5;
                            qrn qrnVar3 = qrnVar2;
                            float f5 = f3;
                            int i35 = i21;
                            int i36 = i22;
                            qsa qsaVar5 = qsaVar2;
                            iby ibyVar4 = ibyVar2;
                            iva ivaVar4 = ivaVar2;
                            int i37 = i3;
                            qrj.c(qnmVar3, icsVar6, z11, z12, qrnVar3, f5, i35, i36, qsaVar5, ibyVar4, ivaVar4, z6, (hml) obj, hpy.a(i37 | 1), hpy.a(i4), i5);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i6 |= 24576;
            qrnVar2 = qrnVar;
            i10 = i5 & 32;
            if (i10 != 0) {
            }
            i11 = i5 & 64;
            if (i11 != 0) {
            }
            if ((i5 & 128) != 0) {
            }
            if ((i5 & 256) != 0) {
            }
            if ((i5 & 512) != 0) {
            }
            i12 = i5 & 1024;
            if (i12 != 0) {
            }
            if ((i5 & 2048) != 0) {
            }
            if ((i5 & 4096) != 0) {
            }
            i17 = i5 & 8192;
            if (i17 != 0) {
            }
            i20 = i19 | 14376960;
            if ((306783379 & i6) == 306783378) {
                if (i24 == 0) {
                }
                boolean z92 = (!z7) | z;
                boolean z102 = (!z8) | z2;
                if (i9 != 0) {
                }
                if (i10 == 0) {
                }
                if (i11 == 0) {
                }
                int i292 = ((i13 == 0 ? 0 : 1) ^ 1) | i18;
                if (i17 == 0) {
                }
                int i302 = i6 & 14;
                int i312 = i6 >> 3;
                ics icsVar52 = icsVar4;
                iby ibyVar32 = ibw.e;
                iva ivaVar32 = iuz.b;
                qrkVarA = qqp.a(qnmVar2, z92, z102, qrnVar2, f4, i28, hmlVarC, ((i20 << 6) & 7168) | i302 | (i312 & 112) | (i312 & 896) | (i6 & 57344) | (i6 & 458752) | (i6 & 3670016), 896);
                hmlVarC.v(5004770);
                zD = hmlVarC.D(qrkVarA);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (!zD) {
                    objS = new fdae() { // from class: qre
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return Float.valueOf(((Number) qrkVarA.a()).floatValue());
                        }
                    };
                    hmwVar.af(objS);
                    hmwVar.ab();
                    int i322 = (i6 << 3) & 896;
                    int i332 = i6 >> 12;
                    int i342 = i20 << 15;
                    qsa qsaVar42 = qsaVar3;
                    b(qnmVar, (fdae) objS, icsVar52, i292, qsaVar42, ibyVar32, ivaVar32, true, hmlVarC, i302 | i322 | (i332 & 7168) | (57344 & i332) | (i332 & 458752) | ((i20 << 18) & 3670016) | (i342 & 29360128) | (i342 & 234881024) | (i342 & 1879048192), (i20 >> 15) & 1022, 0);
                    hmlVar2 = hmlVarC;
                    z4 = z92;
                    icsVar3 = icsVar52;
                    ivaVar2 = ivaVar32;
                    i21 = i28;
                    z5 = z102;
                    ibyVar2 = ibyVar32;
                    f3 = f4;
                    z6 = true;
                    qsaVar2 = qsaVar42;
                    i22 = i292;
                }
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i7 = i5 & 4;
        if (i7 != 0) {
        }
        if (i7 == 0) {
        }
        i8 = i5 & 8;
        if (i8 != 0) {
        }
        if (i8 == 0) {
        }
        i9 = i5 & 16;
        if (i9 != 0) {
        }
        qrnVar2 = qrnVar;
        i10 = i5 & 32;
        if (i10 != 0) {
        }
        i11 = i5 & 64;
        if (i11 != 0) {
        }
        if ((i5 & 128) != 0) {
        }
        if ((i5 & 256) != 0) {
        }
        if ((i5 & 512) != 0) {
        }
        i12 = i5 & 1024;
        if (i12 != 0) {
        }
        if ((i5 & 2048) != 0) {
        }
        if ((i5 & 4096) != 0) {
        }
        i17 = i5 & 8192;
        if (i17 != 0) {
        }
        i20 = i19 | 14376960;
        if ((306783379 & i6) == 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public static final void d(final qnm qnmVar, final float f, final ics icsVar, int i, iby ibyVar, iva ivaVar, boolean z, hml hmlVar, final int i2, final int i3) {
        qnm qnmVar2;
        int i4;
        hml hmlVar2;
        final int i5;
        final boolean z2;
        final iby ibyVar2;
        final iva ivaVar2;
        hml hmlVarC = hmlVar.c(402319650);
        if ((i2 & 6) == 0) {
            qnmVar2 = qnmVar;
            i4 = (true != hmlVarC.F(qnmVar2) ? 2 : 4) | i2;
        } else {
            qnmVar2 = qnmVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.A(f) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        int i6 = i3 | 54;
        int i7 = i4 | 920349696;
        if ((306783379 & i7) == 306783378 && (i6 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
            i5 = i;
            ibyVar2 = ibyVar;
            ivaVar2 = ivaVar;
            z2 = z;
            hmlVar2 = hmlVarC;
        } else {
            iby ibyVar3 = ibw.e;
            iva ivaVar3 = iuz.b;
            hmlVarC.v(5004770);
            int i8 = i7 & 112;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (i8 == 32 || objS == hmk.a) {
                objS = new fdae() { // from class: qrc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return Float.valueOf(f);
                    }
                };
                hmwVar.af(objS);
            }
            hmwVar.ab();
            hmlVar2 = hmlVarC;
            b(qnmVar2, (fdae) objS, icsVar, 1, null, ibyVar3, ivaVar3, true, hmlVar2, i7 & 2147483534, i6 & 126, 4096);
            i5 = 1;
            z2 = true;
            ibyVar2 = ibyVar3;
            ivaVar2 = ivaVar3;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: qrd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar3 = (hml) obj;
                    ((Integer) obj2).intValue();
                    qnm qnmVar3 = qnmVar;
                    float f2 = f;
                    ics icsVar2 = icsVar;
                    int i9 = i5;
                    iby ibyVar4 = ibyVar2;
                    iva ivaVar4 = ivaVar2;
                    int i10 = i2;
                    qrj.d(qnmVar3, f2, icsVar2, i9, ibyVar4, ivaVar4, z2, hmlVar3, hpy.a(i10 | 1), hpy.a(i3));
                    return fctx.a;
                }
            };
        }
    }
}
