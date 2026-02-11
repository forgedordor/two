package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtct {
    public static final /* synthetic */ int a = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new den(0.8f, 0.0f, 0.8f, 0.15f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final fdat fdatVar, ics icsVar, fdat fdatVar2, fdau fdauVar, float f, ehc ehcVar, hck hckVar, hcn hcnVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        int i4;
        fdat fdatVar3;
        int i5;
        int i6;
        float f2;
        ehc ehcVar2;
        hck hckVarB;
        int i7;
        int i8;
        hcn hcnVar2;
        int i9;
        int i10;
        ehc ehcVarA;
        hml hmlVar2;
        int i11;
        hcn hcnVar3;
        ehc ehcVar3;
        fdau fdauVar2;
        ics icsVar3;
        fdat fdatVar4;
        hck hckVar2;
        float f3;
        final ics icsVar4;
        final fdat fdatVar5;
        final fdau fdauVar3;
        final float f4;
        final ehc ehcVar4;
        final hck hckVar3;
        final hcn hcnVar4;
        hpx hpxVarL;
        fdatVar.getClass();
        int i12 = i2 & 1;
        hml hmlVarC = hmlVar.c(1410331364);
        if (i12 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.F(fdatVar) ? 2 : 4) | i;
        } else {
            i3 = i;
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
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    fdatVar3 = fdatVar2;
                    i3 |= true != hmlVarC.F(fdatVar3) ? 128 : 256;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        i3 |= true != hmlVarC.F(fdauVar) ? 1024 : 2048;
                    }
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else {
                        if ((i & 24576) == 0) {
                            f2 = f;
                            i3 |= true != hmlVarC.A(f2) ? 8192 : 16384;
                        }
                        if ((196608 & i) == 0) {
                            int i14 = 65536;
                            if ((i2 & 32) == 0) {
                                ehcVar2 = ehcVar;
                                if (hmlVarC.D(ehcVar2)) {
                                    i14 = 131072;
                                }
                            } else {
                                ehcVar2 = ehcVar;
                            }
                            i3 |= i14;
                        } else {
                            ehcVar2 = ehcVar;
                        }
                        if ((1572864 & i) == 0) {
                            int i15 = 524288;
                            if ((i2 & 64) == 0) {
                                hckVarB = hckVar;
                                if (hmlVarC.D(hckVarB)) {
                                    i15 = 1048576;
                                }
                            } else {
                                hckVarB = hckVar;
                            }
                            i3 |= i15;
                        } else {
                            hckVarB = hckVar;
                        }
                        i7 = i2 & 128;
                        if (i7 == 0) {
                            if ((i & 12582912) == 0) {
                                i8 = i7;
                                hcnVar2 = hcnVar;
                                i3 |= true != hmlVarC.D(hcnVar2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                            }
                            if ((4793491 & i3) == 4793490 || !hmlVarC.I()) {
                                i9 = i2 & 64;
                                i10 = i2 & 32;
                                hmlVarC.t();
                                if ((i & 1) != 0 || hmlVarC.G()) {
                                    if (i13 != 0) {
                                        icsVar2 = ics.e;
                                    }
                                    if (i4 != 0) {
                                        fdatVar3 = dtdy.a;
                                    }
                                    fdau fdauVar4 = i5 == 0 ? dtdy.b : fdauVar;
                                    float f5 = i6 == 0 ? 64.0f : f2;
                                    if (i10 == 0) {
                                        i3 &= -458753;
                                        ehcVarA = dtil.a(hmlVarC);
                                    } else {
                                        ehcVarA = ehcVar2;
                                    }
                                    if (i9 == 0) {
                                        i11 = i8;
                                        hmlVar2 = hmlVarC;
                                        i3 &= -3670017;
                                        hckVarB = dtil.b(0L, 0L, 0L, 0L, 0L, hmlVar2, 63);
                                    } else {
                                        hmlVar2 = hmlVarC;
                                        i11 = i8;
                                    }
                                    hcnVar3 = i11 == 0 ? null : hcnVar;
                                    ehcVar3 = ehcVarA;
                                    fdauVar2 = fdauVar4;
                                    icsVar3 = icsVar2;
                                    fdatVar4 = fdatVar3;
                                    hckVar2 = hckVarB;
                                    f3 = f5;
                                } else {
                                    hmlVarC.s();
                                    if (i10 != 0) {
                                        i3 &= -458753;
                                    }
                                    if (i9 != 0) {
                                        i3 &= -3670017;
                                    }
                                    hmlVar2 = hmlVarC;
                                    icsVar3 = icsVar2;
                                    hcnVar3 = hcnVar2;
                                    ehcVar3 = ehcVar2;
                                    hckVar2 = hckVarB;
                                    fdauVar2 = fdauVar;
                                    f3 = f2;
                                    fdatVar4 = fdatVar3;
                                }
                                hmlVar2.l();
                                fyx.c(fdatVar, icsVar3, fdatVar4, fdauVar2, f3, ehcVar3, hckVar2, hcnVar3, hmlVar2, i3 & 33554430);
                                icsVar4 = icsVar3;
                                fdatVar5 = fdatVar4;
                                fdauVar3 = fdauVar2;
                                f4 = f3;
                                ehcVar4 = ehcVar3;
                                hckVar3 = hckVar2;
                                hcnVar4 = hcnVar3;
                            } else {
                                hmlVarC.s();
                                fdauVar3 = fdauVar;
                                hmlVar2 = hmlVarC;
                                icsVar4 = icsVar2;
                                fdatVar5 = fdatVar3;
                                hcnVar4 = hcnVar2;
                                f4 = f2;
                                ehcVar4 = ehcVar2;
                                hckVar3 = hckVarB;
                            }
                            hpxVarL = hmlVar2.L();
                            if (hpxVarL == null) {
                                hpxVarL.d = new fdat() { // from class: dtcs
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdat
                                    public final Object a(Object obj, Object obj2) {
                                        hml hmlVar3 = (hml) obj;
                                        ((Integer) obj2).intValue();
                                        fdat fdatVar6 = fdatVar;
                                        ics icsVar5 = icsVar4;
                                        fdat fdatVar7 = fdatVar5;
                                        fdau fdauVar5 = fdauVar3;
                                        float f6 = f4;
                                        ehc ehcVar5 = ehcVar4;
                                        int i16 = i;
                                        dtct.a(fdatVar6, icsVar5, fdatVar7, fdauVar5, f6, ehcVar5, hckVar3, hcnVar4, hmlVar3, hpy.a(i16 | 1), i2);
                                        return fctx.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i3 |= 12582912;
                        i8 = i7;
                        hcnVar2 = hcnVar;
                        if ((4793491 & i3) == 4793490) {
                            i9 = i2 & 64;
                            i10 = i2 & 32;
                            hmlVarC.t();
                            if ((i & 1) != 0) {
                                if (i13 != 0) {
                                }
                                if (i4 != 0) {
                                }
                                if (i5 == 0) {
                                }
                                if (i6 == 0) {
                                }
                                if (i10 == 0) {
                                }
                                if (i9 == 0) {
                                }
                                if (i11 == 0) {
                                }
                                ehcVar3 = ehcVarA;
                                fdauVar2 = fdauVar4;
                                icsVar3 = icsVar2;
                                fdatVar4 = fdatVar3;
                                hckVar2 = hckVarB;
                                f3 = f5;
                                hmlVar2.l();
                                fyx.c(fdatVar, icsVar3, fdatVar4, fdauVar2, f3, ehcVar3, hckVar2, hcnVar3, hmlVar2, i3 & 33554430);
                                icsVar4 = icsVar3;
                                fdatVar5 = fdatVar4;
                                fdauVar3 = fdauVar2;
                                f4 = f3;
                                ehcVar4 = ehcVar3;
                                hckVar3 = hckVar2;
                                hcnVar4 = hcnVar3;
                            }
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL == null) {
                        }
                    }
                    f2 = f;
                    if ((196608 & i) == 0) {
                    }
                    if ((1572864 & i) == 0) {
                    }
                    i7 = i2 & 128;
                    if (i7 == 0) {
                    }
                    i8 = i7;
                    hcnVar2 = hcnVar;
                    if ((4793491 & i3) == 4793490) {
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                    }
                }
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                f2 = f;
                if ((196608 & i) == 0) {
                }
                if ((1572864 & i) == 0) {
                }
                i7 = i2 & 128;
                if (i7 == 0) {
                }
                i8 = i7;
                hcnVar2 = hcnVar;
                if ((4793491 & i3) == 4793490) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            fdatVar3 = fdatVar2;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            f2 = f;
            if ((196608 & i) == 0) {
            }
            if ((1572864 & i) == 0) {
            }
            i7 = i2 & 128;
            if (i7 == 0) {
            }
            i8 = i7;
            hcnVar2 = hcnVar;
            if ((4793491 & i3) == 4793490) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        fdatVar3 = fdatVar2;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        f2 = f;
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) == 0) {
        }
        i7 = i2 & 128;
        if (i7 == 0) {
        }
        i8 = i7;
        hcnVar2 = hcnVar;
        if ((4793491 & i3) == 4793490) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @fcsv
    public static final void b(final fdat fdatVar, ics icsVar, final fdat fdatVar2, fdau fdauVar, ehc ehcVar, hck hckVar, hml hmlVar, final int i) {
        fdat fdatVar3;
        int i2;
        fdat fdatVar4;
        hml hmlVar2;
        hck hckVarB;
        ics icsVar2;
        fdau fdauVar2;
        ehc ehcVar2;
        final ics icsVar3;
        final fdau fdauVar3;
        final ehc ehcVar3;
        final hck hckVar2;
        hml hmlVarC = hmlVar.c(-747115003);
        if ((i & 6) == 0) {
            fdatVar3 = fdatVar;
            i2 = (true != hmlVarC.F(fdatVar3) ? 2 : 4) | i;
        } else {
            fdatVar3 = fdatVar;
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            fdatVar4 = fdatVar2;
            i3 |= true != hmlVarC.F(fdatVar4) ? 128 : 256;
        } else {
            fdatVar4 = fdatVar2;
        }
        int i4 = i3 | 3072;
        if ((i & 24576) == 0) {
            i4 = i3 | 11264;
        }
        if ((196608 & i) == 0) {
            i4 |= 65536;
        }
        int i5 = 1572864 | i4;
        if ((599187 & i5) == 599186 && hmlVarC.I()) {
            hmlVarC.s();
            icsVar3 = icsVar;
            fdauVar3 = fdauVar;
            ehcVar3 = ehcVar;
            hckVar2 = hckVar;
            hmlVar2 = hmlVarC;
        } else {
            int i6 = (-516097) & i5;
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                ico icoVar = ics.e;
                fdau fdauVar4 = dtdy.c;
                ehc ehcVarA = dtil.a(hmlVarC);
                hmlVar2 = hmlVarC;
                hckVarB = dtil.b(0L, 0L, 0L, 0L, 0L, hmlVarC, 63);
                icsVar2 = icoVar;
                fdauVar2 = fdauVar4;
                ehcVar2 = ehcVarA;
            } else {
                hmlVarC.s();
                icsVar2 = icsVar;
                fdauVar2 = fdauVar;
                ehcVar2 = ehcVar;
                hckVarB = hckVar;
                hmlVar2 = hmlVarC;
            }
            hmlVar2.l();
            a(fdatVar3, icsVar2, fdatVar4, fdauVar2, 0.0f, ehcVar2, hckVarB, null, hmlVar2, (i5 & 8190) | ((i6 << 3) & 29360128), 16);
            icsVar3 = icsVar2;
            fdauVar3 = fdauVar2;
            ehcVar3 = ehcVar2;
            hckVar2 = hckVarB;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dtcq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    hml hmlVar3 = (hml) obj;
                    ((Integer) obj2).intValue();
                    fdat fdatVar5 = fdatVar;
                    ics icsVar4 = icsVar3;
                    fdat fdatVar6 = fdatVar2;
                    fdau fdauVar5 = fdauVar3;
                    int i7 = i;
                    dtct.b(fdatVar5, icsVar4, fdatVar6, fdauVar5, ehcVar3, hckVar2, hmlVar3, hpy.a(i7 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final hcq c(final float f, hml hmlVar, int i) {
        hmlVar.v(-1873098030);
        Object[] objArr = new Object[0];
        hyr hyrVar = hcq.a;
        hmlVar.v(-1746271574);
        boolean z = true;
        boolean z2 = ((((i & 14) ^ 6) > 4 && hmlVar.A(-3.4028235E38f)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && hmlVar.A(0.0f)) || (i & 48) == 32);
        if ((((i & 896) ^ 384) <= 256 || !hmlVar.A(f)) && (i & 384) != 256) {
            z = false;
        }
        boolean z3 = z2 | z;
        hmw hmwVar = (hmw) hmlVar;
        Object objS = hmwVar.S();
        if (z3 || objS == hmk.a) {
            objS = new fdae() { // from class: dtcr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    int i2 = dtct.a;
                    return new hcq(-3.4028235E38f, 0.0f, f);
                }
            };
            hmwVar.af(objS);
        }
        hmwVar.ab();
        hcq hcqVar = (hcq) hxy.b(objArr, hyrVar, (fdae) objS, hmlVar, 0);
        hmwVar.ab();
        return hcqVar;
    }
}
