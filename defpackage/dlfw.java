package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlfw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final String str, ics icsVar, long j, khk khkVar, int i, int i2, final jyq jyqVar, hml hmlVar, final int i3, final int i4) {
        String str2;
        int i5;
        ics icsVar2;
        int i6;
        long j2;
        int i7;
        khk khkVar2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        jyq jyqVar2;
        int i13;
        ics icsVar3;
        final ics icsVar4;
        final long j3;
        final khk khkVar3;
        final int i14;
        final int i15;
        hpx hpxVarL;
        int i16 = i4 & 1;
        hml hmlVarC = hmlVar.c(-1364083288);
        if (i16 != 0) {
            i5 = i3 | 6;
            str2 = str;
        } else {
            str2 = str;
            if ((i3 & 6) == 0) {
                i5 = (true != hmlVarC.D(str2) ? 2 : 4) | i3;
            } else {
                i5 = i3;
            }
        }
        int i17 = i4 & 2;
        if (i17 != 0) {
            i5 |= 48;
        } else {
            if ((i3 & 48) == 0) {
                icsVar2 = icsVar;
                i5 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= 384;
            } else {
                if ((i3 & 384) == 0) {
                    j2 = j;
                    i5 |= true != hmlVarC.C(j2) ? 128 : 256;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    i5 |= 3072;
                } else {
                    if ((i3 & 3072) == 0) {
                        khkVar2 = khkVar;
                        i5 |= true != hmlVarC.D(khkVar2) ? 1024 : 2048;
                    }
                    i8 = i4 & 16;
                    if (i8 != 0) {
                        if ((i3 & 24576) == 0) {
                            i9 = i;
                            i5 |= true != hmlVarC.B(i9) ? 8192 : 16384;
                        }
                        i10 = i4 & 32;
                        if (i10 != 0) {
                            i5 |= 196608;
                            i11 = i2;
                        } else if ((196608 & i3) == 0) {
                            i11 = i2;
                            i5 |= true != hmlVarC.B(i11) ? 65536 : 131072;
                        } else {
                            i11 = i2;
                        }
                        int i18 = i5;
                        if ((i3 & 1572864) == 0) {
                            i12 = i17;
                            jyqVar2 = jyqVar;
                            i13 = i18 | (true != hmlVarC.D(jyqVar2) ? 524288 : 1048576);
                        } else {
                            i12 = i17;
                            jyqVar2 = jyqVar;
                            i13 = i18;
                        }
                        if ((i13 & 599187) == 599186 && hmlVarC.I()) {
                            hmlVarC.s();
                            icsVar4 = icsVar2;
                            j3 = j2;
                            khkVar3 = khkVar2;
                            i14 = i9;
                            i15 = i11;
                        } else {
                            hmlVarC.t();
                            if ((i3 & 1) != 0 || hmlVarC.G()) {
                                ics icsVar5 = i12 == 0 ? ics.e : icsVar2;
                                if (i6 != 0) {
                                    j2 = ije.h;
                                }
                                if (i7 != 0) {
                                    khkVar2 = null;
                                }
                                if (i8 != 0) {
                                    i9 = 1;
                                }
                                if (i10 != 0) {
                                    i11 = Integer.MAX_VALUE;
                                }
                                icsVar3 = icsVar5;
                            } else {
                                hmlVarC.s();
                                icsVar3 = icsVar2;
                            }
                            int i19 = i9;
                            int i20 = i11;
                            long j4 = j2;
                            khk khkVar4 = khkVar2;
                            hmlVarC.l();
                            hpt hptVar = jmh.e;
                            hnj.a(hptVar.c(new kip(((kio) hmlVarC.e(hptVar)).ed())), hxe.d(-1187032856, new dlfv(str2, icsVar3, j4, khkVar4, i19, i20, jyqVar2), hmlVarC), hmlVarC, 56);
                            icsVar4 = icsVar3;
                            j3 = j4;
                            khkVar3 = khkVar4;
                            i14 = i19;
                            i15 = i20;
                        }
                        hpxVarL = hmlVarC.L();
                        if (hpxVarL != null) {
                            hpxVarL.d = new fdat() { // from class: dlfu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdat
                                public final Object a(Object obj, Object obj2) {
                                    ((Integer) obj2).intValue();
                                    String str3 = str;
                                    ics icsVar6 = icsVar4;
                                    long j5 = j3;
                                    khk khkVar5 = khkVar3;
                                    int i21 = i14;
                                    int i22 = i15;
                                    dlfw.a(str3, icsVar6, j5, khkVar5, i21, i22, jyqVar, (hml) obj, hpy.a(i3 | 1), i4);
                                    return fctx.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i5 |= 24576;
                    i9 = i;
                    i10 = i4 & 32;
                    if (i10 != 0) {
                    }
                    int i182 = i5;
                    if ((i3 & 1572864) == 0) {
                    }
                    if ((i13 & 599187) == 599186) {
                        hmlVarC.t();
                        if ((i3 & 1) != 0) {
                            if (i12 == 0) {
                            }
                            if (i6 != 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i10 != 0) {
                            }
                            icsVar3 = icsVar5;
                            int i192 = i9;
                            int i202 = i11;
                            long j42 = j2;
                            khk khkVar42 = khkVar2;
                            hmlVarC.l();
                            hpt hptVar2 = jmh.e;
                            hnj.a(hptVar2.c(new kip(((kio) hmlVarC.e(hptVar2)).ed())), hxe.d(-1187032856, new dlfv(str2, icsVar3, j42, khkVar42, i192, i202, jyqVar2), hmlVarC), hmlVarC, 56);
                            icsVar4 = icsVar3;
                            j3 = j42;
                            khkVar3 = khkVar42;
                            i14 = i192;
                            i15 = i202;
                        }
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL != null) {
                    }
                }
                khkVar2 = khkVar;
                i8 = i4 & 16;
                if (i8 != 0) {
                }
                i9 = i;
                i10 = i4 & 32;
                if (i10 != 0) {
                }
                int i1822 = i5;
                if ((i3 & 1572864) == 0) {
                }
                if ((i13 & 599187) == 599186) {
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                }
            }
            j2 = j;
            i7 = i4 & 8;
            if (i7 != 0) {
            }
            khkVar2 = khkVar;
            i8 = i4 & 16;
            if (i8 != 0) {
            }
            i9 = i;
            i10 = i4 & 32;
            if (i10 != 0) {
            }
            int i18222 = i5;
            if ((i3 & 1572864) == 0) {
            }
            if ((i13 & 599187) == 599186) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        j2 = j;
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        khkVar2 = khkVar;
        i8 = i4 & 16;
        if (i8 != 0) {
        }
        i9 = i;
        i10 = i4 & 32;
        if (i10 != 0) {
        }
        int i182222 = i5;
        if ((i3 & 1572864) == 0) {
        }
        if ((i13 & 599187) == 599186) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }
}
