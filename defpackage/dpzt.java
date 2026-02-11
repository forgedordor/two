package defpackage;

import android.text.format.DateUtils;
import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpzt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dpzo dpzoVar, ics icsVar, hml hmlVar, final int i, final int i2) {
        int i3;
        final ics icsVar2;
        int iA;
        hmw hmwVar;
        fdat fdatVar;
        dpzk dpzkVar;
        ics icsVar3;
        hpx hpxVarL;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(-528631477);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dpzoVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i3 & 19) == 18 || !hmlVarC.I()) {
                ics icsVar4 = i5 == 0 ? ics.e : icsVar2;
                ixm ixmVarA = egk.a(ecr.e, ibw.n, hmlVarC, 54);
                iA = dpzp.a(hmg.b(hmlVarC));
                hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVar4);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                fdat fdatVar2 = jbb.e;
                hsk.b(hmlVarC, ixmVarA, fdatVar2);
                fdat fdatVar3 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk, fdatVar3);
                fdatVar = jbb.f;
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                dpzkVar = dpzoVar.a;
                hmlVarC.v(-1777090433);
                if (dpzkVar == null) {
                    ics icsVarK = egq.k(efy.j(ics.e, 0.0f, 0.0f, 7.0f, 0.0f, 11), 12.0f);
                    ixm ixmVarA2 = ecz.a(ibw.e, false);
                    int iA2 = dpzp.a(hmg.b(hmlVarC));
                    hxi hxiVarAk2 = hmwVar.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarK);
                    hmlVarC.x();
                    icsVar3 = icsVar4;
                    if (hmwVar.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    hsk.b(hmlVarC, ixmVarA2, fdatVar2);
                    hsk.b(hmlVarC, hxiVarAk2, fdatVar3);
                    if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                        Integer numValueOf2 = Integer.valueOf(iA2);
                        hmwVar.af(numValueOf2);
                        hmlVarC.h(numValueOf2, fdatVar);
                    }
                    hsk.b(hmlVarC, icsVarB2, fdatVar4);
                    b(dpzkVar.a, dpzkVar.b, hmlVarC, 0);
                    hmlVarC.n();
                } else {
                    icsVar3 = icsVar4;
                }
                hmwVar.ab();
                d(dpzoVar.b, dpzoVar.d, null, dpzoVar.c, hmlVarC, 0);
                hmlVarC.n();
                icsVar2 = icsVar3;
            } else {
                hmlVarC.s();
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dpzs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        dpzo dpzoVar2 = dpzoVar;
                        int i6 = i;
                        dpzt.a(dpzoVar2, icsVar2, (hml) obj, hpy.a(i6 | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        if ((i3 & 19) == 18) {
            if (i5 == 0) {
            }
            ixm ixmVarA3 = egk.a(ecr.e, ibw.n, hmlVarC, 54);
            iA = dpzp.a(hmg.b(hmlVarC));
            hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk3 = hmwVar.ak();
            ics icsVarB3 = icj.b(hmlVarC, icsVar4);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
            }
            fdat fdatVar22 = jbb.e;
            hsk.b(hmlVarC, ixmVarA3, fdatVar22);
            fdat fdatVar32 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk3, fdatVar32);
            fdatVar = jbb.f;
            if (!hmwVar.z) {
                Integer numValueOf3 = Integer.valueOf(iA);
                hmwVar.af(numValueOf3);
                hmlVarC.h(numValueOf3, fdatVar);
                fdat fdatVar42 = jbb.c;
                hsk.b(hmlVarC, icsVarB3, fdatVar42);
                dpzkVar = dpzoVar.a;
                hmlVarC.v(-1777090433);
                if (dpzkVar == null) {
                }
                hmwVar.ab();
                d(dpzoVar.b, dpzoVar.d, null, dpzoVar.c, hmlVarC, 0);
                hmlVarC.n();
                icsVar2 = icsVar3;
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final float f, final long j, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-874970497);
        if (i3 == 0) {
            i2 = (true != hmlVarC.A(f) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.C(j) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ecz.b(joj.a(dkl.a(iex.a(egq.k(ics.e, f), evn.a), j, ikj.a), "timer_dot"), hmlVarC, 0);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dpzr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    float f2 = f;
                    int i4 = i;
                    dpzt.b(f2, j, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float c(hml hmlVar) {
        hmlVar.v(893917588);
        float f = ((kir) dfq.c(dfq.b(hmlVar), new kir(6.0f), new kir(12.0f), diu.c, dea.d(dea.c(1000, 0, dev.c, 2), 0, 0L, 6), hmlVar, 33160).a()).a;
        hmlVar.o();
        return f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(Duration duration, final jyq jyqVar, ics icsVar, final long j, hml hmlVar, final int i) {
        final Duration duration2;
        int i2;
        long j2;
        ics icsVar2;
        hml hmlVar2;
        final ics icsVar3;
        hml hmlVarC = hmlVar.c(1483279988);
        if ((i & 6) == 0) {
            duration2 = duration;
            i2 = (true != hmlVarC.F(duration2) ? 2 : 4) | i;
        } else {
            duration2 = duration;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(jyqVar) ? 16 : 32;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            j2 = j;
            i3 |= true != hmlVarC.C(j2) ? 1024 : 2048;
        } else {
            j2 = j;
        }
        if ((i3 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
            icsVar3 = icsVar;
            hmlVar2 = hmlVarC;
        } else {
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                icsVar2 = ics.e;
            } else {
                hmlVarC.s();
                icsVar2 = icsVar;
            }
            hmlVarC.l();
            String elapsedTime = DateUtils.formatElapsedTime(duration2.getSeconds());
            elapsedTime.getClass();
            hmlVar2 = hmlVarC;
            ics icsVar4 = icsVar2;
            gyj.c(elapsedTime, icsVar4, j2, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, jyq.y(jyqVar, 0L, 0L, null, null, null, "tnum", 0L, null, 0, 0, 0L, null, null, 0, 16777151), hmlVar2, (i3 >> 3) & 1008, 0, 131064);
            icsVar3 = icsVar4;
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dpzq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    Duration duration3 = duration2;
                    jyq jyqVar2 = jyqVar;
                    ics icsVar5 = icsVar3;
                    dpzt.d(duration3, jyqVar2, icsVar5, j, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
