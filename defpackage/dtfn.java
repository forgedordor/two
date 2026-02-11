package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtfn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final inz inzVar, final String str, ics icsVar, long j, hml hmlVar, final int i, final int i2) {
        int i3;
        String str2;
        final ics icsVar2;
        long j2;
        int i4;
        long j3;
        ics icsVar3;
        final long j4;
        hpx hpxVarL;
        inzVar.getClass();
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1924880865);
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.F(inzVar) ? 2 : 4) | i;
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
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i7 = 1024;
                j2 = j;
                if ((i2 & 8) == 0 && hmlVarC.C(j2)) {
                    i7 = 2048;
                }
                i3 |= i7;
            } else {
                j2 = j;
            }
            if ((i3 & 1171) == 1170 || !hmlVarC.I()) {
                i4 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    ics icsVar4 = i6 == 0 ? ics.e : icsVar2;
                    if (i4 == 0) {
                        i3 &= -7169;
                        icsVar3 = icsVar4;
                        j3 = ((ije) hmlVarC.e(gea.a)).i;
                    } else {
                        j3 = j2;
                        icsVar3 = icsVar4;
                    }
                } else {
                    hmlVarC.s();
                    if (i4 != 0) {
                        i3 &= -7169;
                    }
                    j3 = j2;
                    icsVar3 = icsVar2;
                }
                hmlVarC.l();
                gkd.a(inzVar, str2, icsVar3, j3, hmlVarC, i3 & 8190, 0);
                icsVar2 = icsVar3;
                j4 = j3;
            } else {
                hmlVarC.s();
                j4 = j2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dtfl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        inz inzVar2 = inzVar;
                        String str3 = str;
                        ics icsVar5 = icsVar2;
                        dtfn.a(inzVar2, str3, icsVar5, j4, (hml) obj, hpy.a(i | 1), i2);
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
        if ((i3 & 1171) == 1170) {
            i4 = i2 & 8;
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i6 == 0) {
                }
                if (i4 == 0) {
                }
                hmlVarC.l();
                gkd.a(inzVar, str2, icsVar3, j3, hmlVarC, i3 & 8190, 0);
                icsVar2 = icsVar3;
                j4 = j3;
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final ioi ioiVar, final String str, ics icsVar, long j, hml hmlVar, final int i, final int i2) {
        int i3;
        String str2;
        final ics icsVar2;
        long j2;
        int i4;
        long j3;
        ics icsVar3;
        final long j4;
        hpx hpxVarL;
        ioiVar.getClass();
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1881395758);
        if (i5 != 0) {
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
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            if ((i & 3072) != 0) {
                int i7 = 1024;
                j2 = j;
                if ((i2 & 8) == 0 && hmlVarC.C(j2)) {
                    i7 = 2048;
                }
                i3 |= i7;
            } else {
                j2 = j;
            }
            if ((i3 & 1171) == 1170 || !hmlVarC.I()) {
                i4 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    ics icsVar4 = i6 == 0 ? ics.e : icsVar2;
                    if (i4 == 0) {
                        i3 &= -7169;
                        icsVar3 = icsVar4;
                        j3 = ((ije) hmlVarC.e(gea.a)).i;
                    } else {
                        j3 = j2;
                        icsVar3 = icsVar4;
                    }
                } else {
                    hmlVarC.s();
                    if (i4 != 0) {
                        i3 &= -7169;
                    }
                    j3 = j2;
                    icsVar3 = icsVar2;
                }
                hmlVarC.l();
                gkd.b(ioiVar, str2, icsVar3, j3, hmlVarC, i3 & 8190, 0);
                icsVar2 = icsVar3;
                j4 = j3;
            } else {
                hmlVarC.s();
                j4 = j2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dtfm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        ioi ioiVar2 = ioiVar;
                        String str3 = str;
                        ics icsVar5 = icsVar2;
                        dtfn.b(ioiVar2, str3, icsVar5, j4, (hml) obj, hpy.a(i | 1), i2);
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
        if ((i3 & 1171) == 1170) {
            i4 = i2 & 8;
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i6 == 0) {
                }
                if (i4 == 0) {
                }
                hmlVarC.l();
                gkd.b(ioiVar, str2, icsVar3, j3, hmlVarC, i3 & 8190, 0);
                icsVar2 = icsVar3;
                j4 = j3;
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
