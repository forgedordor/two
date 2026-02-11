package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gkd {
    public static final /* synthetic */ int a = 0;
    private static final ics b = egq.k(ics.e, 24.0f);

    /* JADX DEBUG: Class process forced to load method for inline: iff.a(ics, inz, iby, iva, float, ijf, int):ics */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final inz inzVar, final String str, ics icsVar, long j, hml hmlVar, final int i, final int i2) {
        inz inzVar2;
        int i3;
        ics icsVar2;
        long j2;
        final ics icsVar3;
        final long j3;
        hpx hpxVarL;
        ics icsVar4;
        long j4;
        hmw hmwVar;
        Object objS;
        ics icsVarC;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(-2142239481);
        boolean z = true;
        if (i4 != 0) {
            i3 = i | 6;
            inzVar2 = inzVar;
        } else {
            inzVar2 = inzVar;
            if ((i & 6) == 0) {
                i3 = (true != hmlVarC.F(inzVar2) ? 2 : 4) | i;
            } else {
                i3 = i;
            }
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i6 = 1024;
                if ((i2 & 8) == 0) {
                    j2 = j;
                    if (hmlVarC.C(j2)) {
                        i6 = 2048;
                    }
                } else {
                    j2 = j;
                }
                i3 |= i6;
            } else {
                j2 = j;
            }
            if (hmlVarC.J((i3 & 1171) == 1170, i3 & 1)) {
                hmlVarC.s();
                icsVar3 = icsVar2;
                j3 = j2;
            } else {
                int i7 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) == 0 || hmlVarC.G()) {
                    icsVar4 = i5 != 0 ? ics.e : icsVar2;
                    if (i7 != 0) {
                        i3 &= -7169;
                        j4 = ((ije) hmlVarC.e(gea.a)).i;
                    }
                    hmlVarC.l();
                    if ((((i3 & 7168) ^ 3072) > 2048 || !hmlVarC.C(j4)) && (i3 & 3072) != 2048) {
                        z = false;
                    }
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    if (z || objS == hmk.a) {
                        objS = !fcts.a(j4, ije.h) ? null : new iit(j4, 5);
                        hmwVar.af(objS);
                    }
                    ijf ijfVar = (ijf) objS;
                    if (str == null) {
                        hmlVarC.v(-536991971);
                        int i8 = i3 & 112;
                        ico icoVar = ics.e;
                        Object objS2 = hmwVar.S();
                        if (i8 == 32 || objS2 == hmk.a) {
                            objS2 = new fdap() { // from class: gkb
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    jto jtoVar = (jto) obj;
                                    int i9 = gkd.a;
                                    jtk.k(jtoVar, str);
                                    jtk.q(jtoVar, 5);
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(objS2);
                        }
                        icsVarC = jsh.c(icoVar, false, (fdap) objS2);
                        hmwVar.ab();
                    } else {
                        hmlVarC.v(-536833189);
                        hmwVar.ab();
                        icsVarC = ics.e;
                    }
                    if (ihz.f(inzVar2.a(), 9205357640488583168L)) {
                        long jA = inzVar2.a();
                        ics icsVar5 = (Float.isInfinite(Float.intBitsToFloat((int) (jA >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jA & 4294967295L)))) ? b : ics.e;
                        ecz.b(iff.a(icsVar4.a(icsVar5), inzVar2, null, iuz.b, 0.0f, ijfVar, 22).a(icsVarC), hmlVarC, 0);
                        icsVar3 = icsVar4;
                        j3 = j4;
                    }
                } else {
                    hmlVarC.s();
                    if (i7 != 0) {
                        i3 &= -7169;
                    }
                    icsVar4 = icsVar2;
                }
                j4 = j2;
                hmlVarC.l();
                if (((i3 & 7168) ^ 3072) > 2048) {
                    z = false;
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    if (z) {
                        objS = !fcts.a(j4, ije.h) ? null : new iit(j4, 5);
                        hmwVar.af(objS);
                        ijf ijfVar2 = (ijf) objS;
                        if (str == null) {
                        }
                        if (ihz.f(inzVar2.a(), 9205357640488583168L)) {
                        }
                    }
                } else {
                    z = false;
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    if (z) {
                    }
                }
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: gkc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        hml hmlVar2 = (hml) obj;
                        ((Integer) obj2).intValue();
                        inz inzVar3 = inzVar;
                        String str2 = str;
                        int i9 = i;
                        gkd.a(inzVar3, str2, icsVar3, j3, hmlVar2, hpy.a(i9 | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 384;
        icsVar2 = icsVar;
        if ((i & 3072) != 0) {
        }
        if (hmlVarC.J((i3 & 1171) == 1170, i3 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final ioi ioiVar, final String str, ics icsVar, long j, hml hmlVar, final int i, final int i2) {
        int i3;
        String str2;
        final ics icsVar2;
        long j2;
        final long j3;
        hpx hpxVarL;
        long j4;
        ics icsVar3;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(-126890956);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(ioiVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            str2 = str;
        } else {
            str2 = str;
            if ((i & 48) == 0) {
                i3 |= true != hmlVarC.D(str2) ? 16 : 32;
            }
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i6 = 1024;
                if ((i2 & 8) == 0) {
                    j2 = j;
                    if (hmlVarC.C(j2)) {
                        i6 = 2048;
                    }
                } else {
                    j2 = j;
                }
                i3 |= i6;
            } else {
                j2 = j;
            }
            if (hmlVarC.J((i3 & 1171) != 1170, i3 & 1)) {
                hmlVarC.s();
                j3 = j2;
            } else {
                int i7 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) == 0 || hmlVarC.G()) {
                    ics icsVar4 = i5 != 0 ? ics.e : icsVar2;
                    if (i7 != 0) {
                        i3 &= -7169;
                        icsVar3 = icsVar4;
                        j4 = ((ije) hmlVarC.e(gea.a)).i;
                    } else {
                        j4 = j2;
                        icsVar3 = icsVar4;
                    }
                } else {
                    hmlVarC.s();
                    if (i7 != 0) {
                        i3 &= -7169;
                    }
                    j4 = j2;
                    icsVar3 = icsVar2;
                }
                hmlVarC.l();
                a(ipv.b(ioiVar, hmlVarC), str2, icsVar3, j4, hmlVarC, (i3 & 112) | 8 | (i3 & 896) | (i3 & 7168), 0);
                icsVar2 = icsVar3;
                j3 = j4;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: gka
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        hml hmlVar2 = (hml) obj;
                        ((Integer) obj2).intValue();
                        ioi ioiVar2 = ioiVar;
                        String str3 = str;
                        int i8 = i;
                        gkd.b(ioiVar2, str3, icsVar2, j3, hmlVar2, hpy.a(i8 | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 384;
        icsVar2 = icsVar;
        if ((i & 3072) != 0) {
        }
        if (hmlVarC.J((i3 & 1171) != 1170, i3 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
