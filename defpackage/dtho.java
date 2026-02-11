package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtho {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final int i, ics icsVar, dpn dpnVar, long j, long j2, float f, fdau fdauVar, fdat fdatVar, float f2, final fdat fdatVar2, hml hmlVar, final int i2, final int i3) {
        int i4;
        ics icsVar2;
        dpn dpnVarA;
        long jA;
        long jB;
        int i5;
        float f3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        fdau fdauVarD;
        fdat fdatVar3;
        int i15;
        dpn dpnVar2;
        float f4;
        long j3;
        final float f5;
        final fdat fdatVar4;
        final fdau fdauVar2;
        final float f6;
        final long j4;
        final long j5;
        final dpn dpnVar3;
        final ics icsVar3;
        hpx hpxVarL;
        fdatVar2.getClass();
        int i16 = i3 & 1;
        hml hmlVarC = hmlVar.c(-1367939300);
        if (i16 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.B(i) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        int i17 = i3 & 2;
        if (i17 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                icsVar2 = icsVar;
                i4 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i2 & 384) != 0) {
                int i18 = 128;
                if ((i3 & 4) == 0) {
                    dpnVarA = dpnVar;
                    if (hmlVarC.D(dpnVarA)) {
                        i18 = 256;
                    }
                } else {
                    dpnVarA = dpnVar;
                }
                i4 |= i18;
            } else {
                dpnVarA = dpnVar;
            }
            if ((i2 & 3072) != 0) {
                int i19 = 1024;
                jA = j;
                if ((i3 & 8) == 0 && hmlVarC.C(jA)) {
                    i19 = 2048;
                }
                i4 |= i19;
            } else {
                jA = j;
            }
            if ((i2 & 24576) != 0) {
                int i20 = 8192;
                jB = j2;
                if ((i3 & 16) == 0 && hmlVarC.C(jB)) {
                    i20 = 16384;
                }
                i4 |= i20;
            } else {
                jB = j2;
            }
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= 196608;
            } else {
                if ((196608 & i2) == 0) {
                    f3 = f;
                    i4 |= true != hmlVarC.A(f3) ? 65536 : 131072;
                }
                i6 = i3 & 64;
                if (i6 != 0) {
                    i7 = i17;
                    i8 = i4 | 1572864;
                } else {
                    int i21 = i4;
                    if ((i2 & 1572864) == 0) {
                        i7 = i17;
                        i8 = i21 | (true != hmlVarC.F(fdauVar) ? 524288 : 1048576);
                    } else {
                        i7 = i17;
                        i8 = i21;
                    }
                }
                i9 = i3 & 128;
                if (i9 == 0) {
                    if ((i2 & 12582912) == 0) {
                        i10 = i9;
                        i8 |= true != hmlVarC.F(fdatVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                    }
                    i11 = 100663296 | i8;
                    if ((805306368 & i2) == 0) {
                        i11 |= true != hmlVarC.F(fdatVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                    }
                    if ((306783379 & i11) == 306783378 || !hmlVarC.I()) {
                        int i22 = i3 & 16;
                        i12 = i3 & 8;
                        i13 = i3 & 4;
                        hmlVarC.t();
                        if ((i2 & 1) != 0 || hmlVarC.G()) {
                            if (i7 != 0) {
                                icsVar2 = ics.e;
                            }
                            if (i13 == 0) {
                                i11 &= -897;
                                i14 = i22;
                                dpnVarA = dpc.a(0, hmlVarC, 0, 1);
                            } else {
                                i14 = i22;
                            }
                            if (i12 != 0) {
                                jA = dthk.a(hmlVarC);
                                i11 &= -7169;
                            }
                            if (i14 != 0) {
                                jB = dthk.b(hmlVarC);
                                i11 &= -57345;
                            }
                            if (i5 != 0) {
                                f3 = 52.0f;
                            }
                            fdauVarD = i6 == 0 ? hxe.d(-1879901043, new dthm(i), hmlVarC) : fdauVar;
                            fdatVar3 = i10 == 0 ? dtek.b : fdatVar;
                            long j6 = jB;
                            i15 = i11;
                            dpnVar2 = dpnVarA;
                            f4 = 24.0f;
                            j3 = j6;
                        } else {
                            hmlVarC.s();
                            if (i13 != 0) {
                                i11 &= -897;
                            }
                            if (i12 != 0) {
                                i11 &= -7169;
                            }
                            if (i22 != 0) {
                                i11 &= -57345;
                            }
                            i15 = i11;
                            dpnVar2 = dpnVarA;
                            j3 = jB;
                            fdauVarD = fdauVar;
                            fdatVar3 = fdatVar;
                            f4 = f2;
                        }
                        hmlVarC.l();
                        long j7 = jA;
                        fdau fdauVar3 = fdauVarD;
                        fdat fdatVar5 = fdatVar3;
                        ics icsVar4 = icsVar2;
                        gxg.c(i, icsVar4, dpnVar2, j7, j3, f3, fdauVar3, fdatVar5, f4, fdatVar2, hmlVarC, 2147483646 & i15);
                        f5 = f4;
                        fdatVar4 = fdatVar5;
                        fdauVar2 = fdauVar3;
                        f6 = f3;
                        j4 = j3;
                        j5 = j7;
                        dpnVar3 = dpnVar2;
                        icsVar3 = icsVar4;
                    } else {
                        hmlVarC.s();
                        icsVar3 = icsVar2;
                        dpnVar3 = dpnVarA;
                        j5 = jA;
                        fdauVar2 = fdauVar;
                        f6 = f3;
                        j4 = jB;
                        fdatVar4 = fdatVar;
                        f5 = f2;
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: dthl
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) {
                                ((Integer) obj2).intValue();
                                int i23 = i;
                                ics icsVar5 = icsVar3;
                                dpn dpnVar4 = dpnVar3;
                                long j8 = j5;
                                long j9 = j4;
                                float f7 = f6;
                                fdau fdauVar4 = fdauVar2;
                                fdat fdatVar6 = fdatVar4;
                                float f8 = f5;
                                int i24 = i2;
                                dtho.a(i23, icsVar5, dpnVar4, j8, j9, f7, fdauVar4, fdatVar6, f8, fdatVar2, (hml) obj, hpy.a(i24 | 1), i3);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i8 |= 12582912;
                i10 = i9;
                i11 = 100663296 | i8;
                if ((805306368 & i2) == 0) {
                }
                if ((306783379 & i11) == 306783378) {
                    int i222 = i3 & 16;
                    i12 = i3 & 8;
                    i13 = i3 & 4;
                    hmlVarC.t();
                    if ((i2 & 1) != 0) {
                        if (i7 != 0) {
                        }
                        if (i13 == 0) {
                        }
                        if (i12 != 0) {
                        }
                        if (i14 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        long j62 = jB;
                        i15 = i11;
                        dpnVar2 = dpnVarA;
                        f4 = 24.0f;
                        j3 = j62;
                        hmlVarC.l();
                        long j72 = jA;
                        fdau fdauVar32 = fdauVarD;
                        fdat fdatVar52 = fdatVar3;
                        ics icsVar42 = icsVar2;
                        gxg.c(i, icsVar42, dpnVar2, j72, j3, f3, fdauVar32, fdatVar52, f4, fdatVar2, hmlVarC, 2147483646 & i15);
                        f5 = f4;
                        fdatVar4 = fdatVar52;
                        fdauVar2 = fdauVar32;
                        f6 = f3;
                        j4 = j3;
                        j5 = j72;
                        dpnVar3 = dpnVar2;
                        icsVar3 = icsVar42;
                    }
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            f3 = f;
            i6 = i3 & 64;
            if (i6 != 0) {
            }
            i9 = i3 & 128;
            if (i9 == 0) {
            }
            i10 = i9;
            i11 = 100663296 | i8;
            if ((805306368 & i2) == 0) {
            }
            if ((306783379 & i11) == 306783378) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        if ((i2 & 384) != 0) {
        }
        if ((i2 & 3072) != 0) {
        }
        if ((i2 & 24576) != 0) {
        }
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        f3 = f;
        i6 = i3 & 64;
        if (i6 != 0) {
        }
        i9 = i3 & 128;
        if (i9 == 0) {
        }
        i10 = i9;
        i11 = 100663296 | i8;
        if ((805306368 & i2) == 0) {
        }
        if ((306783379 & i11) == 306783378) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
