package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkfd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ics icsVar, ics icsVar2, float f, final inz inzVar, final String str, long j, final fdae fdaeVar, hml hmlVar, final int i, final int i2) {
        ics icsVar3;
        int i3;
        ics icsVar4;
        int i4;
        float f2;
        long j2;
        fdae fdaeVar2;
        int i5;
        hmw hmwVar;
        Object objS;
        int iA;
        fdat fdatVar;
        final ics icsVar5;
        final float f3;
        hpx hpxVarL;
        inzVar.getClass();
        int i6 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1902342689);
        if (i6 != 0) {
            i3 = i | 6;
            icsVar3 = icsVar;
        } else if ((i & 6) == 0) {
            icsVar3 = icsVar;
            i3 = (true != hmlVarC.D(icsVar3) ? 2 : 4) | i;
        } else {
            icsVar3 = icsVar;
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar4 = icsVar2;
                i3 |= true != hmlVarC.D(icsVar4) ? 16 : 32;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    f2 = f;
                    i3 |= true != hmlVarC.A(f2) ? 128 : 256;
                }
                if ((i2 & 8) == 0) {
                    if ((i & 3072) == 0) {
                        i3 |= true != hmlVarC.F(inzVar) ? 1024 : 2048;
                    }
                    if ((i2 & 16) == 0) {
                        i3 |= 24576;
                    } else if ((i & 24576) == 0) {
                        i3 |= true != hmlVarC.D(str) ? 8192 : 16384;
                    }
                    if ((196608 & i) != 0) {
                        if ((i2 & 32) == 0) {
                            j2 = j;
                            int i8 = hmlVarC.C(j2) ? 131072 : 65536;
                            i3 |= i8;
                        } else {
                            j2 = j;
                        }
                        i3 |= i8;
                    } else {
                        j2 = j;
                    }
                    if ((1572864 & i) != 0) {
                        fdaeVar2 = fdaeVar;
                        i3 |= true != hmlVarC.F(fdaeVar2) ? 524288 : 1048576;
                    } else {
                        fdaeVar2 = fdaeVar;
                    }
                    if ((599187 & i3) == 599186 || !hmlVarC.I()) {
                        i5 = i2 & 32;
                        hmlVarC.t();
                        if ((i & 1) != 0 || hmlVarC.G()) {
                            ics icsVar6 = i6 == 0 ? ics.e : icsVar3;
                            if (i7 != 0) {
                                icsVar4 = ics.e;
                            }
                            if (i4 != 0) {
                                f2 = 24.0f;
                            }
                            if (i5 != 0) {
                                i3 &= -458753;
                                j2 = ((ije) hmlVarC.e(gea.a)).i;
                            }
                            icsVar3 = icsVar6;
                        } else {
                            hmlVarC.s();
                            if (i5 != 0) {
                                i3 &= -458753;
                            }
                        }
                        float f4 = f2;
                        hmlVarC.l();
                        hmlVarC.v(1504753942);
                        ico icoVar = ics.e;
                        hmlVarC.v(1849434622);
                        hmwVar = (hmw) hmlVarC;
                        objS = hmwVar.S();
                        if (objS == hmk.a) {
                            objS = new ebk();
                            hmwVar.af(objS);
                        }
                        hmwVar.ab();
                        ics icsVarC = dli.c(icoVar, (ebk) objS, grb.a(false, f4, 0L, 4), false, null, null, fdaeVar2, 28);
                        hmwVar.ab();
                        ics icsVarA = icsVarC.a(dihi.a(icsVar3, str, true));
                        ixm ixmVarA = ecz.a(ibw.a, false);
                        iA = dkfa.a(hmg.b(hmlVarC));
                        hxi hxiVarAk = hmwVar.ak();
                        ics icsVarB = icj.b(hmlVarC, icsVarA);
                        fdae fdaeVar3 = jbb.a;
                        hmlVarC.x();
                        if (hmwVar.z) {
                            hmlVarC.z();
                        } else {
                            hmlVarC.j(fdaeVar3);
                        }
                        hsk.b(hmlVarC, ixmVarA, jbb.e);
                        hsk.b(hmlVarC, hxiVarAk, jbb.d);
                        fdatVar = jbb.f;
                        if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                            Integer numValueOf = Integer.valueOf(iA);
                            hmwVar.af(numValueOf);
                            hmlVarC.h(numValueOf, fdatVar);
                        }
                        hsk.b(hmlVarC, icsVarB, jbb.c);
                        dtfn.a(inzVar, null, edf.a.a(icsVar4, ibw.e), j2, hmlVarC, ((i3 >> 9) & 14) | 48 | ((i3 >> 6) & 7168), 0);
                        hmlVarC.n();
                        icsVar5 = icsVar3;
                        f3 = f4;
                    } else {
                        hmlVarC.s();
                        icsVar5 = icsVar3;
                        f3 = f2;
                    }
                    final ics icsVar7 = icsVar4;
                    final long j3 = j2;
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new fdat() { // from class: dkfc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdat
                            public final Object a(Object obj, Object obj2) {
                                ((Integer) obj2).intValue();
                                ics icsVar8 = icsVar5;
                                ics icsVar9 = icsVar7;
                                float f5 = f3;
                                inz inzVar2 = inzVar;
                                String str2 = str;
                                long j4 = j3;
                                dkfd.a(icsVar8, icsVar9, f5, inzVar2, str2, j4, fdaeVar, (hml) obj, hpy.a(i | 1), i2);
                                return fctx.a;
                            }
                        };
                        return;
                    }
                    return;
                }
                i3 |= 3072;
                if ((i2 & 16) == 0) {
                }
                if ((196608 & i) != 0) {
                }
                if ((1572864 & i) != 0) {
                }
                if ((599187 & i3) == 599186) {
                    i5 = i2 & 32;
                    hmlVarC.t();
                    if ((i & 1) != 0) {
                        if (i6 == 0) {
                        }
                        if (i7 != 0) {
                        }
                        if (i4 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        icsVar3 = icsVar6;
                        float f42 = f2;
                        hmlVarC.l();
                        hmlVarC.v(1504753942);
                        ico icoVar2 = ics.e;
                        hmlVarC.v(1849434622);
                        hmwVar = (hmw) hmlVarC;
                        objS = hmwVar.S();
                        if (objS == hmk.a) {
                        }
                        hmwVar.ab();
                        ics icsVarC2 = dli.c(icoVar2, (ebk) objS, grb.a(false, f42, 0L, 4), false, null, null, fdaeVar2, 28);
                        hmwVar.ab();
                        ics icsVarA2 = icsVarC2.a(dihi.a(icsVar3, str, true));
                        ixm ixmVarA2 = ecz.a(ibw.a, false);
                        iA = dkfa.a(hmg.b(hmlVarC));
                        hxi hxiVarAk2 = hmwVar.ak();
                        ics icsVarB2 = icj.b(hmlVarC, icsVarA2);
                        fdae fdaeVar32 = jbb.a;
                        hmlVarC.x();
                        if (hmwVar.z) {
                        }
                        hsk.b(hmlVarC, ixmVarA2, jbb.e);
                        hsk.b(hmlVarC, hxiVarAk2, jbb.d);
                        fdatVar = jbb.f;
                        if (!hmwVar.z) {
                            Integer numValueOf2 = Integer.valueOf(iA);
                            hmwVar.af(numValueOf2);
                            hmlVarC.h(numValueOf2, fdatVar);
                            hsk.b(hmlVarC, icsVarB2, jbb.c);
                            dtfn.a(inzVar, null, edf.a.a(icsVar4, ibw.e), j2, hmlVarC, ((i3 >> 9) & 14) | 48 | ((i3 >> 6) & 7168), 0);
                            hmlVarC.n();
                            icsVar5 = icsVar3;
                            f3 = f42;
                        }
                    }
                }
                final ics icsVar72 = icsVar4;
                final long j32 = j2;
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            f2 = f;
            if ((i2 & 8) == 0) {
            }
            if ((i2 & 16) == 0) {
            }
            if ((196608 & i) != 0) {
            }
            if ((1572864 & i) != 0) {
            }
            if ((599187 & i3) == 599186) {
            }
            final ics icsVar722 = icsVar4;
            final long j322 = j2;
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        icsVar4 = icsVar2;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        f2 = f;
        if ((i2 & 8) == 0) {
        }
        if ((i2 & 16) == 0) {
        }
        if ((196608 & i) != 0) {
        }
        if ((1572864 & i) != 0) {
        }
        if ((599187 & i3) == 599186) {
        }
        final ics icsVar7222 = icsVar4;
        final long j3222 = j2;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final ioi ioiVar, final String str, final ics icsVar, final long j, final fdae fdaeVar, hml hmlVar, final int i) {
        ioi ioiVar2;
        int i2;
        ioiVar.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-232526131);
        if (i3 == 0) {
            ioiVar2 = ioiVar;
            i2 = (true != hmlVarC.D(ioiVar2) ? 2 : 4) | i;
        } else {
            ioiVar2 = ioiVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.C(j) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 8192 : 16384;
        }
        if ((i2 & 9363) == 9362 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            ico icoVar = ics.e;
            ics icsVarD = dihi.d(icsVar.a(dli.e(icoVar, false, null, fdaeVar, 15)), str, new jrw(0), 4);
            ixm ixmVarA = ecz.a(ibw.a, false);
            int iA = dkfa.a(hmg.b(hmlVarC));
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarD);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar2);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            dtfn.b(ioiVar2, null, edf.a.a(icoVar, ibw.e), j, hmlVarC, i2 & 7182, 0);
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkfb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ioi ioiVar3 = ioiVar;
                    String str2 = str;
                    ics icsVar2 = icsVar;
                    long j2 = j;
                    dkfd.b(ioiVar3, str2, icsVar2, j2, fdaeVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
