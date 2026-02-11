package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtfr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final fdat fdatVar, ics icsVar, fdat fdatVar2, fdat fdatVar3, fdat fdatVar4, fdat fdatVar5, gku gkuVar, hml hmlVar, final int i, final int i2) {
        fdat fdatVar6;
        int i3;
        ics icsVar2;
        int i4;
        fdat fdatVar7;
        int i5;
        fdat fdatVar8;
        int i6;
        fdat fdatVar9;
        int i7;
        fdat fdatVar10;
        gku gkuVarA;
        int i8;
        int i9;
        int i10;
        gku gkuVar2;
        fdat fdatVar11;
        fdat fdatVar12;
        fdat fdatVar13;
        ics icsVar3;
        hml hmlVar2;
        final ics icsVar4;
        final fdat fdatVar14;
        final fdat fdatVar15;
        final fdat fdatVar16;
        final gku gkuVar3;
        hpx hpxVarL;
        fdatVar.getClass();
        int i11 = i2 & 1;
        hml hmlVarC = hmlVar.c(75850320);
        if (i11 != 0) {
            i3 = i | 6;
            fdatVar6 = fdatVar;
        } else {
            fdatVar6 = fdatVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(fdatVar6) ? 2 : 4) | i;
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
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    fdatVar7 = fdatVar2;
                    i3 |= true != hmlVarC.F(fdatVar7) ? 128 : 256;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        fdatVar8 = fdatVar3;
                        i3 |= true != hmlVarC.F(fdatVar8) ? 1024 : 2048;
                    }
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= 24576;
                    } else {
                        if ((i & 24576) == 0) {
                            fdatVar9 = fdatVar4;
                            i3 |= true != hmlVarC.F(fdatVar9) ? 8192 : 16384;
                        }
                        i7 = i2 & 32;
                        if (i7 == 0) {
                            if ((196608 & i) == 0) {
                                fdatVar10 = fdatVar5;
                                i3 |= true != hmlVarC.F(fdatVar10) ? 65536 : 131072;
                            }
                            if ((1572864 & i) != 0) {
                                int i13 = 524288;
                                if ((i2 & 64) == 0) {
                                    gkuVarA = gkuVar;
                                    if (hmlVarC.D(gkuVarA)) {
                                        i13 = 1048576;
                                    }
                                } else {
                                    gkuVarA = gkuVar;
                                }
                                i3 |= i13;
                            } else {
                                gkuVarA = gkuVar;
                            }
                            i8 = i3 | 113246208;
                            if ((38347923 & i8) == 38347922 || !hmlVarC.I()) {
                                i9 = i2 & 64;
                                hmlVarC.t();
                                if ((i & 1) != 0 || hmlVarC.G()) {
                                    ics icsVar5 = i12 == 0 ? ics.e : icsVar2;
                                    if (i4 != 0) {
                                        fdatVar7 = null;
                                    }
                                    if (i5 != 0) {
                                        fdatVar8 = null;
                                    }
                                    if (i6 != 0) {
                                        fdatVar9 = null;
                                    }
                                    if (i7 != 0) {
                                        fdatVar10 = null;
                                    }
                                    if (i9 == 0) {
                                        i10 = i8 & (-3670017);
                                        gkuVarA = dtfp.a(0L, hmlVarC, 511);
                                    } else {
                                        i10 = i8;
                                    }
                                    gkuVar2 = gkuVarA;
                                    fdatVar11 = fdatVar7;
                                    fdatVar12 = fdatVar9;
                                    fdatVar13 = fdatVar8;
                                    icsVar3 = icsVar5;
                                } else {
                                    hmlVarC.s();
                                    i10 = i9 != 0 ? i8 & (-3670017) : i8;
                                    gkuVar2 = gkuVarA;
                                    fdatVar11 = fdatVar7;
                                    fdatVar12 = fdatVar9;
                                    fdatVar13 = fdatVar8;
                                    icsVar3 = icsVar2;
                                }
                                hmlVarC.l();
                                hmlVar2 = hmlVarC;
                                glg.h(fdatVar6, icsVar3, fdatVar11, fdatVar13, fdatVar12, fdatVar10, gkuVar2, hmlVar2, i10 & 268435454);
                                icsVar4 = icsVar3;
                                fdatVar14 = fdatVar11;
                                fdatVar15 = fdatVar13;
                                fdatVar16 = fdatVar12;
                                gkuVar3 = gkuVar2;
                            } else {
                                hmlVarC.s();
                                hmlVar2 = hmlVarC;
                                gkuVar3 = gkuVarA;
                                icsVar4 = icsVar2;
                                fdatVar14 = fdatVar7;
                                fdatVar15 = fdatVar8;
                                fdatVar16 = fdatVar9;
                            }
                            final fdat fdatVar17 = fdatVar10;
                            hpxVarL = hmlVar2.L();
                            if (hpxVarL == null) {
                                hpxVarL.d = new fdat() { // from class: dtfq
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdat
                                    public final Object a(Object obj, Object obj2) {
                                        ((Integer) obj2).intValue();
                                        fdat fdatVar18 = fdatVar;
                                        ics icsVar6 = icsVar4;
                                        fdat fdatVar19 = fdatVar14;
                                        fdat fdatVar20 = fdatVar15;
                                        fdat fdatVar21 = fdatVar16;
                                        fdat fdatVar22 = fdatVar17;
                                        dtfr.a(fdatVar18, icsVar6, fdatVar19, fdatVar20, fdatVar21, fdatVar22, gkuVar3, (hml) obj, hpy.a(i | 1), i2);
                                        return fctx.a;
                                    }
                                };
                                return;
                            }
                            return;
                        }
                        i3 |= 196608;
                        fdatVar10 = fdatVar5;
                        if ((1572864 & i) != 0) {
                        }
                        i8 = i3 | 113246208;
                        if ((38347923 & i8) == 38347922) {
                            i9 = i2 & 64;
                            hmlVarC.t();
                            if ((i & 1) != 0) {
                                if (i12 == 0) {
                                }
                                if (i4 != 0) {
                                }
                                if (i5 != 0) {
                                }
                                if (i6 != 0) {
                                }
                                if (i7 != 0) {
                                }
                                if (i9 == 0) {
                                }
                                gkuVar2 = gkuVarA;
                                fdatVar11 = fdatVar7;
                                fdatVar12 = fdatVar9;
                                fdatVar13 = fdatVar8;
                                icsVar3 = icsVar5;
                                hmlVarC.l();
                                hmlVar2 = hmlVarC;
                                glg.h(fdatVar6, icsVar3, fdatVar11, fdatVar13, fdatVar12, fdatVar10, gkuVar2, hmlVar2, i10 & 268435454);
                                icsVar4 = icsVar3;
                                fdatVar14 = fdatVar11;
                                fdatVar15 = fdatVar13;
                                fdatVar16 = fdatVar12;
                                gkuVar3 = gkuVar2;
                            }
                        }
                        final fdat fdatVar172 = fdatVar10;
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL == null) {
                        }
                    }
                    fdatVar9 = fdatVar4;
                    i7 = i2 & 32;
                    if (i7 == 0) {
                    }
                    fdatVar10 = fdatVar5;
                    if ((1572864 & i) != 0) {
                    }
                    i8 = i3 | 113246208;
                    if ((38347923 & i8) == 38347922) {
                    }
                    final fdat fdatVar1722 = fdatVar10;
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                    }
                }
                fdatVar8 = fdatVar3;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                fdatVar9 = fdatVar4;
                i7 = i2 & 32;
                if (i7 == 0) {
                }
                fdatVar10 = fdatVar5;
                if ((1572864 & i) != 0) {
                }
                i8 = i3 | 113246208;
                if ((38347923 & i8) == 38347922) {
                }
                final fdat fdatVar17222 = fdatVar10;
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            fdatVar7 = fdatVar2;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            fdatVar8 = fdatVar3;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            fdatVar9 = fdatVar4;
            i7 = i2 & 32;
            if (i7 == 0) {
            }
            fdatVar10 = fdatVar5;
            if ((1572864 & i) != 0) {
            }
            i8 = i3 | 113246208;
            if ((38347923 & i8) == 38347922) {
            }
            final fdat fdatVar172222 = fdatVar10;
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        fdatVar7 = fdatVar2;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        fdatVar8 = fdatVar3;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        fdatVar9 = fdatVar4;
        i7 = i2 & 32;
        if (i7 == 0) {
        }
        fdatVar10 = fdatVar5;
        if ((1572864 & i) != 0) {
        }
        i8 = i3 | 113246208;
        if ((38347923 & i8) == 38347922) {
        }
        final fdat fdatVar1722222 = fdatVar10;
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }
}
