package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diwk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final diwl diwlVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1487250617);
        boolean z = true;
        if (i3 == 0) {
            i2 = (true != ((i & 8) == 0 ? hmlVarC.D(diwlVar) : hmlVarC.F(diwlVar)) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            fctx fctxVar = fctx.a;
            hmlVarC.v(-1633490746);
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !hmlVarC.F(diwlVar))) {
                z = false;
            }
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (z || objS == hmk.a) {
                objS = new diwj(diwlVar, null);
                hmwVar.af(objS);
            }
            hmwVar.ab();
            hob.g(fctxVar, (fdat) objS, hmlVarC);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: diwe
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    diwk.a(diwlVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final diwa diwaVar, ics icsVar, hml hmlVar, final int i) {
        final ics icsVar2;
        ipu ipuVar;
        hml hmlVarC = hmlVar.c(227905107);
        int i2 = ((i & 6) == 0 ? i | (true != hmlVarC.D(diwaVar) ? 2 : 4) : i) | 48;
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
            icsVar2 = icsVar;
        } else {
            icsVar2 = ics.e;
            ipu ipuVarB = ipv.b(jqv.b(R.drawable.spark, hmlVarC), hmlVarC);
            long jB = djpy.b(dljt.a(hmlVarC).v, hmlVarC);
            long jB2 = djpy.b(dljt.a(hmlVarC).w, hmlVarC);
            hmlVarC.v(-26509156);
            fcww fcwwVar = new fcww((byte[]) null);
            hmlVarC.v(-26508664);
            if (diwaVar.d) {
                hmlVarC.v(1849434622);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                Object obj = hmk.a;
                if (objS == obj) {
                    objS = ddq.a(0.0f);
                    hmwVar.af(objS);
                }
                ddp ddpVar = (ddp) objS;
                hmwVar.ab();
                hmlVarC.v(1849434622);
                Object objS2 = hmwVar.S();
                if (objS2 == obj) {
                    objS2 = ddq.a(0.0f);
                    hmwVar.af(objS2);
                }
                hmwVar.ab();
                fcwwVar.add(new diwl(-0.01f, -0.1f, jB, ddpVar, (ddp) objS2, BasePaymentResult.ERROR_REQUEST_FAILED));
                hmlVarC.v(1849434622);
                Object objS3 = hmwVar.S();
                if (objS3 == obj) {
                    objS3 = ddq.a(0.0f);
                    hmwVar.af(objS3);
                }
                ddp ddpVar2 = (ddp) objS3;
                hmwVar.ab();
                hmlVarC.v(1849434622);
                Object objS4 = hmwVar.S();
                if (objS4 == obj) {
                    objS4 = ddq.a(0.0f);
                    hmwVar.af(objS4);
                }
                hmwVar.ab();
                fcwwVar.add(new diwl(0.85f, 0.55f, jB2, ddpVar2, (ddp) objS4, 400));
                hmlVarC.v(1849434622);
                Object objS5 = hmwVar.S();
                if (objS5 == obj) {
                    objS5 = ddq.a(0.0f);
                    hmwVar.af(objS5);
                }
                ddp ddpVar3 = (ddp) objS5;
                hmwVar.ab();
                hmlVarC.v(1849434622);
                Object objS6 = hmwVar.S();
                if (objS6 == obj) {
                    objS6 = ddq.a(0.0f);
                    hmwVar.af(objS6);
                }
                hmwVar.ab();
                fcwwVar.add(new diwl(0.3f, 0.0f, jB, ddpVar3, (ddp) objS6, 600));
                hmlVarC.v(1849434622);
                Object objS7 = hmwVar.S();
                if (objS7 == obj) {
                    objS7 = ddq.a(0.0f);
                    hmwVar.af(objS7);
                }
                ddp ddpVar4 = (ddp) objS7;
                hmwVar.ab();
                hmlVarC.v(1849434622);
                Object objS8 = hmwVar.S();
                if (objS8 == obj) {
                    objS8 = ddq.a(0.0f);
                    hmwVar.af(objS8);
                }
                hmwVar.ab();
                fcwwVar.add(new diwl(0.15f, 0.55f, jB, ddpVar4, (ddp) objS8, 800, 0.75f));
                hmlVarC.v(1849434622);
                Object objS9 = hmwVar.S();
                if (objS9 == obj) {
                    objS9 = ddq.a(0.0f);
                    hmwVar.af(objS9);
                }
                ddp ddpVar5 = (ddp) objS9;
                hmwVar.ab();
                hmlVarC.v(1849434622);
                Object objS10 = hmwVar.S();
                if (objS10 == obj) {
                    objS10 = ddq.a(0.0f);
                    hmwVar.af(objS10);
                }
                hmwVar.ab();
                fcwwVar.add(new diwl(0.65f, -0.1f, jB2, ddpVar5, (ddp) objS10, 1000, 0.75f));
                hmlVarC.v(1849434622);
                Object objS11 = hmwVar.S();
                if (objS11 == obj) {
                    objS11 = ddq.a(0.0f);
                    hmwVar.af(objS11);
                }
                ddp ddpVar6 = (ddp) objS11;
                hmwVar.ab();
                hmlVarC.v(1849434622);
                Object objS12 = hmwVar.S();
                if (objS12 == obj) {
                    objS12 = ddq.a(0.0f);
                    hmwVar.af(objS12);
                }
                hmwVar.ab();
                fcwwVar.add(new diwl(0.45f, 0.55f, jB2, ddpVar6, (ddp) objS12, 1200));
            }
            hmw hmwVar2 = (hmw) hmlVarC;
            hmwVar2.ab();
            List<diwl> listA = fcva.a(fcwwVar);
            hmwVar2.ab();
            hmlVarC.v(-26454122);
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                a((diwl) it.next(), hmlVarC, 8);
            }
            hmwVar2.ab();
            hmlVarC.v(1849434622);
            Object objS13 = hmwVar2.S();
            Object obj2 = hmk.a;
            if (objS13 == obj2) {
                hpl hplVar = new hpl(0, hsi.a);
                hmwVar2.af(hplVar);
                objS13 = hplVar;
            }
            final hox hoxVar = (hox) objS13;
            hmwVar2.ab();
            hmlVarC.v(1849434622);
            Object objS14 = hmwVar2.S();
            if (objS14 == obj2) {
                hpl hplVar2 = new hpl(0, hsi.a);
                hmwVar2.af(hplVar2);
                objS14 = hplVar2;
            }
            final hox hoxVar2 = (hox) objS14;
            hmwVar2.ab();
            hmlVarC.v(-1633490746);
            Object objS15 = hmwVar2.S();
            if (objS15 == obj2) {
                objS15 = new fdap() { // from class: diwc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        long j = ((kjg) obj3).a;
                        hoxVar.b(Integer.valueOf((int) (j >> 32)));
                        hoxVar2.b(Integer.valueOf((int) (j & 4294967295L)));
                        return fctx.a;
                    }
                };
                hmwVar2.af(objS15);
            }
            hmwVar2.ab();
            ics icsVarA = iye.a(icsVar2, (fdap) objS15);
            iby ibyVar = ibw.a;
            ixm ixmVarA = ecz.a(ibyVar, false);
            int iA = diwb.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar2.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarA);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar2.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar);
            fdat fdatVar2 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar2);
            fdat fdatVar3 = jbb.f;
            if (hmwVar2.z) {
                ipuVar = ipuVarB;
            } else {
                ipuVar = ipuVarB;
                if (!fdbq.f(hmwVar2.S(), Integer.valueOf(iA))) {
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                edf edfVar = edf.a;
                hmlVarC.v(-196746303);
                if (c(hoxVar) > 0 && d(hoxVar2) > 0) {
                    for (diwl diwlVar : listA) {
                        hpt hptVar = jmh.e;
                        hox hoxVar3 = hoxVar;
                        hox hoxVar4 = hoxVar2;
                        ics icsVarB2 = efs.b(idb.a(egq.k(icsVar2, 26.0f), 2.0f), ((kio) hmlVarC.e(hptVar)).eh(c(hoxVar3) * diwlVar.a), ((kio) hmlVarC.e(hptVar)).eh(d(hoxVar4) * diwlVar.b));
                        ixm ixmVarA2 = ecz.a(ibyVar, false);
                        int iA2 = diwb.a(hmg.b(hmlVarC));
                        hxi hxiVarAk2 = hmwVar2.ak();
                        ics icsVarB3 = icj.b(hmlVarC, icsVarB2);
                        hmlVarC.x();
                        iby ibyVar2 = ibyVar;
                        if (hmwVar2.z) {
                            hmlVarC.j(fdaeVar);
                        } else {
                            hmlVarC.z();
                        }
                        hsk.b(hmlVarC, ixmVarA2, fdatVar);
                        hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
                        if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA2))) {
                            Integer numValueOf = Integer.valueOf(iA2);
                            hmwVar2.af(numValueOf);
                            hmlVarC.h(numValueOf, fdatVar3);
                        }
                        hsk.b(hmlVarC, icsVarB3, fdatVar4);
                        ics icsVarA2 = edfVar.a(icsVar2, ibw.e);
                        float fFloatValue = ((Number) diwlVar.d.d()).floatValue();
                        edf edfVar2 = edfVar;
                        ipu ipuVar2 = ipuVar;
                        dtfn.a(ipuVar2, null, ien.a(ifj.a(icsVarA2, fFloatValue, fFloatValue), ((Number) diwlVar.e.d()).floatValue()), diwlVar.c, hmlVarC, 56, 0);
                        hmlVarC.n();
                        fdatVar3 = fdatVar3;
                        fdaeVar = fdaeVar;
                        fdatVar2 = fdatVar2;
                        hoxVar2 = hoxVar4;
                        ibyVar = ibyVar2;
                        hoxVar = hoxVar3;
                        ipuVar = ipuVar2;
                        edfVar = edfVar2;
                    }
                }
                hmwVar2.ab();
                divy.d(diwaVar, edfVar.a(idb.a(icsVar2, 1.0f), ibw.d), hmlVarC, i2 & 14);
                hmlVarC.n();
            }
            Integer numValueOf2 = Integer.valueOf(iA);
            hmwVar2.af(numValueOf2);
            hmlVarC.h(numValueOf2, fdatVar3);
            fdat fdatVar42 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar42);
            edf edfVar3 = edf.a;
            hmlVarC.v(-196746303);
            if (c(hoxVar) > 0) {
                while (r18.hasNext()) {
                }
            }
            hmwVar2.ab();
            divy.d(diwaVar, edfVar3.a(idb.a(icsVar2, 1.0f), ibw.d), hmlVarC, i2 & 14);
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: diwd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    diwa diwaVar2 = diwaVar;
                    int i3 = i;
                    diwk.b(diwaVar2, icsVar2, (hml) obj3, hpy.a(i3 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int c(hox hoxVar) {
        return ((Number) hoxVar.a()).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int d(hox hoxVar) {
        return ((Number) hoxVar.a()).intValue();
    }
}
