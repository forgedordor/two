package defpackage;

import androidx.car.app.model.Alert;
import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlpw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dlpy dlpyVar, ics icsVar, long j, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        long j2;
        int i4;
        ics icsVar3;
        long j3;
        hmw hmwVar;
        Object objS;
        int iA;
        fdat fdatVar;
        int iA2;
        List list;
        final long j4;
        final ics icsVar4;
        hpx hpxVarL;
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(-877308110);
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dlpyVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i & 384) != 0) {
                int i7 = 128;
                if ((i2 & 4) == 0) {
                    j2 = j;
                    if (hmlVarC.C(j2)) {
                        i7 = 256;
                    }
                } else {
                    j2 = j;
                }
                i3 |= i7;
            } else {
                j2 = j;
            }
            if ((i3 & 147) == 146 || !hmlVarC.I()) {
                i4 = i2 & 4;
                hmlVarC.t();
                if ((i & 1) != 0 || hmlVarC.G()) {
                    icsVar3 = i6 == 0 ? ics.e : icsVar2;
                    if (i4 == 0) {
                        i3 &= -897;
                        j3 = glz.a(hmlVarC).s;
                    }
                    hmlVarC.l();
                    ics icsVarA = dihi.a(icsVar3, dlpyVar.b, true);
                    hmlVarC.v(1849434622);
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    if (objS == hmk.a) {
                        objS = new ebk();
                        hmwVar.af(objS);
                    }
                    hmwVar.ab();
                    ics icsVarC = dli.c(icsVarA, (ebk) objS, null, false, null, null, dlpyVar.c, 28);
                    ixm ixmVarA = ecz.a(ibw.a, false);
                    iA = dlpt.a(hmg.b(hmlVarC));
                    hxi hxiVarAk = hmwVar.ak();
                    ics icsVarB = icj.b(hmlVarC, icsVarC);
                    fdae fdaeVar = jbb.a;
                    hmlVarC.x();
                    if (hmwVar.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    fdat fdatVar2 = jbb.e;
                    hsk.b(hmlVarC, ixmVarA, fdatVar2);
                    fdat fdatVar3 = jbb.d;
                    hsk.b(hmlVarC, hxiVarAk, fdatVar3);
                    fdatVar = jbb.f;
                    if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                        Integer numValueOf = Integer.valueOf(iA);
                        hmwVar.af(numValueOf);
                        hmlVarC.h(numValueOf, fdatVar);
                    }
                    fdat fdatVar4 = jbb.c;
                    hsk.b(hmlVarC, icsVarB, fdatVar4);
                    ico icoVar = ics.e;
                    int i8 = i3;
                    ixm ixmVarA2 = egk.a(ecr.a, ibw.m, hmlVarC, 0);
                    iA2 = dlpt.a(hmg.b(hmlVarC));
                    hxi hxiVarAk2 = hmwVar.ak();
                    ics icsVar5 = icsVar3;
                    ics icsVarB2 = icj.b(hmlVarC, icoVar);
                    hmlVarC.x();
                    if (hmwVar.z) {
                        hmlVarC.z();
                    } else {
                        hmlVarC.j(fdaeVar);
                    }
                    hsk.b(hmlVarC, ixmVarA2, fdatVar2);
                    hsk.b(hmlVarC, hxiVarAk2, fdatVar3);
                    if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                        Integer numValueOf2 = Integer.valueOf(iA2);
                        hmwVar.af(numValueOf2);
                        hmlVarC.h(numValueOf2, fdatVar);
                    }
                    hsk.b(hmlVarC, icsVarB2, fdatVar4);
                    hmlVarC.v(1059925069);
                    list = dlpyVar.a;
                    if (!list.isEmpty()) {
                        dkrg.a(new dkrj(list, 0, 0.0f, null, 59), efy.j(icoVar, 0.0f, 0.0f, 8.0f, 0.0f, 11), 4, true, hmlVarC, 3504, 0);
                    }
                    hmwVar.ab();
                    b(j3, hmlVarC, (i8 >> 6) & 14);
                    hmlVarC.n();
                    hmlVarC.n();
                    j4 = j3;
                    icsVar4 = icsVar5;
                } else {
                    hmlVarC.s();
                    if (i4 != 0) {
                        i3 &= -897;
                    }
                    icsVar3 = icsVar2;
                }
                j3 = j2;
                hmlVarC.l();
                ics icsVarA2 = dihi.a(icsVar3, dlpyVar.b, true);
                hmlVarC.v(1849434622);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (objS == hmk.a) {
                }
                hmwVar.ab();
                ics icsVarC2 = dli.c(icsVarA2, (ebk) objS, null, false, null, null, dlpyVar.c, 28);
                ixm ixmVarA3 = ecz.a(ibw.a, false);
                iA = dlpt.a(hmg.b(hmlVarC));
                hxi hxiVarAk3 = hmwVar.ak();
                ics icsVarB3 = icj.b(hmlVarC, icsVarC2);
                fdae fdaeVar2 = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                }
                fdat fdatVar22 = jbb.e;
                hsk.b(hmlVarC, ixmVarA3, fdatVar22);
                fdat fdatVar32 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk3, fdatVar32);
                fdatVar = jbb.f;
                if (hmwVar.z) {
                    Integer numValueOf3 = Integer.valueOf(iA);
                    hmwVar.af(numValueOf3);
                    hmlVarC.h(numValueOf3, fdatVar);
                    fdat fdatVar42 = jbb.c;
                    hsk.b(hmlVarC, icsVarB3, fdatVar42);
                    ico icoVar2 = ics.e;
                    int i82 = i3;
                    ixm ixmVarA22 = egk.a(ecr.a, ibw.m, hmlVarC, 0);
                    iA2 = dlpt.a(hmg.b(hmlVarC));
                    hxi hxiVarAk22 = hmwVar.ak();
                    ics icsVar52 = icsVar3;
                    ics icsVarB22 = icj.b(hmlVarC, icoVar2);
                    hmlVarC.x();
                    if (hmwVar.z) {
                    }
                    hsk.b(hmlVarC, ixmVarA22, fdatVar22);
                    hsk.b(hmlVarC, hxiVarAk22, fdatVar32);
                    if (!hmwVar.z) {
                        Integer numValueOf22 = Integer.valueOf(iA2);
                        hmwVar.af(numValueOf22);
                        hmlVarC.h(numValueOf22, fdatVar);
                        hsk.b(hmlVarC, icsVarB22, fdatVar42);
                        hmlVarC.v(1059925069);
                        list = dlpyVar.a;
                        if (!list.isEmpty()) {
                        }
                        hmwVar.ab();
                        b(j3, hmlVarC, (i82 >> 6) & 14);
                        hmlVarC.n();
                        hmlVarC.n();
                        j4 = j3;
                        icsVar4 = icsVar52;
                    }
                }
            } else {
                hmlVarC.s();
                icsVar4 = icsVar2;
                j4 = j2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dlpu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        dlpy dlpyVar2 = dlpyVar;
                        ics icsVar6 = icsVar4;
                        dlpw.a(dlpyVar2, icsVar6, j4, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        if ((i & 384) != 0) {
        }
        if ((i3 & 147) == 146) {
            i4 = i2 & 4;
            hmlVarC.t();
            if ((i & 1) != 0) {
                if (i6 == 0) {
                }
                if (i4 == 0) {
                    j3 = j2;
                }
                hmlVarC.l();
                ics icsVarA22 = dihi.a(icsVar3, dlpyVar.b, true);
                hmlVarC.v(1849434622);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (objS == hmk.a) {
                }
                hmwVar.ab();
                ics icsVarC22 = dli.c(icsVarA22, (ebk) objS, null, false, null, null, dlpyVar.c, 28);
                ixm ixmVarA32 = ecz.a(ibw.a, false);
                iA = dlpt.a(hmg.b(hmlVarC));
                hxi hxiVarAk32 = hmwVar.ak();
                ics icsVarB32 = icj.b(hmlVarC, icsVarC22);
                fdae fdaeVar22 = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                }
                fdat fdatVar222 = jbb.e;
                hsk.b(hmlVarC, ixmVarA32, fdatVar222);
                fdat fdatVar322 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk32, fdatVar322);
                fdatVar = jbb.f;
                if (hmwVar.z) {
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final long j, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        hpx hpxVarL;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1831720063);
        if (i3 == 0) {
            i2 = (true != hmlVarC.C(j) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) != 2 || !hmlVarC.I()) {
            qrs qrsVarD = qsm.d(new qrx(R.raw.typing_dots), hmlVarC);
            qsa qsaVarA = qsc.a(new qse[]{qsc.b(qok.a, Integer.valueOf(ijg.b(j)), new String[]{"**"}, hmlVarC)}, hmlVarC);
            if (qrsVarD.a() != null) {
                hmlVar2 = hmlVarC;
                qrj.c(qrsVarD.a(), joj.a(djrq.a(ecs.a(egq.b(ics.e, 1.0f), 1.0f, false), (kji) hmlVarC.e(jmh.j)), "Lottie"), false, false, null, 0.0f, Alert.DURATION_SHOW_INDEFINITELY, 0, qsaVarA, null, null, false, hmlVar2, 1572864, 4096, 253884);
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dlpv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        int i4 = i;
                        dlpw.b(j, (hml) obj, hpy.a(i4 | 1));
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        hmlVarC.s();
        hmlVar2 = hmlVarC;
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }
}
