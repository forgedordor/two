package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cye {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(dfw dfwVar, ics icsVar, dap dapVar, dar darVar, String str, fdau fdauVar, hml hmlVar, int i, int i2) {
        int i3;
        ics icsVar2;
        int i4;
        dap dapVar2;
        int i5;
        dar darVar2;
        int i6;
        String str2;
        ics icsVar3;
        dap dapVar3;
        dar darVar3;
        hpx hpxVarL;
        int i7;
        ics icsVar4;
        int i8 = i2 & 1;
        hml hmlVarC = hmlVar.c(657024243);
        if (i8 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != ((i & 8) == 0 ? hmlVarC.D(dfwVar) : hmlVarC.F(dfwVar)) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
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
                    dapVar2 = dapVar;
                    i3 |= true != hmlVarC.D(dapVar2) ? 128 : 256;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        darVar2 = darVar;
                        i3 |= true != hmlVarC.D(darVar2) ? 1024 : 2048;
                    }
                    i6 = i2 & 16;
                    if (i6 != 0) {
                        if ((i & 24576) == 0) {
                            i3 |= true != hmlVarC.D(str) ? 8192 : 16384;
                        }
                        if ((196608 & i) == 0) {
                            i3 |= true != hmlVarC.F(fdauVar) ? 65536 : 131072;
                        }
                        if (hmlVarC.J((74899 & i3) != 74898, i3 & 1)) {
                            if (i9 != 0) {
                                icsVar4 = ics.e;
                                i7 = i6;
                            } else {
                                i7 = i6;
                                icsVar4 = icsVar2;
                            }
                            dap dapVarA = i4 != 0 ? dae.l(null, 3).a(dae.s(null, null, 15)) : dapVar2;
                            dar darVarA = i5 != 0 ? dae.m(null, 3).a(dae.t(null, null, 15)) : darVar2;
                            String str3 = i7 != 0 ? "AnimatedVisibility" : str;
                            dhk dhkVarB = dhy.b(dfwVar, str3, hmlVarC, (i3 & 14) | ((i3 >> 9) & 112), 0);
                            hmw hmwVar = (hmw) hmlVarC;
                            Object objS = hmwVar.S();
                            if (objS == hmk.a) {
                                objS = cxx.a;
                                hmwVar.af(objS);
                            }
                            int i10 = i3 << 3;
                            d(dhkVarB, (fdap) objS, icsVar4, dapVarA, darVarA, fdauVar, hmlVarC, (i10 & 57344) | (i10 & 896) | 48 | (i10 & 7168) | (i3 & 458752));
                            str2 = str3;
                            icsVar3 = icsVar4;
                            dapVar3 = dapVarA;
                            darVar3 = darVarA;
                        } else {
                            hmlVarC.s();
                            str2 = str;
                            icsVar3 = icsVar2;
                            dapVar3 = dapVar2;
                            darVar3 = darVar2;
                        }
                        hpxVarL = hmlVarC.L();
                        if (hpxVarL != null) {
                            hpxVarL.d = new cxy(dfwVar, icsVar3, dapVar3, darVar3, str2, fdauVar, i, i2);
                            return;
                        }
                        return;
                    }
                    i3 |= 24576;
                    if ((196608 & i) == 0) {
                    }
                    if (hmlVarC.J((74899 & i3) != 74898, i3 & 1)) {
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL != null) {
                    }
                }
                darVar2 = darVar;
                i6 = i2 & 16;
                if (i6 != 0) {
                }
                if ((196608 & i) == 0) {
                }
                if (hmlVarC.J((74899 & i3) != 74898, i3 & 1)) {
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                }
            }
            dapVar2 = dapVar;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            darVar2 = darVar;
            i6 = i2 & 16;
            if (i6 != 0) {
            }
            if ((196608 & i) == 0) {
            }
            if (hmlVarC.J((74899 & i3) != 74898, i3 & 1)) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        dapVar2 = dapVar;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        darVar2 = darVar;
        i6 = i2 & 16;
        if (i6 != 0) {
        }
        if ((196608 & i) == 0) {
        }
        if (hmlVarC.J((74899 & i3) != 74898, i3 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(boolean z, ics icsVar, dap dapVar, dar darVar, String str, fdau fdauVar, hml hmlVar, int i, int i2) {
        boolean z2;
        int i3;
        ics icsVar2;
        int i4;
        dap dapVar2;
        int i5;
        dar darVarA;
        int i6;
        fdau fdauVar2;
        String str2;
        ics icsVar3;
        dap dapVar3;
        dar darVar2;
        hpx hpxVarL;
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1448730565);
        if (i7 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = (true != hmlVarC.E(z2) ? 2 : 4) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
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
                    dapVar2 = dapVar;
                    i3 |= true != hmlVarC.D(dapVar2) ? 128 : 256;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & 3072) == 0) {
                        darVarA = darVar;
                        i3 |= true != hmlVarC.D(darVarA) ? 1024 : 2048;
                    }
                    i6 = i3 | 24576;
                    if ((196608 & i) != 0) {
                        fdauVar2 = fdauVar;
                        i6 |= true != hmlVarC.F(fdauVar2) ? 65536 : 131072;
                    } else {
                        fdauVar2 = fdauVar;
                    }
                    if (hmlVarC.J((74899 & i6) != 74898, i6 & 1)) {
                        hmlVarC.s();
                        str2 = str;
                        icsVar3 = icsVar2;
                        dapVar3 = dapVar2;
                        darVar2 = darVarA;
                    } else {
                        ics icsVar4 = i8 != 0 ? ics.e : icsVar2;
                        dap dapVarA = i4 != 0 ? dae.l(null, 3).a(dae.s(null, null, 15)) : dapVar2;
                        if (i5 != 0) {
                            darVarA = dae.t(null, null, 15).a(dae.m(null, 3));
                        }
                        dhk dhkVarD = dhy.d(Boolean.valueOf(z2), "AnimatedVisibility", hmlVarC, (i6 & 14) | ((i6 >> 9) & 112), 0);
                        hmw hmwVar = (hmw) hmlVarC;
                        Object objS = hmwVar.S();
                        if (objS == hmk.a) {
                            objS = cxn.a;
                            hmwVar.af(objS);
                        }
                        int i9 = i6 << 3;
                        dar darVar3 = darVarA;
                        d(dhkVarD, (fdap) objS, icsVar4, dapVarA, darVar3, fdauVar2, hmlVarC, (i9 & 57344) | (i9 & 896) | 48 | (i9 & 7168) | (i6 & 458752));
                        str2 = "AnimatedVisibility";
                        icsVar3 = icsVar4;
                        dapVar3 = dapVarA;
                        darVar2 = darVar3;
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new cxs(z, icsVar3, dapVar3, darVar2, str2, fdauVar, i, i2);
                        return;
                    }
                    return;
                }
                i3 |= 3072;
                darVarA = darVar;
                i6 = i3 | 24576;
                if ((196608 & i) != 0) {
                }
                if (hmlVarC.J((74899 & i6) != 74898, i6 & 1)) {
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            dapVar2 = dapVar;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            darVarA = darVar;
            i6 = i3 | 24576;
            if ((196608 & i) != 0) {
            }
            if (hmlVarC.J((74899 & i6) != 74898, i6 & 1)) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        dapVar2 = dapVar;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        darVarA = darVar;
        i6 = i3 | 24576;
        if ((196608 & i) != 0) {
        }
        if (hmlVarC.J((74899 & i6) != 74898, i6 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(ego egoVar, boolean z, ics icsVar, dap dapVar, dar darVar, String str, fdau fdauVar, hml hmlVar, int i, int i2) {
        boolean z2;
        int i3;
        ics icsVar2;
        int i4;
        fdau fdauVar2;
        String str2;
        ics icsVar3;
        hpx hpxVarL;
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(234057107);
        if (i5 != 0) {
            i3 = i | 48;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 48) == 0) {
                i3 = (true != hmlVarC.E(z2) ? 16 : 32) | i;
            } else {
                i3 = i;
            }
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.D(dapVar) ? 1024 : 2048;
            }
            if ((i & 24576) == 0) {
                i3 |= true != hmlVarC.D(darVar) ? 8192 : 16384;
            }
            i4 = i3 | 196608;
            if ((1572864 & i) != 0) {
                fdauVar2 = fdauVar;
                i4 |= true != hmlVarC.F(fdauVar2) ? 524288 : 1048576;
            } else {
                fdauVar2 = fdauVar;
            }
            if (hmlVarC.J((599185 & i4) != 599184, i4 & 1)) {
                hmlVarC.s();
                str2 = str;
                icsVar3 = icsVar2;
            } else {
                ics icsVar4 = i6 != 0 ? ics.e : icsVar2;
                int i7 = i4 >> 3;
                dhk dhkVarD = dhy.d(Boolean.valueOf(z2), "AnimatedVisibility", hmlVarC, ((i4 >> 12) & 112) | (i7 & 14), 0);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (objS == hmk.a) {
                    objS = cxt.a;
                    hmwVar.af(objS);
                }
                d(dhkVarD, (fdap) objS, icsVar4, dapVar, darVar, fdauVar2, hmlVarC, (i4 & 57344) | (i4 & 896) | 48 | (i4 & 7168) | (i7 & 458752));
                str2 = "AnimatedVisibility";
                icsVar3 = icsVar4;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new cxu(egoVar, z2, icsVar3, dapVar, darVar, str2, fdauVar, i, i2);
                return;
            }
            return;
        }
        i3 |= 384;
        icsVar2 = icsVar;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        i4 = i3 | 196608;
        if ((1572864 & i) != 0) {
        }
        if (hmlVarC.J((599185 & i4) != 599184, i4 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(dhk dhkVar, fdap fdapVar, ics icsVar, dap dapVar, dar darVar, fdau fdauVar, hml hmlVar, int i) {
        int i2;
        dap dapVar2;
        dar darVar2;
        fdau fdauVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1706321816);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dhkVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            dapVar2 = dapVar;
            i2 |= true != hmlVarC.D(dapVar2) ? 1024 : 2048;
        } else {
            dapVar2 = dapVar;
        }
        if ((i & 24576) == 0) {
            darVar2 = darVar;
            i2 |= true != hmlVarC.D(darVar2) ? 8192 : 16384;
        } else {
            darVar2 = darVar;
        }
        if ((i & 196608) == 0) {
            fdauVar2 = fdauVar;
            i2 |= true != hmlVarC.F(fdauVar2) ? 65536 : 131072;
        } else {
            fdauVar2 = fdauVar;
        }
        if (hmlVarC.J((74899 & i2) != 74898, i2 & 1)) {
            int i4 = i2 & 112;
            boolean z = i4 == 32;
            int i5 = i2 & 14;
            boolean z2 = i5 == 4;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if ((z2 | z) || objS == hmk.a) {
                objS = new cyb(fdapVar, dhkVar);
                hmwVar.af(objS);
            }
            ics icsVarA = iwl.a(icsVar, (fdau) objS);
            Object objS2 = hmwVar.S();
            if (objS2 == hmk.a) {
                objS2 = cyc.a;
                hmwVar.af(objS2);
            }
            int i6 = i5 | 196608;
            int i7 = 57344 & i2;
            int i8 = ((i2 << 6) & 29360128) | i6 | i4 | (i2 & 7168) | i7;
            g(dhkVar, fdapVar, icsVarA, dapVar2, darVar2, (fdat) objS2, fdauVar2, hmlVarC, i8);
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new cyd(dhkVar, fdapVar, icsVar, dapVar, darVar, fdauVar, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean e(dhk dhkVar) {
        Object objE = dhkVar.e();
        cze czeVar = cze.c;
        return objE == czeVar && dhkVar.f() == czeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(edp edpVar, boolean z, ics icsVar, dap dapVar, dar darVar, String str, fdau fdauVar, hml hmlVar, int i, int i2) {
        boolean z2;
        int i3;
        ics icsVar2;
        int i4;
        dap dapVarA;
        int i5;
        dar darVar2;
        int i6;
        fdau fdauVar2;
        ics icsVar3;
        dap dapVar2;
        dar darVar3;
        String str2;
        hpx hpxVarL;
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(1799879339);
        if (i7 != 0) {
            i3 = i | 48;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 48) == 0) {
                i3 = (true != hmlVarC.E(z2) ? 16 : 32) | i;
            } else {
                i3 = i;
            }
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    dapVarA = dapVar;
                    i3 |= true != hmlVarC.D(dapVarA) ? 1024 : 2048;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & 24576) == 0) {
                        darVar2 = darVar;
                        i3 |= true != hmlVarC.D(darVar2) ? 8192 : 16384;
                    }
                    i6 = i3 | 196608;
                    if ((1572864 & i) != 0) {
                        fdauVar2 = fdauVar;
                        i6 |= true != hmlVarC.F(fdauVar2) ? 524288 : 1048576;
                    } else {
                        fdauVar2 = fdauVar;
                    }
                    if (hmlVarC.J((599185 & i6) != 599184, i6 & 1)) {
                        hmlVarC.s();
                        icsVar3 = icsVar2;
                        dapVar2 = dapVarA;
                        darVar3 = darVar2;
                        str2 = str;
                    } else {
                        ics icsVar4 = i8 != 0 ? ics.e : icsVar2;
                        if (i4 != 0) {
                            dapVarA = dae.l(null, 3).a(dae.k(null, null, 15));
                        }
                        dar darVarA = i5 != 0 ? dae.m(null, 3).a(dae.q(null, null, 15)) : darVar2;
                        int i9 = i6 >> 3;
                        dhk dhkVarD = dhy.d(Boolean.valueOf(z2), "AnimatedVisibility", hmlVarC, ((i6 >> 12) & 112) | (i9 & 14), 0);
                        hmw hmwVar = (hmw) hmlVarC;
                        Object objS = hmwVar.S();
                        if (objS == hmk.a) {
                            objS = cxv.a;
                            hmwVar.af(objS);
                        }
                        dap dapVar3 = dapVarA;
                        d(dhkVarD, (fdap) objS, icsVar4, dapVar3, darVarA, fdauVar2, hmlVarC, (i6 & 57344) | (i6 & 896) | 48 | (i6 & 7168) | (i9 & 458752));
                        str2 = "AnimatedVisibility";
                        icsVar3 = icsVar4;
                        dapVar2 = dapVar3;
                        darVar3 = darVarA;
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new cxw(edpVar, z2, icsVar3, dapVar2, darVar3, str2, fdauVar, i, i2);
                        return;
                    }
                    return;
                }
                i3 |= 24576;
                darVar2 = darVar;
                i6 = i3 | 196608;
                if ((1572864 & i) != 0) {
                }
                if (hmlVarC.J((599185 & i6) != 599184, i6 & 1)) {
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            dapVarA = dapVar;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            darVar2 = darVar;
            i6 = i3 | 196608;
            if ((1572864 & i) != 0) {
            }
            if (hmlVarC.J((599185 & i6) != 599184, i6 & 1)) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        dapVarA = dapVar;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        darVar2 = darVar;
        i6 = i3 | 196608;
        if ((1572864 & i) != 0) {
        }
        if (hmlVarC.J((599185 & i6) != 599184, i6 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(dhk dhkVar, fdap fdapVar, ics icsVar, dap dapVar, dar darVar, fdat fdatVar, fdau fdauVar, hml hmlVar, int i) {
        int i2;
        hmw hmwVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1912839215);
        boolean z = true;
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dhkVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(dapVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(darVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 65536 : 131072;
        }
        int i4 = i2 | 1572864;
        if ((12582912 & i) == 0) {
            i4 |= true != hmlVarC.F(fdauVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        int i5 = i4;
        if (!hmlVarC.J((i5 & 4793491) != 4793490, i5 & 1)) {
            hmlVarC.s();
        } else if (((Boolean) fdapVar.invoke(dhkVar.f())).booleanValue() || ((Boolean) fdapVar.invoke(dhkVar.e())).booleanValue() || dhkVar.t() || dhkVar.r()) {
            hmlVarC.v(-232313409);
            int i6 = i5 & 14;
            int i7 = i6 | 48;
            int i8 = i7 & 14;
            if (((i8 ^ 6) <= 4 || !hmlVarC.D(dhkVar)) && (i7 & 6) != 4) {
                z = false;
            }
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS = hmwVar2.S();
            if (z || objS == hmk.a) {
                objS = dhkVar.e();
                hmwVar2.af(objS);
            }
            if (dhkVar.t()) {
                objS = dhkVar.e();
            }
            hmlVarC.v(1844425648);
            cze czeVarK = k(dhkVar, fdapVar, objS, hmlVarC);
            hmwVar2.ab();
            Object objF = dhkVar.f();
            hmlVarC.v(1844425648);
            cze czeVarK2 = k(dhkVar, fdapVar, objF, hmlVarC);
            hmwVar2.ab();
            dhk dhkVarA = dhy.a(dhkVar, czeVarK, czeVarK2, "EnterExitTransition", hmlVarC, i8 | 3072);
            hsf hsfVarA = hsc.a(fdatVar, hmlVarC);
            Object objA = fdatVar.a(dhkVarA.e(), dhkVarA.f());
            boolean zD = hmlVarC.D(dhkVarA) | hmlVarC.D(hsfVarA);
            Object objS2 = hmwVar2.S();
            if (zD || objS2 == hmk.a) {
                objS2 = new cxm(dhkVarA, hsfVarA, null);
                hmwVar2.af(objS2);
            }
            hsf hsfVarA2 = hrt.a(objA, (fdat) objS2, hmlVarC);
            if (e(dhkVarA) && ((Boolean) hsfVarA2.a()).booleanValue()) {
                hmlVarC.v(-230147501);
                hmwVar2.ab();
                hmwVar = hmwVar2;
            } else {
                hmlVarC.v(-231284364);
                Object objS3 = hmwVar2.S();
                if (i6 == 4 || objS3 == hmk.a) {
                    objS3 = new cyh(dhkVarA);
                    hmwVar2.af(objS3);
                }
                int i9 = i5 >> 6;
                int i10 = (i9 & 112) | 24576 | (i9 & 896);
                cyh cyhVar = (cyh) objS3;
                hmwVar = hmwVar2;
                ics icsVarI = dae.i(dhkVarA, dapVar, darVar, null, "Built-in", hmlVarC, i10, 4);
                hmlVarC.v(-7429481);
                hmwVar.ab();
                ics icsVarA = icsVar.a(icsVarI.a(ics.e));
                Object objS4 = hmwVar.S();
                if (objS4 == hmk.a) {
                    objS4 = new cxi(cyhVar);
                    hmwVar.af(objS4);
                }
                cxi cxiVar = (cxi) objS4;
                long jB = hmg.b(hmlVarC);
                long j = jB ^ (jB >>> 32);
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVarA);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.j(fdaeVar);
                } else {
                    hmlVarC.z();
                }
                int i11 = (int) j;
                hsk.b(hmlVarC, cxiVar, jbb.e);
                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                fdat fdatVar2 = jbb.f;
                if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i11))) {
                    Integer numValueOf = Integer.valueOf(i11);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar2);
                }
                hsk.b(hmlVarC, icsVarB, jbb.c);
                fdauVar.a(cyhVar, hmlVarC, Integer.valueOf((i5 >> 18) & 112));
                hmlVarC.n();
                hmwVar.ab();
            }
            hmwVar.ab();
        } else {
            hmlVarC.v(-230141549);
            ((hmw) hmlVarC).ab();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new cxj(dhkVar, fdapVar, icsVar, dapVar, darVar, fdatVar, fdauVar, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void h(dhk dhkVar, fdap fdapVar, ics icsVar, dap dapVar, dar darVar, fdau fdauVar, hml hmlVar, int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1699747442);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dhkVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdapVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(dapVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.D(darVar) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.F(fdauVar) ? 65536 : 131072;
        }
        if (hmlVarC.J((74899 & i2) != 74898, i2 & 1)) {
            d(dhkVar, fdapVar, icsVar, dapVar, darVar, fdauVar, hmlVarC, i2 & 524286);
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new cxr(dhkVar, fdapVar, icsVar, dapVar, darVar, fdauVar, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(ego egoVar, dfw dfwVar, ics icsVar, dap dapVar, dar darVar, String str, fdau fdauVar, hml hmlVar, int i) {
        int i2;
        dap dapVar2;
        fdau fdauVar2;
        ics icsVar2;
        dar darVar2;
        String str2;
        int i3 = i & 48;
        hml hmlVarC = hmlVar.c(1763490971);
        if (i3 == 0) {
            i2 = (true != ((i & 64) == 0 ? hmlVarC.D(dfwVar) : hmlVarC.F(dfwVar)) ? 16 : 32) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            dapVar2 = dapVar;
            i4 |= true != hmlVarC.D(dapVar2) ? 1024 : 2048;
        } else {
            dapVar2 = dapVar;
        }
        int i5 = i4 | 221184;
        if ((1572864 & i) == 0) {
            fdauVar2 = fdauVar;
            i5 |= true != hmlVarC.F(fdauVar2) ? 524288 : 1048576;
        } else {
            fdauVar2 = fdauVar;
        }
        if (hmlVarC.J((599185 & i5) != 599184, i5 & 1)) {
            ico icoVar = ics.e;
            dar darVarA = dae.p(null, null, 15).a(dae.m(null, 3));
            int i6 = i5 >> 3;
            dhk dhkVarB = dhy.b(dfwVar, "AnimatedVisibility", hmlVarC, ((i5 >> 12) & 112) | (i6 & 14), 0);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = cxz.a;
                hmwVar.af(objS);
            }
            d(dhkVarB, (fdap) objS, icoVar, dapVar2, darVarA, fdauVar2, hmlVarC, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i6 & 458752));
            str2 = "AnimatedVisibility";
            icsVar2 = icoVar;
            darVar2 = darVarA;
        } else {
            hmlVarC.s();
            icsVar2 = icsVar;
            darVar2 = darVar;
            str2 = str;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new cxo(egoVar, dfwVar, icsVar2, dapVar, darVar2, str2, fdauVar, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void j(edp edpVar, dfw dfwVar, ics icsVar, dap dapVar, dar darVar, String str, fdau fdauVar, hml hmlVar, int i) {
        int i2;
        dap dapVar2;
        fdau fdauVar2;
        ics icsVar2;
        dar darVar2;
        String str2;
        int i3 = i & 48;
        hml hmlVarC = hmlVar.c(-1238803325);
        if (i3 == 0) {
            i2 = (true != ((i & 64) == 0 ? hmlVarC.D(dfwVar) : hmlVarC.F(dfwVar)) ? 16 : 32) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            dapVar2 = dapVar;
            i4 |= true != hmlVarC.D(dapVar2) ? 1024 : 2048;
        } else {
            dapVar2 = dapVar;
        }
        int i5 = i4 | 221184;
        if ((1572864 & i) == 0) {
            fdauVar2 = fdauVar;
            i5 |= true != hmlVarC.F(fdauVar2) ? 524288 : 1048576;
        } else {
            fdauVar2 = fdauVar;
        }
        if (hmlVarC.J((599185 & i5) != 599184, i5 & 1)) {
            ico icoVar = ics.e;
            dar darVarA = dae.q(null, null, 15).a(dae.m(null, 3));
            int i6 = i5 >> 3;
            dhk dhkVarB = dhy.b(dfwVar, "AnimatedVisibility", hmlVarC, ((i5 >> 12) & 112) | (i6 & 14), 0);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                objS = cxp.a;
                hmwVar.af(objS);
            }
            d(dhkVarB, (fdap) objS, icoVar, dapVar2, darVarA, fdauVar2, hmlVarC, (i5 & 57344) | (i5 & 896) | 48 | (i5 & 7168) | (i6 & 458752));
            str2 = "AnimatedVisibility";
            icsVar2 = icoVar;
            darVar2 = darVarA;
        } else {
            hmlVarC.s();
            icsVar2 = icsVar;
            darVar2 = darVar;
            str2 = str;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new cxq(edpVar, dfwVar, icsVar2, dapVar, darVar2, str2, fdauVar, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final cze k(dhk dhkVar, fdap fdapVar, Object obj, hml hmlVar) {
        cze czeVar;
        hmlVar.u(-422486137, dhkVar);
        if (dhkVar.t()) {
            hmlVar.v(-212147649);
            ((hmw) hmlVar).ab();
            czeVar = ((Boolean) fdapVar.invoke(obj)).booleanValue() ? cze.b : ((Boolean) fdapVar.invoke(dhkVar.e())).booleanValue() ? cze.c : cze.a;
        } else {
            hmlVar.v(-211873516);
            hmw hmwVar = (hmw) hmlVar;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                hpl hplVar = new hpl(false, hsi.a);
                hmwVar.af(hplVar);
                objS = hplVar;
            }
            hox hoxVar = (hox) objS;
            if (((Boolean) fdapVar.invoke(dhkVar.e())).booleanValue()) {
                hoxVar.b(true);
            }
            czeVar = ((Boolean) fdapVar.invoke(obj)).booleanValue() ? cze.b : ((Boolean) hoxVar.a()).booleanValue() ? cze.c : cze.a;
            hmwVar.ab();
        }
        ((hmw) hmlVar).ab();
        return czeVar;
    }
}
