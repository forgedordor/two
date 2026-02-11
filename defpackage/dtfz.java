package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtfz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final fdat fdatVar, final fdae fdaeVar, ics icsVar, fdat fdatVar2, boolean z, gmi gmiVar, egc egcVar, hml hmlVar, final int i, final int i2) {
        fdat fdatVar3;
        int i3;
        fdae fdaeVar2;
        ics icsVar2;
        int i4;
        fdat fdatVar4;
        int i5;
        boolean z2;
        int i6;
        long jC;
        long jC2;
        long jF;
        int i7;
        gmi gmiVar2;
        long j;
        hml hmlVar2;
        boolean z3;
        egc egcVar2;
        ics icsVar3;
        gmi gmiVar3;
        hml hmlVar3;
        final ics icsVar4;
        final fdat fdatVar5;
        final boolean z4;
        final gmi gmiVar4;
        final egc egcVar3;
        hpx hpxVarL;
        fdatVar.getClass();
        fdaeVar.getClass();
        int i8 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1579613107);
        if (i8 != 0) {
            i3 = i | 6;
            fdatVar3 = fdatVar;
        } else {
            fdatVar3 = fdatVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(fdatVar3) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.F(fdaeVar2) ? 16 : 32;
            }
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    fdatVar4 = fdatVar2;
                    i3 |= true != hmlVarC.F(fdatVar4) ? 1024 : 2048;
                }
                if ((i2 & 16) != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    i3 |= true != hmlVarC.F(null) ? 8192 : 16384;
                }
                i5 = i2 & 32;
                z2 = i5 == 0;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((i & 196608) == 0) {
                    i3 |= true != hmlVarC.E(z) ? 65536 : 131072;
                }
                if ((1572864 & i) == 0) {
                    i3 |= 524288;
                }
                i6 = i3 | 113246208;
                if ((38347923 & i6) == 38347922 && hmlVarC.I()) {
                    hmlVarC.s();
                    gmiVar4 = gmiVar;
                    hmlVar3 = hmlVarC;
                    icsVar4 = icsVar2;
                    fdatVar5 = fdatVar4;
                    egcVar3 = egcVar;
                    z4 = z;
                } else {
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        ics icsVar5 = i9 == 0 ? ics.e : icsVar2;
                        if (i4 != 0) {
                            fdatVar4 = null;
                        }
                        boolean z5 = z | (true ^ z2);
                        egc egcVar4 = dtfw.a;
                        hmlVarC.v(-586504234);
                        jC = dtdu.c(18, hmlVarC);
                        long jC3 = dtdu.c(19, hmlVarC);
                        jC2 = dtdu.c(19, hmlVarC);
                        long jC4 = dtdu.c(18, hmlVarC);
                        jF = ijg.f(ije.d(jC4), ije.c(jC4), ije.b(jC4), 0.38f, ije.f(jC4));
                        i7 = i6;
                        long jC5 = dtdu.c(18, hmlVarC);
                        long jF2 = ijg.f(ije.d(jC5), ije.c(jC5), ije.b(jC5), 0.38f, ije.f(jC5));
                        long jC6 = dtdu.c(18, hmlVarC);
                        long jF3 = ijg.f(ije.d(jC6), ije.c(jC6), ije.b(jC6), 0.38f, ije.f(jC6));
                        egc egcVar5 = gmh.a;
                        gda gdaVarA = glz.a(hmlVarC);
                        gmiVar2 = gdaVarA.Z;
                        if (gmiVar2 != null) {
                            long jF4 = gdd.f(gdaVarA, 18);
                            long jF5 = gdd.f(gdaVarA, 19);
                            long jF6 = gdd.f(gdaVarA, 19);
                            j = jF3;
                            long jF7 = gdd.f(gdaVarA, 18);
                            hmlVar2 = hmlVarC;
                            long jF8 = ijg.f(ije.d(jF7), ije.c(jF7), ije.b(jF7), 0.38f, ije.f(jF7));
                            long jF9 = gdd.f(gdaVarA, 18);
                            long jF10 = ijg.f(ije.d(jF9), ije.c(jF9), ije.b(jF9), 0.38f, ije.f(jF9));
                            long jF11 = gdd.f(gdaVarA, 18);
                            gmiVar2 = new gmi(jF4, jF5, jF6, jF8, jF10, ijg.f(ije.d(jF11), ije.c(jF11), ije.b(jF11), 0.38f, ije.f(jF11)));
                            gdaVarA.Z = gmiVar2;
                        } else {
                            j = jF3;
                            hmlVar2 = hmlVarC;
                        }
                        if (jC == 16) {
                            jC = gmiVar2.a;
                        }
                        long j2 = jC;
                        long j3 = jC3 != 16 ? gmiVar2.b : jC3;
                        if (jC2 == 16) {
                            jC2 = gmiVar2.c;
                        }
                        long j4 = jC2;
                        if (jF == 16) {
                            jF = gmiVar2.d;
                        }
                        gmi gmiVar5 = new gmi(j2, j3, j4, jF, jF2 == 16 ? jF2 : gmiVar2.e, j == 16 ? j : gmiVar2.f);
                        ((hmw) hmlVar2).ab();
                        z3 = z5;
                        egcVar2 = dtfw.a;
                        icsVar3 = icsVar5;
                        gmiVar3 = gmiVar5;
                    } else {
                        hmlVarC.s();
                        gmiVar3 = gmiVar;
                        egcVar2 = egcVar;
                        z3 = z;
                        i7 = i6;
                        hmlVar2 = hmlVarC;
                        icsVar3 = icsVar2;
                    }
                    fdat fdatVar6 = fdatVar4;
                    hmlVar2.l();
                    hmlVar3 = hmlVar2;
                    fym.a(fdatVar3, fdaeVar2, icsVar3, fdatVar6, z3, gmiVar3, egcVar2, hmlVar3, i7 & 264765438);
                    icsVar4 = icsVar3;
                    fdatVar5 = fdatVar6;
                    z4 = z3;
                    gmiVar4 = gmiVar3;
                    egcVar3 = egcVar2;
                }
                hpxVarL = hmlVar3.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dtfy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            fdat fdatVar7 = fdatVar;
                            fdae fdaeVar3 = fdaeVar;
                            ics icsVar6 = icsVar4;
                            fdat fdatVar8 = fdatVar5;
                            boolean z6 = z4;
                            gmi gmiVar6 = gmiVar4;
                            dtfz.a(fdatVar7, fdaeVar3, icsVar6, fdatVar8, z6, gmiVar6, egcVar3, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 3072;
            fdatVar4 = fdatVar2;
            if ((i2 & 16) != 0) {
            }
            i5 = i2 & 32;
            if (i5 == 0) {
            }
            if (i5 != 0) {
            }
            if ((1572864 & i) == 0) {
            }
            i6 = i3 | 113246208;
            if ((38347923 & i6) == 38347922) {
                hmlVarC.t();
                if ((i & 1) != 0) {
                    if (i9 == 0) {
                    }
                    if (i4 != 0) {
                    }
                    boolean z52 = z | (true ^ z2);
                    egc egcVar42 = dtfw.a;
                    hmlVarC.v(-586504234);
                    jC = dtdu.c(18, hmlVarC);
                    long jC32 = dtdu.c(19, hmlVarC);
                    jC2 = dtdu.c(19, hmlVarC);
                    long jC42 = dtdu.c(18, hmlVarC);
                    jF = ijg.f(ije.d(jC42), ije.c(jC42), ije.b(jC42), 0.38f, ije.f(jC42));
                    i7 = i6;
                    long jC52 = dtdu.c(18, hmlVarC);
                    long jF22 = ijg.f(ije.d(jC52), ije.c(jC52), ije.b(jC52), 0.38f, ije.f(jC52));
                    long jC62 = dtdu.c(18, hmlVarC);
                    long jF32 = ijg.f(ije.d(jC62), ije.c(jC62), ije.b(jC62), 0.38f, ije.f(jC62));
                    egc egcVar52 = gmh.a;
                    gda gdaVarA2 = glz.a(hmlVarC);
                    gmiVar2 = gdaVarA2.Z;
                    if (gmiVar2 != null) {
                    }
                    if (jC == 16) {
                    }
                    long j22 = jC;
                    if (jC32 != 16) {
                    }
                    if (jC2 == 16) {
                    }
                    long j42 = jC2;
                    if (jF == 16) {
                    }
                    gmi gmiVar52 = new gmi(j22, j3, j42, jF, jF22 == 16 ? jF22 : gmiVar2.e, j == 16 ? j : gmiVar2.f);
                    ((hmw) hmlVar2).ab();
                    z3 = z52;
                    egcVar2 = dtfw.a;
                    icsVar3 = icsVar5;
                    gmiVar3 = gmiVar52;
                    fdat fdatVar62 = fdatVar4;
                    hmlVar2.l();
                    hmlVar3 = hmlVar2;
                    fym.a(fdatVar3, fdaeVar2, icsVar3, fdatVar62, z3, gmiVar3, egcVar2, hmlVar3, i7 & 264765438);
                    icsVar4 = icsVar3;
                    fdatVar5 = fdatVar62;
                    z4 = z3;
                    gmiVar4 = gmiVar3;
                    egcVar3 = egcVar2;
                }
            }
            hpxVarL = hmlVar3.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        fdatVar4 = fdatVar2;
        if ((i2 & 16) != 0) {
        }
        i5 = i2 & 32;
        if (i5 == 0) {
        }
        if (i5 != 0) {
        }
        if ((1572864 & i) == 0) {
        }
        i6 = i3 | 113246208;
        if ((38347923 & i6) == 38347922) {
        }
        hpxVarL = hmlVar3.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final boolean z, final fdae fdaeVar, ics icsVar, long j, dpn dpnVar, koc kocVar, ikp ikpVar, long j2, float f, final fdau fdauVar, hml hmlVar, final int i, final int i2, final int i3) {
        boolean z2;
        int i4;
        fdae fdaeVar2;
        ics icsVar2;
        int i5;
        long j3;
        dpn dpnVar2;
        int i6;
        koc kocVar2;
        ikp ikpVar2;
        int i7;
        char c;
        int i8;
        int i9;
        int i10;
        int i11;
        ics icsVar3;
        long jFloatToRawIntBits;
        boolean z3;
        dpn dpnVarA;
        ikp ikpVarB;
        ikp ikpVar3;
        long j4;
        int i12;
        float f2;
        koc kocVar3;
        dpn dpnVar3;
        long j5;
        hml hmlVar2;
        final ics icsVar4;
        final long j6;
        final dpn dpnVar4;
        final koc kocVar4;
        final ikp ikpVar4;
        final long j7;
        final float f3;
        hpx hpxVarL;
        fdaeVar.getClass();
        fdauVar.getClass();
        int i13 = i3 & 1;
        hml hmlVarC = hmlVar.c(165254009);
        if (i13 != 0) {
            i4 = i | 6;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 6) == 0) {
                i4 = (true != hmlVarC.E(z2) ? 2 : 4) | i;
            } else {
                i4 = i;
            }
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
        int i14 = i3 & 4;
        if (i14 != 0) {
            i4 |= 384;
        } else {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i4 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else {
                if ((i & 3072) == 0) {
                    j3 = j;
                    i4 |= true != hmlVarC.C(j3) ? 1024 : 2048;
                }
                if ((i & 24576) == 0) {
                    int i15 = 8192;
                    if ((i3 & 16) == 0) {
                        dpnVar2 = dpnVar;
                        if (hmlVarC.D(dpnVar2)) {
                            i15 = 16384;
                        }
                    } else {
                        dpnVar2 = dpnVar;
                    }
                    i4 |= i15;
                } else {
                    dpnVar2 = dpnVar;
                }
                i6 = i3 & 32;
                if (i6 == 0) {
                    if ((196608 & i) == 0) {
                        kocVar2 = kocVar;
                        i4 |= true != hmlVarC.D(kocVar2) ? 65536 : 131072;
                    }
                    if ((1572864 & i) != 0) {
                        int i16 = 524288;
                        if ((i3 & 64) == 0) {
                            ikpVar2 = ikpVar;
                            if (hmlVarC.D(ikpVar2)) {
                                i16 = 1048576;
                            }
                        } else {
                            ikpVar2 = ikpVar;
                        }
                        i4 |= i16;
                    } else {
                        ikpVar2 = ikpVar;
                    }
                    if ((i & 12582912) == 0) {
                        i4 |= 4194304;
                    }
                    i7 = i2 | 6;
                    int i17 = i4;
                    if ((i2 & 48) != 0) {
                        c = ' ';
                        i7 |= true != hmlVarC.F(fdauVar) ? 16 : 32;
                    } else {
                        c = ' ';
                    }
                    i8 = i17 | 905969664;
                    i9 = i8;
                    if ((i8 & 306783379) != 306783378 && (i7 & 19) == 18 && hmlVarC.I()) {
                        hmlVarC.s();
                        long j8 = j3;
                        ikpVar4 = ikpVar2;
                        j6 = j8;
                        f3 = f;
                        hmlVar2 = hmlVarC;
                        icsVar4 = icsVar2;
                        dpnVar4 = dpnVar2;
                        kocVar4 = kocVar2;
                        j7 = j2;
                    } else {
                        i10 = i3 & 64;
                        int i18 = i3 & 16;
                        hmlVarC.t();
                        if ((i & 1) != 0 || hmlVarC.G()) {
                            ics icsVar5 = i14 == 0 ? ics.e : icsVar2;
                            if (i5 == 0) {
                                i11 = i18;
                                icsVar3 = icsVar5;
                                jFloatToRawIntBits = (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << c);
                            } else {
                                i11 = i18;
                                icsVar3 = icsVar5;
                                jFloatToRawIntBits = j3;
                            }
                            if (i11 == 0) {
                                z3 = true;
                                dpnVarA = dpc.a(0, hmlVarC, 0, 1);
                                i9 &= -57345;
                            } else {
                                z3 = true;
                                dpnVarA = dpnVar2;
                            }
                            koc kocVar5 = i6 == 0 ? new koc(z3, false, 14) : kocVar2;
                            if (i10 == 0) {
                                egc egcVar = dtfw.a;
                                hmlVarC.v(-882626297);
                                ikpVarB = dtgs.b(5, hmlVarC);
                                ((hmw) hmlVarC).ab();
                                i9 &= -3670017;
                            } else {
                                ikpVarB = ikpVar2;
                            }
                            egc egcVar2 = dtfw.a;
                            hmlVarC.v(1739591795);
                            long jC = dtdu.c(37, hmlVarC);
                            ((hmw) hmlVarC).ab();
                            ikpVar3 = ikpVarB;
                            j4 = jFloatToRawIntBits;
                            i12 = i9 & (-29360129);
                            f2 = 3.0f;
                            kocVar3 = kocVar5;
                            dpnVar3 = dpnVarA;
                            j5 = jC;
                            icsVar2 = icsVar3;
                        } else {
                            hmlVarC.s();
                            if (i18 != 0) {
                                i9 &= -57345;
                            }
                            if (i10 != 0) {
                                i9 &= -3670017;
                            }
                            i12 = i9 & (-29360129);
                            j5 = j2;
                            f2 = f;
                            ikpVar3 = ikpVar2;
                            j4 = j3;
                            dpnVar3 = dpnVar2;
                            kocVar3 = kocVar2;
                        }
                        hmlVarC.l();
                        int i19 = i7 & 126;
                        hmlVar2 = hmlVarC;
                        ics icsVar6 = icsVar2;
                        fym.b(z2, fdaeVar2, icsVar6, j4, dpnVar3, kocVar3, ikpVar3, j5, f2, fdauVar, hmlVar2, i12 & 2118123518, i19);
                        icsVar4 = icsVar6;
                        j6 = j4;
                        dpnVar4 = dpnVar3;
                        kocVar4 = kocVar3;
                        ikpVar4 = ikpVar3;
                        j7 = j5;
                        f3 = f2;
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: dtfx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) {
                                ((Integer) obj2).intValue();
                                boolean z4 = z;
                                fdae fdaeVar3 = fdaeVar;
                                ics icsVar7 = icsVar4;
                                long j9 = j6;
                                dpn dpnVar5 = dpnVar4;
                                koc kocVar6 = kocVar4;
                                ikp ikpVar5 = ikpVar4;
                                long j10 = j7;
                                float f4 = f3;
                                int i20 = i;
                                dtfz.b(z4, fdaeVar3, icsVar7, j9, dpnVar5, kocVar6, ikpVar5, j10, f4, fdauVar, (hml) obj, hpy.a(i20 | 1), hpy.a(i2), i3);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i4 |= 196608;
                kocVar2 = kocVar;
                if ((1572864 & i) != 0) {
                }
                if ((i & 12582912) == 0) {
                }
                i7 = i2 | 6;
                int i172 = i4;
                if ((i2 & 48) != 0) {
                }
                i8 = i172 | 905969664;
                i9 = i8;
                if ((i8 & 306783379) != 306783378) {
                    i10 = i3 & 64;
                    int i182 = i3 & 16;
                    hmlVarC.t();
                    if ((i & 1) != 0) {
                        if (i14 == 0) {
                        }
                        if (i5 == 0) {
                        }
                        if (i11 == 0) {
                        }
                        if (i6 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        egc egcVar22 = dtfw.a;
                        hmlVarC.v(1739591795);
                        long jC2 = dtdu.c(37, hmlVarC);
                        ((hmw) hmlVarC).ab();
                        ikpVar3 = ikpVarB;
                        j4 = jFloatToRawIntBits;
                        i12 = i9 & (-29360129);
                        f2 = 3.0f;
                        kocVar3 = kocVar5;
                        dpnVar3 = dpnVarA;
                        j5 = jC2;
                        icsVar2 = icsVar3;
                        hmlVarC.l();
                        int i192 = i7 & 126;
                        hmlVar2 = hmlVarC;
                        ics icsVar62 = icsVar2;
                        fym.b(z2, fdaeVar2, icsVar62, j4, dpnVar3, kocVar3, ikpVar3, j5, f2, fdauVar, hmlVar2, i12 & 2118123518, i192);
                        icsVar4 = icsVar62;
                        j6 = j4;
                        dpnVar4 = dpnVar3;
                        kocVar4 = kocVar3;
                        ikpVar4 = ikpVar3;
                        j7 = j5;
                        f3 = f2;
                    }
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                }
            }
            j3 = j;
            if ((i & 24576) == 0) {
            }
            i6 = i3 & 32;
            if (i6 == 0) {
            }
            kocVar2 = kocVar;
            if ((1572864 & i) != 0) {
            }
            if ((i & 12582912) == 0) {
            }
            i7 = i2 | 6;
            int i1722 = i4;
            if ((i2 & 48) != 0) {
            }
            i8 = i1722 | 905969664;
            i9 = i8;
            if ((i8 & 306783379) != 306783378) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
            }
        }
        icsVar2 = icsVar;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        j3 = j;
        if ((i & 24576) == 0) {
        }
        i6 = i3 & 32;
        if (i6 == 0) {
        }
        kocVar2 = kocVar;
        if ((1572864 & i) != 0) {
        }
        if ((i & 12582912) == 0) {
        }
        i7 = i2 | 6;
        int i17222 = i4;
        if ((i2 & 48) != 0) {
        }
        i8 = i17222 | 905969664;
        i9 = i8;
        if ((i8 & 306783379) != 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }
}
