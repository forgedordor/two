package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtgq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ics icsVar, fdat fdatVar, fdat fdatVar2, fdat fdatVar3, fdat fdatVar4, int i, long j, long j2, ehc ehcVar, final fdau fdauVar, hml hmlVar, final int i2, final int i3) {
        int i4;
        fdat fdatVar5;
        int i5;
        fdat fdatVar6;
        int i6;
        fdat fdatVar7;
        int i7;
        fdat fdatVar8;
        int i8;
        fdau fdauVar2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        long j3;
        long jA;
        hml hmlVar2;
        ehc ehcVar2;
        long j4;
        int i15;
        fdat fdatVar9;
        fdat fdatVar10;
        fdat fdatVar11;
        long j5;
        ics icsVar2;
        fdat fdatVar12;
        final ics icsVar3;
        final fdat fdatVar13;
        final fdat fdatVar14;
        final fdat fdatVar15;
        final fdat fdatVar16;
        final int i16;
        final long j6;
        final long j7;
        final ehc ehcVar3;
        hpx hpxVarL;
        fdauVar.getClass();
        int i17 = i3 & 1;
        hml hmlVarC = hmlVar.c(303642276);
        if (i17 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        int i18 = i3 & 2;
        if (i18 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                fdatVar5 = fdatVar;
                i4 |= true != hmlVarC.F(fdatVar5) ? 16 : 32;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else {
                if ((i2 & 384) == 0) {
                    fdatVar6 = fdatVar2;
                    i4 |= true != hmlVarC.F(fdatVar6) ? 128 : 256;
                }
                i6 = i3 & 8;
                if (i6 != 0) {
                    i4 |= 3072;
                } else {
                    if ((i2 & 3072) == 0) {
                        fdatVar7 = fdatVar3;
                        i4 |= true != hmlVarC.F(fdatVar7) ? 1024 : 2048;
                    }
                    i7 = i3 & 16;
                    if (i7 != 0) {
                        if ((i2 & 24576) == 0) {
                            fdatVar8 = fdatVar4;
                            i4 |= true != hmlVarC.F(fdatVar8) ? 8192 : 16384;
                        }
                        if ((196608 & i2) == 0) {
                            int i19 = 65536;
                            if ((i3 & 32) == 0 && hmlVarC.B(i)) {
                                i19 = 131072;
                            }
                            i4 |= i19;
                        }
                        if ((i2 & 1572864) == 0) {
                            int i20 = 524288;
                            if ((i3 & 64) == 0 && hmlVarC.C(j)) {
                                i20 = 1048576;
                            }
                            i4 |= i20;
                        }
                        if ((i2 & 12582912) == 0) {
                            i8 = i17;
                            int i21 = 4194304;
                            if ((i3 & 128) == 0 && hmlVarC.C(j2)) {
                                i21 = VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                            }
                            i4 |= i21;
                        } else {
                            i8 = i17;
                        }
                        if ((100663296 & i2) == 0) {
                            int i22 = i3 & 256;
                            int i23 = VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING;
                            if (i22 == 0 && hmlVarC.D(ehcVar)) {
                                i23 = VCardConfig.FLAG_APPEND_TYPE_PARAM;
                            }
                            i4 |= i23;
                        }
                        if ((805306368 & i2) == 0) {
                            fdauVar2 = fdauVar;
                            i4 |= true != hmlVarC.F(fdauVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                        } else {
                            fdauVar2 = fdauVar;
                        }
                        if ((306783379 & i4) == 306783378 && hmlVarC.I()) {
                            hmlVarC.s();
                            i16 = i;
                            hmlVar2 = hmlVarC;
                            fdatVar13 = fdatVar5;
                            fdatVar14 = fdatVar6;
                            fdatVar15 = fdatVar7;
                            fdatVar16 = fdatVar8;
                            icsVar3 = icsVar;
                            j6 = j;
                            j7 = j2;
                            ehcVar3 = ehcVar;
                        } else {
                            i9 = i3 & 256;
                            i10 = i3 & 128;
                            i11 = i3 & 64;
                            i12 = i3 & 32;
                            hmlVarC.t();
                            if ((i2 & 1) != 0 || hmlVarC.G()) {
                                ics icsVar4 = i8 == 0 ? ics.e : icsVar;
                                fdat fdatVar17 = i18 == 0 ? dteh.a : fdatVar5;
                                fdat fdatVar18 = i5 == 0 ? dteh.b : fdatVar6;
                                fdat fdatVar19 = i6 == 0 ? dteh.c : fdatVar7;
                                fdat fdatVar20 = i7 == 0 ? dteh.d : fdatVar8;
                                if (i12 == 0) {
                                    i13 = i4 & (-458753);
                                    i14 = 2;
                                } else {
                                    i13 = i4;
                                    i14 = i;
                                }
                                if (i11 == 0) {
                                    j3 = glz.a(hmlVarC).n;
                                    i13 &= -3670017;
                                } else {
                                    j3 = j;
                                }
                                if (i10 == 0) {
                                    jA = dtdu.a(j3, hmlVarC);
                                    i13 &= -29360129;
                                } else {
                                    jA = j2;
                                }
                                if (i9 == 0) {
                                    hmlVarC.v(-1449575040);
                                    hmlVar2 = hmlVarC;
                                    egw egwVar = new egw(ehv.g(hmlVarC), ehv.c(hmlVarC));
                                    ((hmw) hmlVar2).ab();
                                    ehcVar2 = egwVar;
                                    j4 = jA;
                                    i15 = i14;
                                    fdatVar9 = fdatVar17;
                                    fdatVar10 = fdatVar19;
                                    fdatVar11 = fdatVar20;
                                    j5 = j3;
                                    icsVar2 = icsVar4;
                                    i4 = i13 & (-234881025);
                                } else {
                                    hmlVar2 = hmlVarC;
                                    ehcVar2 = ehcVar;
                                    j4 = jA;
                                    i15 = i14;
                                    fdatVar9 = fdatVar17;
                                    fdatVar10 = fdatVar19;
                                    fdatVar11 = fdatVar20;
                                    i4 = i13;
                                    j5 = j3;
                                    icsVar2 = icsVar4;
                                }
                                fdatVar12 = fdatVar18;
                            } else {
                                hmlVarC.s();
                                if (i12 != 0) {
                                    i4 &= -458753;
                                }
                                if (i11 != 0) {
                                    i4 &= -3670017;
                                }
                                if (i10 != 0) {
                                    i4 &= -29360129;
                                }
                                if (i9 != 0) {
                                    i4 &= -234881025;
                                }
                                i15 = i;
                                j5 = j;
                                j4 = j2;
                                ehcVar2 = ehcVar;
                                hmlVar2 = hmlVarC;
                                fdatVar9 = fdatVar5;
                                fdatVar12 = fdatVar6;
                                fdatVar10 = fdatVar7;
                                fdatVar11 = fdatVar8;
                                icsVar2 = icsVar;
                            }
                            hmlVar2.l();
                            grq.b(icsVar2, fdatVar9, fdatVar12, fdatVar10, fdatVar11, i15, j5, j4, ehcVar2, fdauVar2, hmlVar2, i4 & 2147483646);
                            icsVar3 = icsVar2;
                            fdatVar13 = fdatVar9;
                            fdatVar14 = fdatVar12;
                            fdatVar15 = fdatVar10;
                            fdatVar16 = fdatVar11;
                            i16 = i15;
                            j6 = j5;
                            j7 = j4;
                            ehcVar3 = ehcVar2;
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL != null) {
                            hpxVarL.d = new fdat() { // from class: dtgp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdat
                                public final Object a(Object obj, Object obj2) {
                                    ((Integer) obj2).intValue();
                                    ics icsVar5 = icsVar3;
                                    fdat fdatVar21 = fdatVar13;
                                    fdat fdatVar22 = fdatVar14;
                                    fdat fdatVar23 = fdatVar15;
                                    fdat fdatVar24 = fdatVar16;
                                    int i24 = i16;
                                    long j8 = j6;
                                    long j9 = j7;
                                    ehc ehcVar4 = ehcVar3;
                                    int i25 = i2;
                                    dtgq.a(icsVar5, fdatVar21, fdatVar22, fdatVar23, fdatVar24, i24, j8, j9, ehcVar4, fdauVar, (hml) obj, hpy.a(i25 | 1), i3);
                                    return fctx.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i4 |= 24576;
                    fdatVar8 = fdatVar4;
                    if ((196608 & i2) == 0) {
                    }
                    if ((i2 & 1572864) == 0) {
                    }
                    if ((i2 & 12582912) == 0) {
                    }
                    if ((100663296 & i2) == 0) {
                    }
                    if ((805306368 & i2) == 0) {
                    }
                    if ((306783379 & i4) == 306783378) {
                        i9 = i3 & 256;
                        i10 = i3 & 128;
                        i11 = i3 & 64;
                        i12 = i3 & 32;
                        hmlVarC.t();
                        if ((i2 & 1) != 0) {
                            if (i8 == 0) {
                            }
                            if (i18 == 0) {
                            }
                            if (i5 == 0) {
                            }
                            if (i6 == 0) {
                            }
                            if (i7 == 0) {
                            }
                            if (i12 == 0) {
                            }
                            if (i11 == 0) {
                            }
                            if (i10 == 0) {
                            }
                            if (i9 == 0) {
                            }
                            fdatVar12 = fdatVar18;
                            hmlVar2.l();
                            grq.b(icsVar2, fdatVar9, fdatVar12, fdatVar10, fdatVar11, i15, j5, j4, ehcVar2, fdauVar2, hmlVar2, i4 & 2147483646);
                            icsVar3 = icsVar2;
                            fdatVar13 = fdatVar9;
                            fdatVar14 = fdatVar12;
                            fdatVar15 = fdatVar10;
                            fdatVar16 = fdatVar11;
                            i16 = i15;
                            j6 = j5;
                            j7 = j4;
                            ehcVar3 = ehcVar2;
                        }
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL != null) {
                    }
                }
                fdatVar7 = fdatVar3;
                i7 = i3 & 16;
                if (i7 != 0) {
                }
                fdatVar8 = fdatVar4;
                if ((196608 & i2) == 0) {
                }
                if ((i2 & 1572864) == 0) {
                }
                if ((i2 & 12582912) == 0) {
                }
                if ((100663296 & i2) == 0) {
                }
                if ((805306368 & i2) == 0) {
                }
                if ((306783379 & i4) == 306783378) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                }
            }
            fdatVar6 = fdatVar2;
            i6 = i3 & 8;
            if (i6 != 0) {
            }
            fdatVar7 = fdatVar3;
            i7 = i3 & 16;
            if (i7 != 0) {
            }
            fdatVar8 = fdatVar4;
            if ((196608 & i2) == 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            if ((i2 & 12582912) == 0) {
            }
            if ((100663296 & i2) == 0) {
            }
            if ((805306368 & i2) == 0) {
            }
            if ((306783379 & i4) == 306783378) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        fdatVar5 = fdatVar;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        fdatVar6 = fdatVar2;
        i6 = i3 & 8;
        if (i6 != 0) {
        }
        fdatVar7 = fdatVar3;
        i7 = i3 & 16;
        if (i7 != 0) {
        }
        fdatVar8 = fdatVar4;
        if ((196608 & i2) == 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if ((i2 & 12582912) == 0) {
        }
        if ((100663296 & i2) == 0) {
        }
        if ((805306368 & i2) == 0) {
        }
        if ((306783379 & i4) == 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }
}
