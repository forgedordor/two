package defpackage;

import android.graphics.Point;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkew {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dkez dkezVar, ics icsVar, eve eveVar, final boolean z, final fdav fdavVar, hml hmlVar, final int i, final int i2) {
        dkez dkezVar2;
        int i3;
        ics icsVar2;
        ics icsVar3;
        ico icoVar;
        int iA;
        hmw hmwVar;
        fdat fdatVar;
        fdat fdatVar2;
        fdat fdatVar3;
        int i4;
        fdat fdatVar4;
        edf edfVar;
        Integer numI;
        edf edfVar2;
        int iA2;
        Integer numI2;
        Object objF;
        Point pointA;
        dlhy dlhyVarG;
        final ics icsVar4;
        hpx hpxVarL;
        final eve eveVar2 = eveVar;
        fdavVar.getClass();
        hml hmlVarC = hmlVar.c(1024496833);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
            dkezVar2 = dkezVar;
        } else if ((i & 6) == 0) {
            dkezVar2 = dkezVar;
            i3 = (true != hmlVarC.D(dkezVar2) ? 2 : 4) | i;
        } else {
            dkezVar2 = dkezVar;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i & 384) == 0) {
                i3 |= true != hmlVarC.D(eveVar2) ? 128 : 256;
            }
            if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.E(z) ? 1024 : 2048;
            }
            if ((i & 24576) == 0) {
                i3 |= true != hmlVarC.F(fdavVar) ? 8192 : 16384;
            }
            if ((i3 & 9363) == 9362 || !hmlVarC.I()) {
                int i6 = i3 >> 6;
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    if (i5 == 0) {
                        icsVar3 = ics.e;
                    }
                    hmlVarC.l();
                    icoVar = ics.e;
                    ics icsVarA = iex.a(icoVar, dkezVar2.g() != null ? dkgo.a(eveVar2) : eveVar2);
                    if (z) {
                        icsVarA = cyi.b(icsVarA);
                    }
                    ixm ixmVarA = ecz.a(ibw.a, false);
                    iA = dkes.a(hmg.b(hmlVarC));
                    hmwVar = (hmw) hmlVarC;
                    hxi hxiVarAk = hmwVar.ak();
                    ics icsVarB = icj.b(hmlVarC, icsVarA);
                    fdae fdaeVar = jbb.a;
                    hmlVarC.x();
                    if (hmwVar.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    fdatVar = jbb.e;
                    hsk.b(hmlVarC, ixmVarA, fdatVar);
                    fdatVar2 = jbb.d;
                    hsk.b(hmlVarC, hxiVarAk, fdatVar2);
                    fdatVar3 = jbb.f;
                    if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                        Integer numValueOf = Integer.valueOf(iA);
                        hmwVar.af(numValueOf);
                        hmlVarC.h(numValueOf, fdatVar3);
                    }
                    i4 = i6 & 896;
                    fdatVar4 = jbb.c;
                    hsk.b(hmlVarC, icsVarB, fdatVar4);
                    edfVar = edf.a;
                    efm.b(icoVar, 1);
                    numI = dkezVar.i();
                    Integer numH = dkezVar.h();
                    if (numI != null || numH == null || numI.intValue() <= 0 || numH.intValue() <= 0) {
                        edfVar2 = edfVar;
                        hmlVarC.v(-1771370174);
                        ics icsVarB2 = efm.b(icoVar, 1);
                        ixm ixmVarA2 = edl.a(ecr.c, ibw.j, hmlVarC, 0);
                        iA2 = dkes.a(hmg.b(hmlVarC));
                        hxi hxiVarAk2 = hmwVar.ak();
                        ics icsVarB3 = icj.b(hmlVarC, icsVarB2);
                        hmlVarC.x();
                        if (hmwVar.z) {
                            hmlVarC.z();
                        } else {
                            hmlVarC.j(fdaeVar);
                        }
                        hsk.b(hmlVarC, ixmVarA2, fdatVar);
                        hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
                        if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                            Integer numValueOf2 = Integer.valueOf(iA2);
                            hmwVar.af(numValueOf2);
                            hmlVarC.h(numValueOf2, fdatVar3);
                        }
                        hsk.b(hmlVarC, icsVarB3, fdatVar4);
                        numI2 = dkezVar.i();
                        Integer numH2 = dkezVar.h();
                        if (numI2 != null || numH2 == null || numI2.intValue() <= 0 || numH2.intValue() <= 0) {
                            hmlVarC.v(-1410558452);
                            objF = egq.f(egq.o(icsVar3, dkkg.c(0.0f, dkezVar.f().a, false, hmlVarC, 5)), 140.0f, dkkg.b(dkezVar.f().e));
                            hmwVar.ab();
                            pointA = null;
                        } else {
                            hmlVarC.v(-1411428498);
                            kio kioVar = (kio) hmlVarC.e(jmh.e);
                            pointA = dkex.a(numI2, numH2, kioVar.ep(dkkg.c(0.0f, dkezVar.f().a, false, hmlVarC, 5)), kioVar.ep(dkkg.b(dkezVar.f().e)), kioVar.ep(140.0f), dkezVar.j(), dkezVar.f().b);
                            objF = egq.e(egq.o(icsVar3, Math.max(kioVar.el(pointA.x), 140.0f)), Math.max(kioVar.el(pointA.y), 140.0f));
                            hmwVar.ab();
                        }
                        fdavVar.a(pointA, objF, hmlVarC, Integer.valueOf(i4));
                        dlhyVarG = dkezVar.g();
                        hmlVarC.v(-461125931);
                        if (dlhyVarG != null) {
                            if (dkezVar.f().d && dlhyVarG.g()) {
                                hmlVarC.v(2125216795);
                                djow.b((djpa) dlhyVarG, egq.d(icoVar, 1.0f), dkgo.b(eveVar), hmlVarC, 48, 0);
                                hmwVar.ab();
                            } else {
                                hmlVarC.v(2125411165);
                                dlhh.b((dlhm) dlhyVarG, egq.d(icoVar, 1.0f), dkgo.b(eveVar), null, hmlVarC, 48, 8);
                                hmlVarC = hmlVarC;
                                hmwVar.ab();
                            }
                        }
                        hmwVar.ab();
                        hmlVarC.n();
                        hmwVar.ab();
                    } else {
                        hmlVarC.v(-1773024644);
                        hmlVarC.v(1466825778);
                        kio kioVar2 = (kio) hmlVarC.e(jmh.e);
                        edfVar2 = edfVar;
                        Point pointA2 = dkex.a(numI, numH, kioVar2.ep(dkkg.c(0.0f, dkezVar.f().a, false, hmlVarC, 5)), kioVar2.ep(dkkg.b(dkezVar.f().e)), kioVar2.ep(140.0f), dkezVar.j(), dkezVar.f().b);
                        float fMax = Math.max(kioVar2.el(pointA2.x), 140.0f);
                        Object objE = egq.e(egq.o(icsVar3, fMax), Math.max(kioVar2.el(pointA2.y), 140.0f));
                        ics icsVarJ = egq.j(icoVar, fMax);
                        hmwVar.ab();
                        ixm ixmVarA3 = edl.a(ecr.c, ibw.j, hmlVarC, 0);
                        int iA3 = dkes.a(hmg.b(hmlVarC));
                        hxi hxiVarAk3 = hmwVar.ak();
                        ics icsVarB4 = icj.b(hmlVarC, icsVarJ);
                        hmlVarC.x();
                        if (hmwVar.z) {
                            hmlVarC.j(fdaeVar);
                        } else {
                            hmlVarC.z();
                        }
                        hsk.b(hmlVarC, ixmVarA3, fdatVar);
                        hsk.b(hmlVarC, hxiVarAk3, fdatVar2);
                        if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA3))) {
                            Integer numValueOf3 = Integer.valueOf(iA3);
                            hmwVar.af(numValueOf3);
                            hmlVarC.h(numValueOf3, fdatVar3);
                        }
                        hsk.b(hmlVarC, icsVarB4, fdatVar4);
                        fdavVar.a(pointA2, objE, hmlVarC, Integer.valueOf(i4));
                        dlhy dlhyVarG2 = dkezVar.g();
                        hmlVarC.v(238122220);
                        if (dlhyVarG2 != null) {
                            if (dkezVar.f().d) {
                                hmlVarC.v(392512754);
                                if (dlhyVarG2 instanceof djpa) {
                                    hmlVarC.v(392546172);
                                    djow.b((djpa) dlhyVarG2, egq.d(icoVar, 1.0f), dkgo.b(eveVar), hmlVarC, 48, 0);
                                    hmwVar.ab();
                                } else {
                                    if (!(dlhyVarG2 instanceof dlhm)) {
                                        hmlVarC.v(392814136);
                                        hmwVar.ab();
                                        throw new IllegalArgumentException("Unsupported caption type");
                                    }
                                    hmlVarC.v(392694941);
                                    dlhh.b((dlhm) dlhyVarG2, egq.d(icoVar, 1.0f), dkgo.b(eveVar), null, hmlVarC, 48, 8);
                                    hmlVarC = hmlVarC;
                                    hmwVar.ab();
                                }
                                hmwVar.ab();
                            } else {
                                hmlVarC.v(392922388);
                                dlhh.b((dlhm) dlhyVarG2, egq.d(icoVar, 1.0f), dkgo.b(eveVar), null, hmlVarC, 48, 8);
                                hmlVarC = hmlVarC;
                                hmwVar.ab();
                            }
                        }
                        hmwVar.ab();
                        hmlVarC.n();
                        hmwVar.ab();
                    }
                    eveVar2 = eveVar;
                    b(edfVar2, dkezVar.d(), iex.a(icsVar3, eveVar2), hmlVarC, 6, 0);
                    hmlVarC.n();
                    icsVar4 = icsVar3;
                } else {
                    hmlVarC.s();
                }
                icsVar3 = icsVar2;
                hmlVarC.l();
                icoVar = ics.e;
                ics icsVarA2 = iex.a(icoVar, dkezVar2.g() != null ? dkgo.a(eveVar2) : eveVar2);
                if (z) {
                }
                ixm ixmVarA4 = ecz.a(ibw.a, false);
                iA = dkes.a(hmg.b(hmlVarC));
                hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk4 = hmwVar.ak();
                ics icsVarB5 = icj.b(hmlVarC, icsVarA2);
                fdae fdaeVar2 = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                }
                fdatVar = jbb.e;
                hsk.b(hmlVarC, ixmVarA4, fdatVar);
                fdatVar2 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk4, fdatVar2);
                fdatVar3 = jbb.f;
                if (hmwVar.z) {
                    Integer numValueOf4 = Integer.valueOf(iA);
                    hmwVar.af(numValueOf4);
                    hmlVarC.h(numValueOf4, fdatVar3);
                    i4 = i6 & 896;
                    fdatVar4 = jbb.c;
                    hsk.b(hmlVarC, icsVarB5, fdatVar4);
                    edfVar = edf.a;
                    efm.b(icoVar, 1);
                    numI = dkezVar.i();
                    Integer numH3 = dkezVar.h();
                    if (numI != null) {
                        edfVar2 = edfVar;
                        hmlVarC.v(-1771370174);
                        ics icsVarB22 = efm.b(icoVar, 1);
                        ixm ixmVarA22 = edl.a(ecr.c, ibw.j, hmlVarC, 0);
                        iA2 = dkes.a(hmg.b(hmlVarC));
                        hxi hxiVarAk22 = hmwVar.ak();
                        ics icsVarB32 = icj.b(hmlVarC, icsVarB22);
                        hmlVarC.x();
                        if (hmwVar.z) {
                        }
                        hsk.b(hmlVarC, ixmVarA22, fdatVar);
                        hsk.b(hmlVarC, hxiVarAk22, fdatVar2);
                        if (!hmwVar.z) {
                            Integer numValueOf22 = Integer.valueOf(iA2);
                            hmwVar.af(numValueOf22);
                            hmlVarC.h(numValueOf22, fdatVar3);
                            hsk.b(hmlVarC, icsVarB32, fdatVar4);
                            numI2 = dkezVar.i();
                            Integer numH22 = dkezVar.h();
                            if (numI2 != null) {
                                hmlVarC.v(-1410558452);
                                objF = egq.f(egq.o(icsVar3, dkkg.c(0.0f, dkezVar.f().a, false, hmlVarC, 5)), 140.0f, dkkg.b(dkezVar.f().e));
                                hmwVar.ab();
                                pointA = null;
                                fdavVar.a(pointA, objF, hmlVarC, Integer.valueOf(i4));
                                dlhyVarG = dkezVar.g();
                                hmlVarC.v(-461125931);
                                if (dlhyVarG != null) {
                                }
                                hmwVar.ab();
                                hmlVarC.n();
                                hmwVar.ab();
                                eveVar2 = eveVar;
                                b(edfVar2, dkezVar.d(), iex.a(icsVar3, eveVar2), hmlVarC, 6, 0);
                                hmlVarC.n();
                                icsVar4 = icsVar3;
                            }
                        }
                    }
                }
            } else {
                hmlVarC.s();
                icsVar4 = icsVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dkev
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        dkez dkezVar3 = dkezVar;
                        ics icsVar5 = icsVar4;
                        eve eveVar3 = eveVar2;
                        boolean z2 = z;
                        dkew.a(dkezVar3, icsVar5, eveVar3, z2, fdavVar, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if ((i3 & 9363) == 9362) {
            int i62 = i3 >> 6;
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i5 == 0) {
                    icsVar3 = icsVar2;
                }
                hmlVarC.l();
                icoVar = ics.e;
                ics icsVarA22 = iex.a(icoVar, dkezVar2.g() != null ? dkgo.a(eveVar2) : eveVar2);
                if (z) {
                }
                ixm ixmVarA42 = ecz.a(ibw.a, false);
                iA = dkes.a(hmg.b(hmlVarC));
                hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk42 = hmwVar.ak();
                ics icsVarB52 = icj.b(hmlVarC, icsVarA22);
                fdae fdaeVar22 = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                }
                fdatVar = jbb.e;
                hsk.b(hmlVarC, ixmVarA42, fdatVar);
                fdatVar2 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk42, fdatVar2);
                fdatVar3 = jbb.f;
                if (hmwVar.z) {
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final ede edeVar, final boolean z, ics icsVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ije ijeVar;
        final ics icsVar2;
        int i4 = i & 6;
        hml hmlVarC = hmlVar.c(-1627311014);
        if (i4 == 0) {
            i3 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 1) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 128 : 256;
        }
        if ((i3 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            icsVar2 = icsVar;
        } else {
            if (i5 != 0) {
                icsVar = ics.e;
            }
            final ics icsVar3 = icsVar;
            hmlVarC.v(-1201247307);
            if (z) {
                long j = glz.a(hmlVarC).a;
                ijeVar = new ije(ijg.f(ije.d(j), ije.c(j), ije.b(j), 0.5f, ije.f(j)));
            } else {
                ijeVar = null;
            }
            ((hmw) hmlVarC).ab();
            if (ijeVar == null) {
                hpx hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dket
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            ede edeVar2 = edeVar;
                            boolean z2 = z;
                            dkew.b(edeVar2, z2, icsVar3, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            ecz.b(dkl.a(edeVar.b(icsVar3), ijeVar.i, ikj.a), hmlVarC, 0);
            icsVar2 = icsVar3;
        }
        hpx hpxVarL2 = hmlVarC.L();
        if (hpxVarL2 != null) {
            hpxVarL2.d = new fdat() { // from class: dkeu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ede edeVar2 = edeVar;
                    boolean z2 = z;
                    dkew.b(edeVar2, z2, icsVar2, (hml) obj, hpy.a(i | 1), i2);
                    return fctx.a;
                }
            };
        }
    }
}
