package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtdi {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final fdae fdaeVar, ics icsVar, boolean z, ikp ikpVar, gal galVar, gaq gaqVar, dky dkyVar, egc egcVar, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        fdae fdaeVar2;
        int i3;
        ics icsVar2;
        int i4;
        ikp ikpVar2;
        gal galVarB;
        gaq gaqVar2;
        int i5;
        dky dkyVar2;
        int i6;
        int i7;
        fdau fdauVar2;
        int i8;
        int i9;
        int i10;
        int i11;
        ikp ikpVarA;
        dky dkyVar3;
        egc egcVar2;
        gaq gaqVar3;
        ics icsVar3;
        boolean z2;
        gal galVar2;
        dky dkyVar4;
        ikp ikpVar3;
        egc egcVar3;
        hml hmlVar2;
        final ics icsVar4;
        final boolean z3;
        final ikp ikpVar4;
        final gal galVar3;
        final gaq gaqVar4;
        final dky dkyVar5;
        final egc egcVar4;
        hpx hpxVarL;
        fdaeVar.getClass();
        fdauVar.getClass();
        int i12 = i2 & 1;
        hml hmlVarC = hmlVar.c(1817036644);
        if (i12 != 0) {
            i3 = i | 6;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        int i13 = i2 & 2;
        if (i13 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            boolean z4 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i14 = 1024;
                if ((i2 & 8) == 0) {
                    ikpVar2 = ikpVar;
                    if (hmlVarC.D(ikpVar2)) {
                        i14 = 2048;
                    }
                } else {
                    ikpVar2 = ikpVar;
                }
                i3 |= i14;
            } else {
                ikpVar2 = ikpVar;
            }
            if ((i & 24576) != 0) {
                int i15 = 8192;
                if ((i2 & 16) == 0) {
                    galVarB = galVar;
                    if (hmlVarC.D(galVarB)) {
                        i15 = 16384;
                    }
                } else {
                    galVarB = galVar;
                }
                i3 |= i15;
            } else {
                galVarB = galVar;
            }
            if ((196608 & i) != 0) {
                int i16 = 65536;
                if ((i2 & 32) == 0) {
                    gaqVar2 = gaqVar;
                    if (hmlVarC.D(gaqVar2)) {
                        i16 = 131072;
                    }
                } else {
                    gaqVar2 = gaqVar;
                }
                i3 |= i16;
            } else {
                gaqVar2 = gaqVar;
            }
            i5 = i2 & 64;
            if (i5 == 0) {
                i3 |= 1572864;
            } else {
                if ((1572864 & i) == 0) {
                    dkyVar2 = dkyVar;
                    i3 |= true != hmlVarC.D(dkyVar2) ? 524288 : 1048576;
                }
                i6 = i2 & 128;
                if (i6 == 0) {
                    if ((i & 12582912) == 0) {
                        i7 = i13;
                        i3 |= true != hmlVarC.D(egcVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                    }
                    if ((i2 & 256) == 0) {
                        i3 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        i3 |= true != hmlVarC.D(null) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                    }
                    if ((805306368 & i) != 0) {
                        fdauVar2 = fdauVar;
                        i3 |= true != hmlVarC.F(fdauVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                    } else {
                        fdauVar2 = fdauVar;
                    }
                    if ((306783379 & i3) == 306783378 || !hmlVarC.I()) {
                        i8 = i2 & 32;
                        i9 = i2 & 16;
                        i10 = i2 & 8;
                        hmlVarC.t();
                        if ((i & 1) != 0 || hmlVarC.G()) {
                            if (i7 != 0) {
                                icsVar2 = ics.e;
                            }
                            ics icsVar5 = icsVar2;
                            boolean z5 = (!z4) | z;
                            if (i10 == 0) {
                                egc egcVar5 = dtdc.a;
                                i11 = i3 & (-7169);
                                ikpVarA = dtdc.a(hmlVarC);
                            } else {
                                i11 = i3;
                                ikpVarA = ikpVar2;
                            }
                            if (i9 == 0) {
                                egc egcVar6 = dtdc.a;
                                dkyVar3 = null;
                                i11 &= -57345;
                                galVarB = dtdc.b(0L, 0L, hmlVarC, 15);
                            } else {
                                dkyVar3 = null;
                            }
                            if (i8 != 0) {
                                egc egcVar7 = dtdc.a;
                                hmlVarC.v(-2117320195);
                                egc egcVar8 = gam.a;
                                gaq gaqVarD = gam.d(0.0f, 0.0f, 0.0f, 0.0f, 0);
                                ((hmw) hmlVarC).ab();
                                gaqVar2 = gaqVarD;
                                i11 &= -458753;
                            }
                            if (i5 != 0) {
                                dkyVar2 = dkyVar3;
                            }
                            if (i6 == 0) {
                                egc egcVar9 = dtdc.a;
                                egcVar2 = dtdc.a;
                            } else {
                                egcVar2 = egcVar;
                            }
                            gaqVar3 = gaqVar2;
                            icsVar3 = icsVar5;
                            z2 = z5;
                            galVar2 = galVarB;
                            dkyVar4 = dkyVar2;
                            ikpVar3 = ikpVarA;
                            i3 = i11;
                            egcVar3 = egcVar2;
                        } else {
                            hmlVarC.s();
                            if (i10 != 0) {
                                i3 &= -7169;
                            }
                            if (i9 != 0) {
                                i3 &= -57345;
                            }
                            if (i8 != 0) {
                                i3 &= -458753;
                            }
                            z2 = z;
                            egcVar3 = egcVar;
                            galVar2 = galVarB;
                            gaqVar3 = gaqVar2;
                            dkyVar4 = dkyVar2;
                            icsVar3 = icsVar2;
                            ikpVar3 = ikpVar2;
                        }
                        hmlVarC.l();
                        hmlVar2 = hmlVarC;
                        gax.a(fdaeVar2, icsVar3, z2, ikpVar3, galVar2, gaqVar3, dkyVar4, egcVar3, fdauVar2, hmlVar2, i3 & 2147483646, 0);
                        icsVar4 = icsVar3;
                        z3 = z2;
                        ikpVar4 = ikpVar3;
                        galVar3 = galVar2;
                        gaqVar4 = gaqVar3;
                        dkyVar5 = dkyVar4;
                        egcVar4 = egcVar3;
                    } else {
                        hmlVarC.s();
                        z3 = z;
                        icsVar4 = icsVar2;
                        ikpVar4 = ikpVar2;
                        hmlVar2 = hmlVarC;
                        galVar3 = galVarB;
                        gaqVar4 = gaqVar2;
                        dkyVar5 = dkyVar2;
                        egcVar4 = egcVar;
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: dtdf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) {
                                ((Integer) obj2).intValue();
                                fdae fdaeVar3 = fdaeVar;
                                ics icsVar6 = icsVar4;
                                boolean z6 = z3;
                                ikp ikpVar5 = ikpVar4;
                                gal galVar4 = galVar3;
                                gaq gaqVar5 = gaqVar4;
                                dky dkyVar6 = dkyVar5;
                                egc egcVar10 = egcVar4;
                                dtdi.a(fdaeVar3, icsVar6, z6, ikpVar5, galVar4, gaqVar5, dkyVar6, egcVar10, fdauVar, (hml) obj, hpy.a(i | 1), i2);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i3 |= 12582912;
                i7 = i13;
                if ((i2 & 256) == 0) {
                }
                if ((805306368 & i) != 0) {
                }
                if ((306783379 & i3) == 306783378) {
                    i8 = i2 & 32;
                    i9 = i2 & 16;
                    i10 = i2 & 8;
                    hmlVarC.t();
                    if ((i & 1) != 0) {
                        if (i7 != 0) {
                        }
                        ics icsVar52 = icsVar2;
                        boolean z52 = (!z4) | z;
                        if (i10 == 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i8 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 == 0) {
                        }
                        gaqVar3 = gaqVar2;
                        icsVar3 = icsVar52;
                        z2 = z52;
                        galVar2 = galVarB;
                        dkyVar4 = dkyVar2;
                        ikpVar3 = ikpVarA;
                        i3 = i11;
                        egcVar3 = egcVar2;
                        hmlVarC.l();
                        hmlVar2 = hmlVarC;
                        gax.a(fdaeVar2, icsVar3, z2, ikpVar3, galVar2, gaqVar3, dkyVar4, egcVar3, fdauVar2, hmlVar2, i3 & 2147483646, 0);
                        icsVar4 = icsVar3;
                        z3 = z2;
                        ikpVar4 = ikpVar3;
                        galVar3 = galVar2;
                        gaqVar4 = gaqVar3;
                        dkyVar5 = dkyVar4;
                        egcVar4 = egcVar3;
                    }
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            dkyVar2 = dkyVar;
            i6 = i2 & 128;
            if (i6 == 0) {
            }
            i7 = i13;
            if ((i2 & 256) == 0) {
            }
            if ((805306368 & i) != 0) {
            }
            if ((306783379 & i3) == 306783378) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) != 0) {
        }
        if ((196608 & i) != 0) {
        }
        i5 = i2 & 64;
        if (i5 == 0) {
        }
        dkyVar2 = dkyVar;
        i6 = i2 & 128;
        if (i6 == 0) {
        }
        i7 = i13;
        if ((i2 & 256) == 0) {
        }
        if ((805306368 & i) != 0) {
        }
        if ((306783379 & i3) == 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final fdae fdaeVar, ics icsVar, boolean z, ikp ikpVar, gal galVar, gaq gaqVar, egc egcVar, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        int i4;
        ikp ikpVarA;
        gal galVar2;
        gaq gaqVar2;
        int i5;
        egc egcVar2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        gaq gaqVarC;
        egc egcVar3;
        gaq gaqVar3;
        ics icsVar3;
        boolean z2;
        ikp ikpVar2;
        gal galVar3;
        final boolean z3;
        final ikp ikpVar3;
        final gal galVar4;
        final egc egcVar4;
        hpx hpxVarL;
        fdaeVar.getClass();
        fdauVar.getClass();
        int i11 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1787590994);
        if (i11 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.F(fdaeVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i12 = i2 & 2;
        if (i12 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            boolean z4 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i13 = 1024;
                if ((i2 & 8) == 0) {
                    ikpVarA = ikpVar;
                    if (hmlVarC.D(ikpVarA)) {
                        i13 = 2048;
                    }
                } else {
                    ikpVarA = ikpVar;
                }
                i3 |= i13;
            } else {
                ikpVarA = ikpVar;
            }
            if ((i & 24576) != 0) {
                int i14 = 8192;
                if ((i2 & 16) == 0) {
                    galVar2 = galVar;
                    if (hmlVarC.D(galVar2)) {
                        i14 = 16384;
                    }
                } else {
                    galVar2 = galVar;
                }
                i3 |= i14;
            } else {
                galVar2 = galVar;
            }
            if ((196608 & i) != 0) {
                int i15 = 65536;
                if ((i2 & 32) == 0) {
                    gaqVar2 = gaqVar;
                    if (hmlVarC.D(gaqVar2)) {
                        i15 = 131072;
                    }
                } else {
                    gaqVar2 = gaqVar;
                }
                i3 |= i15;
            } else {
                gaqVar2 = gaqVar;
            }
            if ((i2 & 64) == 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                i3 |= true != hmlVarC.D(null) ? 524288 : 1048576;
            }
            i5 = i2 & 128;
            if (i5 != 0) {
                if ((12582912 & i) == 0) {
                    egcVar2 = egcVar;
                    i3 |= true != hmlVarC.D(egcVar2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                }
                i6 = i3 | 100663296;
                if ((805306368 & i) == 0) {
                    i6 |= true != hmlVarC.F(fdauVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                }
                if ((306783379 & i6) == 306783378 && hmlVarC.I()) {
                    hmlVarC.s();
                    z3 = z;
                    ikpVar3 = ikpVarA;
                    galVar4 = galVar2;
                    egcVar4 = egcVar2;
                } else {
                    int i16 = i2 & 32;
                    i7 = i2 & 16;
                    i8 = i2 & 8;
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        ics icsVar4 = i12 == 0 ? ics.e : icsVar2;
                        boolean z5 = (!z4) | z;
                        if (i8 != 0) {
                            i6 &= -7169;
                            egc egcVar5 = dtdc.a;
                            ikpVarA = dtdc.a(hmlVarC);
                        }
                        if (i7 == 0) {
                            egc egcVar6 = dtdc.a;
                            hmlVarC.v(-1039129803);
                            long jC = dtdu.c(40, hmlVarC);
                            long jC2 = dtdu.c(26, hmlVarC);
                            i9 = i16;
                            long jC3 = dtdu.c(18, hmlVarC);
                            long jF = ijg.f(ije.d(jC3), ije.c(jC3), ije.b(jC3), 0.1f, ije.f(jC3));
                            long jC4 = dtdu.c(18, hmlVarC);
                            long jF2 = ijg.f(ije.d(jC4), ije.c(jC4), ije.b(jC4), 0.38f, ije.f(jC4));
                            egc egcVar7 = gam.a;
                            i10 = i5;
                            gal galVarC = gam.c(jC, jC2, jF, jF2, hmlVarC, 0);
                            ((hmw) hmlVarC).ab();
                            i6 &= -57345;
                            galVar2 = galVarC;
                        } else {
                            i9 = i16;
                            i10 = i5;
                        }
                        if (i9 == 0) {
                            egc egcVar8 = dtdc.a;
                            gaqVarC = dtdc.c(0.0f, hmlVarC, 31);
                            i6 &= -458753;
                        } else {
                            gaqVarC = gaqVar;
                        }
                        if (i10 == 0) {
                            egc egcVar9 = dtdc.a;
                            egcVar3 = dtdc.a;
                        } else {
                            egcVar3 = egcVar;
                        }
                        gaqVar3 = gaqVarC;
                        icsVar3 = icsVar4;
                        z2 = z5;
                        ikpVar2 = ikpVarA;
                        galVar3 = galVar2;
                    } else {
                        hmlVarC.s();
                        if (i8 != 0) {
                            i6 &= -7169;
                        }
                        if (i7 != 0) {
                            i6 &= -57345;
                        }
                        if (i16 != 0) {
                            i6 &= -458753;
                        }
                        z2 = z;
                        galVar3 = galVar2;
                        gaqVar3 = gaqVar2;
                        egcVar3 = egcVar2;
                        icsVar3 = icsVar2;
                        ikpVar2 = ikpVarA;
                    }
                    hmlVarC.l();
                    a(fdaeVar, icsVar3, z2, ikpVar2, galVar3, gaqVar3, null, egcVar3, fdauVar, hmlVarC, i6 & 2147483646, 0);
                    icsVar2 = icsVar3;
                    z3 = z2;
                    ikpVar3 = ikpVar2;
                    galVar4 = galVar3;
                    gaqVar2 = gaqVar3;
                    egcVar4 = egcVar3;
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    final ics icsVar5 = icsVar2;
                    final gaq gaqVar4 = gaqVar2;
                    hpxVarL.d = new fdat() { // from class: dtdd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            fdae fdaeVar2 = fdaeVar;
                            ics icsVar6 = icsVar5;
                            boolean z6 = z3;
                            ikp ikpVar4 = ikpVar3;
                            gal galVar5 = galVar4;
                            gaq gaqVar5 = gaqVar4;
                            egc egcVar10 = egcVar4;
                            dtdi.b(fdaeVar2, icsVar6, z6, ikpVar4, galVar5, gaqVar5, egcVar10, fdauVar, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 12582912;
            egcVar2 = egcVar;
            i6 = i3 | 100663296;
            if ((805306368 & i) == 0) {
            }
            if ((306783379 & i6) == 306783378) {
                int i162 = i2 & 32;
                i7 = i2 & 16;
                i8 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) != 0) {
                    if (i12 == 0) {
                    }
                    boolean z52 = (!z4) | z;
                    if (i8 != 0) {
                    }
                    if (i7 == 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    gaqVar3 = gaqVarC;
                    icsVar3 = icsVar4;
                    z2 = z52;
                    ikpVar2 = ikpVarA;
                    galVar3 = galVar2;
                    hmlVarC.l();
                    a(fdaeVar, icsVar3, z2, ikpVar2, galVar3, gaqVar3, null, egcVar3, fdauVar, hmlVarC, i6 & 2147483646, 0);
                    icsVar2 = icsVar3;
                    z3 = z2;
                    ikpVar3 = ikpVar2;
                    galVar4 = galVar3;
                    gaqVar2 = gaqVar3;
                    egcVar4 = egcVar3;
                }
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) != 0) {
        }
        if ((196608 & i) != 0) {
        }
        if ((i2 & 64) == 0) {
        }
        i5 = i2 & 128;
        if (i5 != 0) {
        }
        egcVar2 = egcVar;
        i6 = i3 | 100663296;
        if ((805306368 & i) == 0) {
        }
        if ((306783379 & i6) == 306783378) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final fdae fdaeVar, ics icsVar, boolean z, ikp ikpVar, gal galVar, gaq gaqVar, egc egcVar, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        fdae fdaeVar2;
        int i3;
        ics icsVar2;
        int i4;
        boolean z2;
        ikp ikpVarA;
        gal galVarD;
        int i5;
        fdau fdauVar2;
        int i6;
        int i7;
        int i8;
        gaq gaqVar2;
        egc egcVar2;
        hml hmlVar2;
        final ics icsVar3;
        final boolean z3;
        final ikp ikpVar2;
        final gal galVar2;
        final gaq gaqVar3;
        final egc egcVar3;
        hpx hpxVarL;
        boolean z4 = z;
        fdaeVar.getClass();
        fdauVar.getClass();
        int i9 = i2 & 1;
        hml hmlVarC = hmlVar.c(97925604);
        if (i9 != 0) {
            i3 = i | 6;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            z2 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z4) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i11 = 1024;
                if ((i2 & 8) == 0) {
                    ikpVarA = ikpVar;
                    if (hmlVarC.D(ikpVarA)) {
                        i11 = 2048;
                    }
                } else {
                    ikpVarA = ikpVar;
                }
                i3 |= i11;
            } else {
                ikpVarA = ikpVar;
            }
            if ((i & 24576) != 0) {
                int i12 = 8192;
                if ((i2 & 16) == 0) {
                    galVarD = galVar;
                    if (hmlVarC.D(galVarD)) {
                        i12 = 16384;
                    }
                } else {
                    galVarD = galVar;
                }
                i3 |= i12;
            } else {
                galVarD = galVar;
            }
            if ((196608 & i) == 0) {
                i3 |= 65536;
            }
            i5 = i3 | 114819072;
            if ((805306368 & i) != 0) {
                fdauVar2 = fdauVar;
                i5 |= true != hmlVarC.F(fdauVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
            } else {
                fdauVar2 = fdauVar;
            }
            if ((306783379 & i5) == 306783378 || !hmlVarC.I()) {
                i6 = i2 & 16;
                i7 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    if (i10 != 0) {
                        icsVar2 = ics.e;
                    }
                    z4 |= true ^ z2;
                    if (i7 != 0) {
                        i5 &= -7169;
                        egc egcVar4 = dtdc.a;
                        ikpVarA = dtdc.a(hmlVarC);
                    }
                    if (i6 != 0) {
                        egc egcVar5 = dtdc.a;
                        i5 &= -57345;
                        galVarD = dtdc.d(hmlVarC);
                    }
                    egc egcVar6 = dtdc.a;
                    hmlVarC.v(1160106173);
                    egc egcVar7 = gam.a;
                    gaq gaqVar4 = new gaq(0.0f, 0.0f, 0.0f, 0.0f);
                    ((hmw) hmlVarC).ab();
                    i8 = i5 & (-458753);
                    gaqVar2 = gaqVar4;
                    egcVar2 = dtdc.a;
                } else {
                    hmlVarC.s();
                    if (i7 != 0) {
                        i5 &= -7169;
                    }
                    if (i6 != 0) {
                        i5 &= -57345;
                    }
                    i8 = i5 & (-458753);
                    gaqVar2 = gaqVar;
                    egcVar2 = egcVar;
                }
                boolean z5 = z4;
                ikp ikpVar3 = ikpVarA;
                gal galVar3 = galVarD;
                hmlVarC.l();
                hmlVar2 = hmlVarC;
                fdau fdauVar3 = fdauVar2;
                ics icsVar4 = icsVar2;
                a(fdaeVar2, icsVar4, z5, ikpVar3, galVar3, gaqVar2, null, egcVar2, fdauVar3, hmlVar2, i8 & 2147024894, 0);
                icsVar3 = icsVar4;
                z3 = z5;
                ikpVar2 = ikpVar3;
                galVar2 = galVar3;
                gaqVar3 = gaqVar2;
                egcVar3 = egcVar2;
            } else {
                hmlVarC.s();
                egcVar3 = egcVar;
                z3 = z4;
                hmlVar2 = hmlVarC;
                icsVar3 = icsVar2;
                ikpVar2 = ikpVarA;
                galVar2 = galVarD;
                gaqVar3 = gaqVar;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dtdh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        fdae fdaeVar3 = fdaeVar;
                        ics icsVar5 = icsVar3;
                        boolean z6 = z3;
                        ikp ikpVar4 = ikpVar2;
                        gal galVar4 = galVar2;
                        gaq gaqVar5 = gaqVar3;
                        egc egcVar8 = egcVar3;
                        dtdi.c(fdaeVar3, icsVar5, z6, ikpVar4, galVar4, gaqVar5, egcVar8, fdauVar, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) != 0) {
        }
        if ((196608 & i) == 0) {
        }
        i5 = i3 | 114819072;
        if ((805306368 & i) != 0) {
        }
        if ((306783379 & i5) == 306783378) {
            i6 = i2 & 16;
            i7 = i2 & 8;
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                }
                z4 |= true ^ z2;
                if (i7 != 0) {
                }
                if (i6 != 0) {
                }
                egc egcVar62 = dtdc.a;
                hmlVarC.v(1160106173);
                egc egcVar72 = gam.a;
                gaq gaqVar42 = new gaq(0.0f, 0.0f, 0.0f, 0.0f);
                ((hmw) hmlVarC).ab();
                i8 = i5 & (-458753);
                gaqVar2 = gaqVar42;
                egcVar2 = dtdc.a;
                boolean z52 = z4;
                ikp ikpVar32 = ikpVarA;
                gal galVar32 = galVarD;
                hmlVarC.l();
                hmlVar2 = hmlVarC;
                fdau fdauVar32 = fdauVar2;
                ics icsVar42 = icsVar2;
                a(fdaeVar2, icsVar42, z52, ikpVar32, galVar32, gaqVar2, null, egcVar2, fdauVar32, hmlVar2, i8 & 2147024894, 0);
                icsVar3 = icsVar42;
                z3 = z52;
                ikpVar2 = ikpVar32;
                galVar2 = galVar32;
                gaqVar3 = gaqVar2;
                egcVar3 = egcVar2;
            }
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final fdae fdaeVar, ics icsVar, boolean z, ikp ikpVar, gal galVar, dky dkyVar, egc egcVar, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        fdae fdaeVar2;
        int i3;
        ics icsVar2;
        int i4;
        ikp ikpVar2;
        gal galVarE;
        dky dkyVar2;
        int i5;
        egc egcVar2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ikp ikpVarA;
        dky dkyVar3;
        ics icsVar3;
        gal galVar2;
        egc egcVar3;
        boolean z2;
        ikp ikpVar3;
        hml hmlVar2;
        final ics icsVar4;
        final boolean z3;
        final ikp ikpVar4;
        final gal galVar3;
        final dky dkyVar4;
        final egc egcVar4;
        hpx hpxVarL;
        fdaeVar.getClass();
        fdauVar.getClass();
        int i11 = i2 & 1;
        hml hmlVarC = hmlVar.c(-229789338);
        if (i11 != 0) {
            i3 = i | 6;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        int i12 = i2 & 2;
        if (i12 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            boolean z4 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i13 = 1024;
                if ((i2 & 8) == 0) {
                    ikpVar2 = ikpVar;
                    if (hmlVarC.D(ikpVar2)) {
                        i13 = 2048;
                    }
                } else {
                    ikpVar2 = ikpVar;
                }
                i3 |= i13;
            } else {
                ikpVar2 = ikpVar;
            }
            if ((i & 24576) != 0) {
                int i14 = 8192;
                if ((i2 & 16) == 0) {
                    galVarE = galVar;
                    if (hmlVarC.D(galVarE)) {
                        i14 = 16384;
                    }
                } else {
                    galVarE = galVar;
                }
                i3 |= i14;
            } else {
                galVarE = galVar;
            }
            if ((i2 & 32) == 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                i3 |= true != hmlVarC.D(null) ? 65536 : 131072;
            }
            if ((1572864 & i) != 0) {
                int i15 = 524288;
                if ((i2 & 64) == 0) {
                    dkyVar2 = dkyVar;
                    if (hmlVarC.D(dkyVar2)) {
                        i15 = 1048576;
                    }
                } else {
                    dkyVar2 = dkyVar;
                }
                i3 |= i15;
            } else {
                dkyVar2 = dkyVar;
            }
            i5 = i2 & 128;
            if (i5 != 0) {
                if ((12582912 & i) == 0) {
                    egcVar2 = egcVar;
                    i3 |= true != hmlVarC.D(egcVar2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                }
                i6 = i3 | 100663296;
                if ((805306368 & i) == 0) {
                    i6 |= true != hmlVarC.F(fdauVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                }
                if ((306783379 & i6) == 306783378 && hmlVarC.I()) {
                    hmlVarC.s();
                    z3 = z;
                    icsVar4 = icsVar2;
                    ikpVar4 = ikpVar2;
                    hmlVar2 = hmlVarC;
                    galVar3 = galVarE;
                    dkyVar4 = dkyVar2;
                    egcVar4 = egcVar2;
                } else {
                    i7 = i2 & 64;
                    i8 = i2 & 16;
                    i9 = i2 & 8;
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        ics icsVar5 = i12 == 0 ? ics.e : icsVar2;
                        boolean z5 = (!z4) | z;
                        if (i9 == 0) {
                            egc egcVar5 = dtdc.a;
                            i10 = i6 & (-7169);
                            ikpVarA = dtdc.a(hmlVarC);
                        } else {
                            i10 = i6;
                            ikpVarA = ikpVar2;
                        }
                        if (i8 != 0) {
                            egc egcVar6 = dtdc.a;
                            i10 &= -57345;
                            galVarE = dtdc.e(0L, 0L, hmlVarC, 15);
                        }
                        if (i7 != 0) {
                            egc egcVar7 = dtdc.a;
                            hmlVarC.v(-1441865597);
                            hmlVarC.v(-649885534);
                            long jC = dtdu.c(25, hmlVarC);
                            hmw hmwVar = (hmw) hmlVarC;
                            hmwVar.ab();
                            dky dkyVarA = dkz.a(1.0f, jC);
                            hmwVar.ab();
                            i10 &= -3670017;
                            dkyVar2 = dkyVarA;
                        }
                        if (i5 == 0) {
                            egc egcVar8 = dtdc.a;
                            ics icsVar6 = icsVar5;
                            dkyVar3 = dkyVar2;
                            icsVar3 = icsVar6;
                            egcVar3 = dtdc.a;
                            ikpVar3 = ikpVarA;
                            galVar2 = galVarE;
                            i6 = i10;
                            z2 = z5;
                        } else {
                            ics icsVar7 = icsVar5;
                            dkyVar3 = dkyVar2;
                            icsVar3 = icsVar7;
                            galVar2 = galVarE;
                            egcVar3 = egcVar2;
                            z2 = z5;
                            ikpVar3 = ikpVarA;
                            i6 = i10;
                        }
                    } else {
                        hmlVarC.s();
                        if (i9 != 0) {
                            i6 &= -7169;
                        }
                        if (i8 != 0) {
                            i6 &= -57345;
                        }
                        if (i7 != 0) {
                            i6 &= -3670017;
                        }
                        z2 = z;
                        galVar2 = galVarE;
                        dkyVar3 = dkyVar2;
                        egcVar3 = egcVar2;
                        icsVar3 = icsVar2;
                        ikpVar3 = ikpVar2;
                    }
                    hmlVarC.l();
                    hmlVar2 = hmlVarC;
                    a(fdaeVar2, icsVar3, z2, ikpVar3, galVar2, null, dkyVar3, egcVar3, fdauVar, hmlVar2, i6 & 2147483646, 0);
                    icsVar4 = icsVar3;
                    z3 = z2;
                    ikpVar4 = ikpVar3;
                    galVar3 = galVar2;
                    dkyVar4 = dkyVar3;
                    egcVar4 = egcVar3;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dtdg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            fdae fdaeVar3 = fdaeVar;
                            ics icsVar8 = icsVar4;
                            boolean z6 = z3;
                            ikp ikpVar5 = ikpVar4;
                            gal galVar4 = galVar3;
                            dky dkyVar5 = dkyVar4;
                            egc egcVar9 = egcVar4;
                            dtdi.d(fdaeVar3, icsVar8, z6, ikpVar5, galVar4, dkyVar5, egcVar9, fdauVar, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 12582912;
            egcVar2 = egcVar;
            i6 = i3 | 100663296;
            if ((805306368 & i) == 0) {
            }
            if ((306783379 & i6) == 306783378) {
                i7 = i2 & 64;
                i8 = i2 & 16;
                i9 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) != 0) {
                    if (i12 == 0) {
                    }
                    boolean z52 = (!z4) | z;
                    if (i9 == 0) {
                    }
                    if (i8 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (i5 == 0) {
                    }
                    hmlVarC.l();
                    hmlVar2 = hmlVarC;
                    a(fdaeVar2, icsVar3, z2, ikpVar3, galVar2, null, dkyVar3, egcVar3, fdauVar, hmlVar2, i6 & 2147483646, 0);
                    icsVar4 = icsVar3;
                    z3 = z2;
                    ikpVar4 = ikpVar3;
                    galVar3 = galVar2;
                    dkyVar4 = dkyVar3;
                    egcVar4 = egcVar3;
                }
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) != 0) {
        }
        if ((i2 & 32) == 0) {
        }
        if ((1572864 & i) != 0) {
        }
        i5 = i2 & 128;
        if (i5 != 0) {
        }
        egcVar2 = egcVar;
        i6 = i3 | 100663296;
        if ((805306368 & i) == 0) {
        }
        if ((306783379 & i6) == 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(final fdae fdaeVar, ics icsVar, boolean z, ikp ikpVar, gal galVar, egc egcVar, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        fdae fdaeVar2;
        int i3;
        ics icsVar2;
        int i4;
        ikp ikpVarA;
        gal galVarF;
        int i5;
        egc egcVar2;
        int i6;
        int i7;
        int i8;
        boolean z2;
        boolean z3;
        gal galVar2;
        egc egcVar3;
        ics icsVar3;
        ikp ikpVar2;
        hml hmlVar2;
        final ics icsVar4;
        final boolean z4;
        final ikp ikpVar3;
        final gal galVar3;
        final egc egcVar4;
        hpx hpxVarL;
        fdaeVar.getClass();
        fdauVar.getClass();
        int i9 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1702119311);
        if (i9 != 0) {
            i3 = i | 6;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            boolean z5 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i11 = 1024;
                if ((i2 & 8) == 0) {
                    ikpVarA = ikpVar;
                    if (hmlVarC.D(ikpVarA)) {
                        i11 = 2048;
                    }
                } else {
                    ikpVarA = ikpVar;
                }
                i3 |= i11;
            } else {
                ikpVarA = ikpVar;
            }
            if ((i & 24576) != 0) {
                int i12 = 8192;
                if ((i2 & 16) == 0) {
                    galVarF = galVar;
                    if (hmlVarC.D(galVarF)) {
                        i12 = 16384;
                    }
                } else {
                    galVarF = galVar;
                }
                i3 |= i12;
            } else {
                galVarF = galVar;
            }
            if ((i2 & 32) == 0) {
                i3 |= 196608;
            } else if ((i & 196608) == 0) {
                i3 |= true != hmlVarC.D(null) ? 65536 : 131072;
            }
            if ((i2 & 64) == 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                i3 |= true != hmlVarC.D(null) ? 524288 : 1048576;
            }
            i5 = i2 & 128;
            if (i5 != 0) {
                if ((12582912 & i) == 0) {
                    egcVar2 = egcVar;
                    i3 |= true != hmlVarC.D(egcVar2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                }
                i6 = i3 | 100663296;
                if ((805306368 & i) == 0) {
                    i6 |= true != hmlVarC.F(fdauVar) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                }
                if ((306783379 & i6) == 306783378 && hmlVarC.I()) {
                    hmlVarC.s();
                    z4 = z;
                    hmlVar2 = hmlVarC;
                    icsVar4 = icsVar2;
                    ikpVar3 = ikpVarA;
                    galVar3 = galVarF;
                    egcVar4 = egcVar2;
                } else {
                    i7 = i2 & 16;
                    i8 = i2 & 8;
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        ics icsVar5 = i10 == 0 ? ics.e : icsVar2;
                        boolean z6 = z | (!z5);
                        if (i8 != 0) {
                            i6 &= -7169;
                            egc egcVar5 = dtdc.a;
                            ikpVarA = dtdc.a(hmlVarC);
                        }
                        if (i7 == 0) {
                            egc egcVar6 = dtdc.a;
                            z2 = z6;
                            i6 &= -57345;
                            galVarF = dtdc.f(0L, hmlVarC, 15);
                        } else {
                            z2 = z6;
                        }
                        if (i5 == 0) {
                            egc egcVar7 = dtdc.a;
                            z3 = z2;
                            egcVar3 = dtdc.b;
                            ikpVar2 = ikpVarA;
                            galVar2 = galVarF;
                            icsVar3 = icsVar5;
                            hmlVarC.l();
                            hmlVar2 = hmlVarC;
                            a(fdaeVar2, icsVar3, z3, ikpVar2, galVar2, null, null, egcVar3, fdauVar, hmlVar2, i6 & 2147483646, 0);
                            icsVar4 = icsVar3;
                            z4 = z3;
                            ikpVar3 = ikpVar2;
                            galVar3 = galVar2;
                            egcVar4 = egcVar3;
                        } else {
                            z3 = z2;
                            galVar2 = galVarF;
                            egcVar3 = egcVar2;
                            icsVar3 = icsVar5;
                        }
                    } else {
                        hmlVarC.s();
                        if (i8 != 0) {
                            i6 &= -7169;
                        }
                        if (i7 != 0) {
                            i6 &= -57345;
                        }
                        z3 = z;
                        galVar2 = galVarF;
                        egcVar3 = egcVar2;
                        icsVar3 = icsVar2;
                    }
                    ikpVar2 = ikpVarA;
                    hmlVarC.l();
                    hmlVar2 = hmlVarC;
                    a(fdaeVar2, icsVar3, z3, ikpVar2, galVar2, null, null, egcVar3, fdauVar, hmlVar2, i6 & 2147483646, 0);
                    icsVar4 = icsVar3;
                    z4 = z3;
                    ikpVar3 = ikpVar2;
                    galVar3 = galVar2;
                    egcVar4 = egcVar3;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dtde
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            fdae fdaeVar3 = fdaeVar;
                            ics icsVar6 = icsVar4;
                            boolean z7 = z4;
                            ikp ikpVar4 = ikpVar3;
                            gal galVar4 = galVar3;
                            egc egcVar8 = egcVar4;
                            dtdi.e(fdaeVar3, icsVar6, z7, ikpVar4, galVar4, egcVar8, fdauVar, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 12582912;
            egcVar2 = egcVar;
            i6 = i3 | 100663296;
            if ((805306368 & i) == 0) {
            }
            if ((306783379 & i6) == 306783378) {
                i7 = i2 & 16;
                i8 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) != 0) {
                    if (i10 == 0) {
                    }
                    boolean z62 = z | (!z5);
                    if (i8 != 0) {
                    }
                    if (i7 == 0) {
                    }
                    if (i5 == 0) {
                    }
                }
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i & 24576) != 0) {
        }
        if ((i2 & 32) == 0) {
        }
        if ((i2 & 64) == 0) {
        }
        i5 = i2 & 128;
        if (i5 != 0) {
        }
        egcVar2 = egcVar;
        i6 = i3 | 100663296;
        if ((805306368 & i) == 0) {
        }
        if ((306783379 & i6) == 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }
}
