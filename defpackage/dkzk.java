package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkzk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x032a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(dkzl dkzlVar, final float f, final float f2, eve eveVar, hml hmlVar, final int i) {
        int i2;
        ics icsVarA;
        ics icsVarC;
        ics icsVarA2;
        boolean zBooleanValue;
        long j;
        evf evfVar;
        ico icoVar;
        long j2;
        float f3;
        fdat fdatVar;
        fdat fdatVar2;
        fdae fdaeVar;
        eve eveVarD;
        evf evfVar2;
        float f4;
        int iA;
        boolean z;
        final dkzl dkzlVar2 = dkzlVar;
        final eve eveVar2 = eveVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-926257302);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkzlVar2) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.A(f) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.A(f2) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(eveVar2) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            fdae fdaeVar2 = dkzlVar2.b;
            hmlVarC.v(-1075026618);
            ico icoVar2 = ics.e;
            if (fdaeVar2 != null) {
                hmlVarC.v(5004770);
                boolean zD = hmlVarC.D(fdaeVar2);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (zD || objS == hmk.a) {
                    objS = new dkzj(fdaeVar2);
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                icsVarA = itf.a(icoVar2, fdaeVar2, (PointerInputEventHandler) objS);
            } else {
                icsVarA = icoVar2;
            }
            hmw hmwVar2 = (hmw) hmlVarC;
            hmwVar2.ab();
            ixm ixmVarA = ecz.a(ibw.a, false);
            int iA2 = dkzg.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar2.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA);
            fdae fdaeVar3 = jbb.a;
            hmlVarC.x();
            if (hmwVar2.z) {
                hmlVarC.j(fdaeVar3);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar3 = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar3);
            fdat fdatVar4 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar4);
            fdat fdatVar5 = jbb.f;
            if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA2))) {
                Integer numValueOf = Integer.valueOf(iA2);
                hmwVar2.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar5);
            }
            fdat fdatVar6 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar6);
            edf edfVar = edf.a;
            ics icsVarY = egq.y(egq.d(egq.p(icoVar2, f, f2), 1.0f));
            hmlVarC.v(-637261407);
            hmlVarC.v(-637261273);
            boolean zBooleanValue2 = ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue();
            hmwVar2.ab();
            if (zBooleanValue2) {
                hmlVarC.v(1719776048);
                icsVarA2 = dkl.a(icoVar2, glz.a(hmlVarC).F, eveVar2);
                hmwVar2.ab();
            } else {
                hmlVarC.v(-637255973);
                boolean zH = dljt.h(hmlVarC);
                hmwVar2.ab();
                if (zH) {
                    hmlVarC.v(1719928475);
                    dtic dticVarF = dljt.f(hmlVarC);
                    icsVarA2 = dkl.a(icoVar2, ijg.c(kzb.e(ijg.b(dticVarF.T), ijg.b(dticVarF.S), 0.5f)), eveVar2);
                    hmwVar2.ab();
                } else {
                    hmlVarC.v(1720035580);
                    long j3 = glz.a(hmlVarC).B;
                    icsVarC = dkr.c(icoVar2, 1.0f, ijg.f(ije.d(j3), ije.c(j3), ije.b(j3), 0.72f, ije.f(j3)), eveVar2);
                    hmwVar2.ab();
                    hmwVar2.ab();
                    ics icsVarF = efy.f(icsVarY.a(icsVarC), 8.0f, 8.0f, 8.0f, true == ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue() ? 7.0f : 8.0f);
                    hmlVarC.v(-233219341);
                    hmlVarC.v(-785484650);
                    zBooleanValue = ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue();
                    hmwVar2.ab();
                    if (zBooleanValue) {
                        hmlVarC.v(-785481494);
                        boolean zH2 = dljt.h(hmlVarC);
                        hmwVar2.ab();
                        if (zH2) {
                            hmlVarC.v(1419902822);
                            j = dljt.f(hmlVarC).Q;
                            hmwVar2.ab();
                        } else {
                            hmlVarC.v(1419949787);
                            j = glz.a(hmlVarC).F;
                            hmwVar2.ab();
                        }
                    } else {
                        hmlVarC.v(1419816580);
                        j = glz.a(hmlVarC).p;
                        hmwVar2.ab();
                    }
                    hmwVar2.ab();
                    evfVar = eveVar2.a;
                    long j4 = j;
                    if (fdbq.f(evfVar, new evi(20.0f))) {
                        icoVar = icoVar2;
                        j2 = j4;
                        f3 = 4.0f;
                        if (fdbq.f(evfVar, new evi(4.0f))) {
                            fdatVar = fdatVar5;
                            fdatVar2 = fdatVar4;
                            fdaeVar = fdaeVar3;
                            eveVar2 = eveVar;
                            eveVarD = eve.d(eveVar2, new evi(2.0f), null, null, null, 14);
                        } else {
                            fdatVar = fdatVar5;
                            fdatVar2 = fdatVar4;
                            fdaeVar = fdaeVar3;
                            eveVar2 = eveVar;
                            eveVarD = eveVar2;
                        }
                    } else {
                        icoVar = icoVar2;
                        j2 = j4;
                        f3 = 4.0f;
                        eve eveVarD2 = eve.d(eveVar2, new evi(12.0f), null, null, null, 14);
                        eveVar2 = eveVar;
                        fdatVar = fdatVar5;
                        eveVarD = eveVarD2;
                        fdatVar2 = fdatVar4;
                        fdaeVar = fdaeVar3;
                    }
                    evfVar2 = eveVar2.b;
                    if (fdbq.f(evfVar2, new evi(20.0f))) {
                        f4 = 12.0f;
                        if (fdbq.f(evfVar2, new evi(f3))) {
                            eveVarD = eve.d(eveVarD, null, new evi(2.0f), null, null, 13);
                        }
                    } else {
                        f4 = 12.0f;
                        eveVarD = eve.d(eveVarD, null, new evi(12.0f), null, null, 13);
                    }
                    ics icsVarD = efy.d(dkl.a(icsVarF, j2, eve.d(eveVarD, null, null, new evi(f3), new evi(f3), 3)), f4);
                    ixm ixmVarA2 = egk.a(ecr.a, ibw.m, hmlVarC, 0);
                    iA = dkzg.a(hmg.b(hmlVarC));
                    hxi hxiVarAk2 = hmwVar2.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarD);
                    hmlVarC.x();
                    if (hmwVar2.z) {
                        hmlVarC.z();
                    } else {
                        hmlVarC.j(fdaeVar);
                    }
                    hsk.b(hmlVarC, ixmVarA2, fdatVar3);
                    hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
                    if (!hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA))) {
                        Integer numValueOf2 = Integer.valueOf(iA);
                        hmwVar2.af(numValueOf2);
                        hmlVarC.h(numValueOf2, fdatVar);
                    }
                    hsk.b(hmlVarC, icsVarB2, fdatVar6);
                    dkzlVar2 = dkzlVar;
                    dkzr.a(dkzlVar2.a, true, hmlVarC, 48, 0);
                    hmlVarC.n();
                    hmlVarC.v(-637228745);
                    hmlVarC.v(-637228900);
                    z = ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue() && !dljt.h(hmlVarC);
                    hmwVar2.ab();
                    if (z) {
                        dtev.a(efy.i(edfVar.a(icoVar, ibw.h), 1.0f, 0.0f, 2), 1.0f, glz.a(hmlVarC).n, hmlVarC, 48, 0);
                    }
                    hmwVar2.ab();
                    hmlVarC.n();
                }
            }
            icsVarC = icsVarA2;
            hmwVar2.ab();
            ics icsVarF2 = efy.f(icsVarY.a(icsVarC), 8.0f, 8.0f, 8.0f, true == ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue() ? 7.0f : 8.0f);
            hmlVarC.v(-233219341);
            hmlVarC.v(-785484650);
            zBooleanValue = ((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue();
            hmwVar2.ab();
            if (zBooleanValue) {
            }
            hmwVar2.ab();
            evfVar = eveVar2.a;
            long j42 = j;
            if (fdbq.f(evfVar, new evi(20.0f))) {
            }
            evfVar2 = eveVar2.b;
            if (fdbq.f(evfVar2, new evi(20.0f))) {
            }
            ics icsVarD2 = efy.d(dkl.a(icsVarF2, j2, eve.d(eveVarD, null, null, new evi(f3), new evi(f3), 3)), f4);
            ixm ixmVarA22 = egk.a(ecr.a, ibw.m, hmlVarC, 0);
            iA = dkzg.a(hmg.b(hmlVarC));
            hxi hxiVarAk22 = hmwVar2.ak();
            ics icsVarB22 = icj.b(hmlVarC, icsVarD2);
            hmlVarC.x();
            if (hmwVar2.z) {
            }
            hsk.b(hmlVarC, ixmVarA22, fdatVar3);
            hsk.b(hmlVarC, hxiVarAk22, fdatVar2);
            if (!hmwVar2.z) {
                Integer numValueOf22 = Integer.valueOf(iA);
                hmwVar2.af(numValueOf22);
                hmlVarC.h(numValueOf22, fdatVar);
                hsk.b(hmlVarC, icsVarB22, fdatVar6);
                dkzlVar2 = dkzlVar;
                dkzr.a(dkzlVar2.a, true, hmlVarC, 48, 0);
                hmlVarC.n();
                hmlVarC.v(-637228745);
                hmlVarC.v(-637228900);
                if (((Boolean) dljt.b(hmlVarC).c.invoke()).booleanValue()) {
                    hmwVar2.ab();
                    if (z) {
                    }
                    hmwVar2.ab();
                    hmlVarC.n();
                }
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkzh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkzl dkzlVar3 = dkzlVar2;
                    float f5 = f;
                    float f6 = f2;
                    dkzk.a(dkzlVar3, f5, f6, eveVar2, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
