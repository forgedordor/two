package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtds {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(boolean z, final fdae fdaeVar, final fdat fdatVar, ics icsVar, boolean z2, fdat fdatVar2, ikp ikpVar, gru gruVar, gry gryVar, dky dkyVar, hml hmlVar, final int i, final int i2, final int i3) {
        int i4;
        fdae fdaeVar2;
        fdat fdatVar3;
        int i5;
        ics icsVar2;
        int i6;
        int i7;
        fdat fdatVar4;
        ikp ikpVar2;
        gru gruVarA;
        int i8;
        int i9;
        boolean z3;
        ikp ikpVarB;
        int i10;
        boolean z4;
        long j;
        boolean z5;
        gry gryVar2;
        dky dkyVar2;
        ikp ikpVar3;
        boolean z6;
        int i11;
        boolean z7;
        int i12;
        ics icsVar3;
        final boolean z8;
        final ics icsVar4;
        final boolean z9;
        final fdat fdatVar5;
        final ikp ikpVar4;
        final gru gruVar2;
        final gry gryVar3;
        final dky dkyVar3;
        hpx hpxVarL;
        fdaeVar.getClass();
        fdatVar.getClass();
        int i13 = i3 & 1;
        hml hmlVarC = hmlVar.c(-1861818496);
        if (i13 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (true != hmlVarC.E(z) ? 2 : 4) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 48) == 0) {
                i4 |= true != hmlVarC.F(fdaeVar2) ? 16 : 32;
            }
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                fdatVar3 = fdatVar;
                i4 |= true != hmlVarC.F(fdatVar3) ? 128 : 256;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    icsVar2 = icsVar;
                    i4 |= true != hmlVarC.D(icsVar2) ? 1024 : 2048;
                }
                i6 = i3 & 16;
                boolean z10 = i6 == 0;
                if (i6 != 0) {
                    i4 |= 24576;
                } else if ((i & 24576) == 0) {
                    i4 |= true != hmlVarC.E(z2) ? 8192 : 16384;
                }
                i7 = i3 & 32;
                if (i7 == 0) {
                    if ((196608 & i) == 0) {
                        fdatVar4 = fdatVar2;
                        i4 |= true != hmlVarC.F(fdatVar4) ? 65536 : 131072;
                    }
                    if ((i3 & 64) == 0) {
                        i4 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        i4 |= true != hmlVarC.F(null) ? 524288 : 1048576;
                    }
                    if ((12582912 & i) != 0) {
                        int i14 = 4194304;
                        if ((i3 & 128) == 0) {
                            ikpVar2 = ikpVar;
                            if (hmlVarC.D(ikpVar2)) {
                                i14 = VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                            }
                        } else {
                            ikpVar2 = ikpVar;
                        }
                        i4 |= i14;
                    } else {
                        ikpVar2 = ikpVar;
                    }
                    if ((i & 100663296) != 0) {
                        int i15 = i3 & 256;
                        int i16 = VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING;
                        if (i15 == 0) {
                            gruVarA = gruVar;
                            if (hmlVarC.D(gruVarA)) {
                                i16 = VCardConfig.FLAG_APPEND_TYPE_PARAM;
                            }
                        } else {
                            gruVarA = gruVar;
                        }
                        i4 |= i16;
                    } else {
                        gruVarA = gruVar;
                    }
                    if ((i & 805306368) == 0) {
                        i4 |= VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
                    }
                    int i17 = ((i2 & 6) != 0 ? i2 | 2 : i2) | 48;
                    boolean z11 = true;
                    if ((i4 & 306783379) != 306783378 && (i17 & 19) == 18 && hmlVarC.I()) {
                        hmlVarC.s();
                        z8 = z;
                        z9 = z2;
                        dkyVar3 = dkyVar;
                        icsVar4 = icsVar2;
                        gruVar2 = gruVarA;
                        fdatVar5 = fdatVar4;
                        ikpVar4 = ikpVar2;
                        gryVar3 = gryVar;
                    } else {
                        i8 = i3 & 256;
                        i9 = i3 & 128;
                        hmlVarC.t();
                        if ((i & 1) != 0 || hmlVarC.G()) {
                            ics icsVar5 = i5 == 0 ? ics.e : icsVar2;
                            z3 = (!z10) | z2;
                            if (i7 != 0) {
                                fdatVar4 = null;
                            }
                            if (i9 == 0) {
                                i4 &= -29360129;
                                hmlVarC.v(858760725);
                                ikpVarB = dtgs.b(15, hmlVarC);
                                ((hmw) hmlVarC).ab();
                            } else {
                                ikpVarB = ikpVar2;
                            }
                            if (i8 != 0) {
                                i4 &= -234881025;
                                gruVarA = dtex.a(0L, 0L, 0L, hmlVarC, 4095);
                            }
                            hmlVarC.v(-1841020999);
                            gry gryVar4 = new gry(1.0f);
                            hmw hmwVar = (hmw) hmlVarC;
                            hmwVar.ab();
                            int i18 = i4 & (-1879048193);
                            hmlVarC.v(1972721871);
                            long jC = dtdu.c(25, hmlVarC);
                            long j2 = ije.g;
                            long jC2 = dtdu.c(18, hmlVarC);
                            long jF = ijg.f(ije.d(jC2), ije.c(jC2), ije.b(jC2), 0.12f, ije.f(jC2));
                            if (z3) {
                                if (!z) {
                                    i10 = i18;
                                    z4 = true;
                                    z11 = false;
                                    j = jF;
                                    z5 = false;
                                }
                                dky dkyVarA = dkz.a(z4 == z5 ? 1.0f : 0.0f, j);
                                hmwVar.ab();
                                gryVar2 = gryVar4;
                                dkyVar2 = dkyVarA;
                                ikpVar3 = ikpVarB;
                                z6 = z3;
                                i11 = i17;
                                z7 = z11;
                                i12 = i10;
                                icsVar3 = icsVar5;
                            } else {
                                if (z) {
                                    i10 = i18;
                                    z5 = true;
                                    z4 = true;
                                    j = j2;
                                } else {
                                    i10 = i18;
                                    z4 = true;
                                    j = jC;
                                    z5 = false;
                                    z11 = false;
                                }
                                dky dkyVarA2 = dkz.a(z4 == z5 ? 1.0f : 0.0f, j);
                                hmwVar.ab();
                                gryVar2 = gryVar4;
                                dkyVar2 = dkyVarA2;
                                ikpVar3 = ikpVarB;
                                z6 = z3;
                                i11 = i17;
                                z7 = z11;
                                i12 = i10;
                                icsVar3 = icsVar5;
                            }
                        } else {
                            hmlVarC.s();
                            if (i9 != 0) {
                                i4 &= -29360129;
                            }
                            if (i8 != 0) {
                                i4 &= -234881025;
                            }
                            i12 = i4 & (-1879048193);
                            z6 = z2;
                            gryVar2 = gryVar;
                            dkyVar2 = dkyVar;
                            ikpVar3 = ikpVar2;
                            i11 = i17;
                            z7 = z;
                            icsVar3 = icsVar2;
                        }
                        gru gruVar3 = gruVarA;
                        fdat fdatVar6 = fdatVar4;
                        hmlVarC.l();
                        gcj.a(z7, fdaeVar2, fdatVar3, icsVar3, z6, fdatVar6, ikpVar3, gruVar3, gryVar2, dkyVar2, hmlVarC, i12 & 268435454, i11 & 112);
                        z8 = z7;
                        icsVar4 = icsVar3;
                        z9 = z6;
                        fdatVar5 = fdatVar6;
                        ikpVar4 = ikpVar3;
                        gruVar2 = gruVar3;
                        gryVar3 = gryVar2;
                        dkyVar3 = dkyVar2;
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: dtdq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) {
                                hml hmlVar2 = (hml) obj;
                                ((Integer) obj2).intValue();
                                boolean z12 = z8;
                                fdae fdaeVar3 = fdaeVar;
                                fdat fdatVar7 = fdatVar;
                                ics icsVar6 = icsVar4;
                                boolean z13 = z9;
                                fdat fdatVar8 = fdatVar5;
                                ikp ikpVar5 = ikpVar4;
                                gru gruVar4 = gruVar2;
                                gry gryVar5 = gryVar3;
                                int i19 = i;
                                dtds.a(z12, fdaeVar3, fdatVar7, icsVar6, z13, fdatVar8, ikpVar5, gruVar4, gryVar5, dkyVar3, hmlVar2, hpy.a(i19 | 1), hpy.a(i2), i3);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i4 |= 196608;
                fdatVar4 = fdatVar2;
                if ((i3 & 64) == 0) {
                }
                if ((12582912 & i) != 0) {
                }
                if ((i & 100663296) != 0) {
                }
                if ((i & 805306368) == 0) {
                }
                int i172 = ((i2 & 6) != 0 ? i2 | 2 : i2) | 48;
                boolean z112 = true;
                if ((i4 & 306783379) != 306783378) {
                    i8 = i3 & 256;
                    i9 = i3 & 128;
                    hmlVarC.t();
                    if ((i & 1) != 0) {
                        if (i5 == 0) {
                        }
                        z3 = (!z10) | z2;
                        if (i7 != 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i8 != 0) {
                        }
                        hmlVarC.v(-1841020999);
                        gry gryVar42 = new gry(1.0f);
                        hmw hmwVar2 = (hmw) hmlVarC;
                        hmwVar2.ab();
                        int i182 = i4 & (-1879048193);
                        hmlVarC.v(1972721871);
                        long jC3 = dtdu.c(25, hmlVarC);
                        long j22 = ije.g;
                        long jC22 = dtdu.c(18, hmlVarC);
                        long jF2 = ijg.f(ije.d(jC22), ije.c(jC22), ije.b(jC22), 0.12f, ije.f(jC22));
                        if (z3) {
                        }
                    }
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            icsVar2 = icsVar;
            i6 = i3 & 16;
            if (i6 == 0) {
            }
            if (i6 != 0) {
            }
            i7 = i3 & 32;
            if (i7 == 0) {
            }
            fdatVar4 = fdatVar2;
            if ((i3 & 64) == 0) {
            }
            if ((12582912 & i) != 0) {
            }
            if ((i & 100663296) != 0) {
            }
            if ((i & 805306368) == 0) {
            }
            int i1722 = ((i2 & 6) != 0 ? i2 | 2 : i2) | 48;
            boolean z1122 = true;
            if ((i4 & 306783379) != 306783378) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        fdatVar3 = fdatVar;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        icsVar2 = icsVar;
        i6 = i3 & 16;
        if (i6 == 0) {
        }
        if (i6 != 0) {
        }
        i7 = i3 & 32;
        if (i7 == 0) {
        }
        fdatVar4 = fdatVar2;
        if ((i3 & 64) == 0) {
        }
        if ((12582912 & i) != 0) {
        }
        if ((i & 100663296) != 0) {
        }
        if ((i & 805306368) == 0) {
        }
        int i17222 = ((i2 & 6) != 0 ? i2 | 2 : i2) | 48;
        boolean z11222 = true;
        if ((i4 & 306783379) != 306783378) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final fdae fdaeVar, final fdat fdatVar, final ics icsVar, final boolean z, final fdat fdatVar2, final fdat fdatVar3, final ikp ikpVar, final gru gruVar, gry gryVar, final dky dkyVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        fdat fdatVar4;
        fdat fdatVar5;
        ikp ikpVar2;
        gru gruVar2;
        dky dkyVar2;
        gry gryVar2;
        hml hmlVar2;
        final gry gryVar3;
        fdaeVar.getClass();
        fdatVar.getClass();
        hml hmlVarC = hmlVar.c(242855447);
        if ((i & 6) == 0) {
            i3 = (true != hmlVarC.E(false) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != hmlVarC.F(fdatVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            icsVar2 = icsVar;
            i3 |= true != hmlVarC.D(icsVar2) ? 1024 : 2048;
        } else {
            icsVar2 = icsVar;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.E(z) ? 8192 : 16384;
        }
        int i4 = i3 | 196608;
        if ((1572864 & i) == 0) {
            fdatVar4 = fdatVar2;
            i4 |= true != hmlVarC.F(fdatVar4) ? 524288 : 1048576;
        } else {
            fdatVar4 = fdatVar2;
        }
        if ((12582912 & i) == 0) {
            fdatVar5 = fdatVar3;
            i4 |= true != hmlVarC.F(fdatVar5) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        } else {
            fdatVar5 = fdatVar3;
        }
        if ((100663296 & i) == 0) {
            ikpVar2 = ikpVar;
            i4 |= true != hmlVarC.D(ikpVar2) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        } else {
            ikpVar2 = ikpVar;
        }
        if ((805306368 & i) == 0) {
            gruVar2 = gruVar;
            i4 |= true != hmlVarC.D(gruVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        } else {
            gruVar2 = gruVar;
        }
        int i5 = (i2 & 6) == 0 ? i2 | 2 : i2;
        if ((i2 & 48) == 0) {
            dkyVar2 = dkyVar;
            i5 |= true != hmlVarC.D(dkyVar2) ? 16 : 32;
        } else {
            dkyVar2 = dkyVar;
        }
        int i6 = i5 | 384;
        if ((306783379 & i4) == 306783378 && (i6 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            gryVar3 = gryVar;
            hmlVar2 = hmlVarC;
        } else {
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                hmlVarC.v(1445578179);
                gry gryVar4 = new gry(0.0f);
                ((hmw) hmlVarC).ab();
                gryVar2 = gryVar4;
            } else {
                hmlVarC.s();
                gryVar2 = gryVar;
            }
            hmlVarC.l();
            hmlVar2 = hmlVarC;
            dky dkyVar3 = dkyVar2;
            gcj.c(fdaeVar, fdatVar, icsVar2, z, fdatVar4, fdatVar5, ikpVar2, gruVar2, gryVar2, dkyVar3, hmlVar2, i4 & 2147483646, i6 & 1008);
            gryVar3 = gryVar2;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dtdr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar3 = (hml) obj;
                    ((Integer) obj2).intValue();
                    fdae fdaeVar2 = fdaeVar;
                    fdat fdatVar6 = fdatVar;
                    ics icsVar3 = icsVar;
                    boolean z2 = z;
                    fdat fdatVar7 = fdatVar2;
                    fdat fdatVar8 = fdatVar3;
                    ikp ikpVar3 = ikpVar;
                    gru gruVar3 = gruVar;
                    gry gryVar5 = gryVar3;
                    int i7 = i;
                    dtds.b(fdaeVar2, fdatVar6, icsVar3, z2, fdatVar7, fdatVar8, ikpVar3, gruVar3, gryVar5, dkyVar, hmlVar3, hpy.a(i7 | 1), hpy.a(i2));
                    return fctx.a;
                }
            };
        }
    }
}
