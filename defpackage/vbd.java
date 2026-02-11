package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vbd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final ego egoVar, final String str, dpn dpnVar, final hox hoxVar, final fdae fdaeVar, hml hmlVar, final int i) {
        int i2;
        dpn dpnVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1738962866);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            dpnVar2 = dpnVar;
            i2 |= true != hmlVarC.D(dpnVar2) ? 128 : 256;
        } else {
            dpnVar2 = dpnVar;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(hoxVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 8192 : 16384;
        }
        if ((i2 & 9363) == 9362 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            if (dpnVar2.b() - dpnVar2.c() < ((kio) hmlVarC.e(jmh.e)).em(kjm.c(14)) || !dpnVar2.h()) {
                hoxVar.b(true);
            }
            ics icsVarA = egoVar.a(egq.b(ics.e, 1.0f), 1.0f, true);
            evm evmVarB = evn.b(24.0f);
            egc egcVar = dtdc.a;
            dtdi.a(fdaeVar, icsVarA, ((Boolean) hoxVar.a()).booleanValue(), evmVarB, dtdc.b(glz.a(hmlVarC).a, glz.a(hmlVarC).b, hmlVarC, 12), null, null, null, hxe.d(-1170592162, new vbc(str), hmlVarC), hmlVarC, ((i2 >> 12) & 14) | 805502976, 448);
            hmlVarC = hmlVarC;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final dpn dpnVar3 = dpnVar2;
            hpxVarL.d = new fdat() { // from class: vaq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ego egoVar2 = egoVar;
                    String str2 = str;
                    dpn dpnVar4 = dpnVar3;
                    hox hoxVar2 = hoxVar;
                    vbd.a(egoVar2, str2, dpnVar4, hoxVar2, fdaeVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final boolean z, final fdae fdaeVar, final fdae fdaeVar2, final fdae fdaeVar3, final fdae fdaeVar4, final fdae fdaeVar5, hml hmlVar, final int i) {
        int i2;
        dpn dpnVar;
        fdat fdatVar;
        fdat fdatVar2;
        fdat fdatVar3;
        int i3;
        int i4;
        Object obj;
        int i5;
        Object objS;
        int i6;
        Object objS2;
        int i7 = i & 6;
        hml hmlVarC = hmlVar.c(-1698894231);
        if (i7 == 0) {
            i2 = (true != hmlVarC.E(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar2) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar3) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar4) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar5) ? 65536 : 131072;
        }
        if ((74899 & i2) == 74898 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ico icoVar = ics.e;
            ics icsVarJ = efy.j(icoVar, 16.0f, 0.0f, 16.0f, 8.0f, 2);
            ecq ecqVar = ecr.c;
            ixm ixmVarA = edl.a(ecqVar, ibw.j, hmlVarC, 0);
            int iA = vap.a(hmg.b(hmlVarC));
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarJ);
            fdae fdaeVar6 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar6);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar4 = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar4);
            fdat fdatVar5 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar5);
            fdat fdatVar6 = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar6);
            }
            fdat fdatVar7 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar7);
            dpn dpnVarA = dpc.a(0, hmlVarC, 0, 1);
            ibx ibxVar = ibw.k;
            int i8 = i2;
            ics icsVarA = djqb.a(dpc.c(edp.b(icoVar, 1.0f, true), dpnVarA, false & ((14 & 8) == 0), (14 & 2) != 0, true), dpnVarA);
            ixm ixmVarA2 = edl.a(ecqVar, ibxVar, hmlVarC, 48);
            int iA2 = vap.a(hmg.b(hmlVarC));
            hxi hxiVarAk2 = hmwVar.ak();
            ics icsVarB2 = icj.b(hmlVarC, icsVarA);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar6);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA2, fdatVar4);
            hsk.b(hmlVarC, hxiVarAk2, fdatVar5);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                Integer numValueOf2 = Integer.valueOf(iA2);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar6);
            }
            hsk.b(hmlVarC, icsVarB2, fdatVar7);
            egt.a(egq.e(icoVar, 12.0f), hmlVarC);
            ics icsVarD = egq.d(icoVar, 1.0f);
            hmlVarC.v(-1066585843);
            hmlVarC.v(-487940011);
            hmwVar.ab();
            kio kioVar = (kio) hmlVarC.e(jmh.e);
            Object objS3 = hmwVar.S();
            Object obj2 = hmk.a;
            if (objS3 == obj2) {
                objS3 = new kpv(kioVar);
                hmwVar.af(objS3);
            }
            kpv kpvVar = (kpv) objS3;
            Object objS4 = hmwVar.S();
            if (objS4 == obj2) {
                objS4 = new kph();
                hmwVar.af(objS4);
            }
            kph kphVar = (kph) objS4;
            Object objS5 = hmwVar.S();
            if (objS5 == obj2) {
                dpnVar = dpnVarA;
                fdatVar = fdatVar4;
                hpl hplVar = new hpl(false, hsi.a);
                hmwVar.af(hplVar);
                objS5 = hplVar;
            } else {
                dpnVar = dpnVarA;
                fdatVar = fdatVar4;
            }
            hox hoxVar = (hox) objS5;
            Object objS6 = hmwVar.S();
            if (objS6 == obj2) {
                objS6 = new kpo(kphVar);
                hmwVar.af(objS6);
            }
            kpo kpoVar = (kpo) objS6;
            Object objS7 = hmwVar.S();
            if (objS7 == obj2) {
                fdatVar3 = fdatVar5;
                fdatVar2 = fdatVar7;
                hpl hplVar2 = new hpl(fctx.a, hpb.a);
                hmwVar.af(hplVar2);
                objS7 = hplVar2;
            } else {
                fdatVar2 = fdatVar7;
                fdatVar3 = fdatVar5;
            }
            hox hoxVar2 = (hox) objS7;
            boolean zF = hmlVarC.F(kpvVar) | hmlVarC.B(257);
            Object objS8 = hmwVar.S();
            if (zF || objS8 == obj2) {
                objS8 = new vay(hoxVar2, kpvVar, kpoVar, hoxVar);
                hmwVar.af(objS8);
            }
            ixm ixmVar = (ixm) objS8;
            Object objS9 = hmwVar.S();
            if (objS9 == obj2) {
                objS9 = new vaz(hoxVar, kpoVar);
                hmwVar.af(objS9);
            }
            boolean zF2 = hmlVarC.F(kpvVar);
            Object objS10 = hmwVar.S();
            if (zF2 || objS10 == obj2) {
                objS10 = new vba(kpvVar);
                hmwVar.af(objS10);
            }
            iwh.b(jsh.c(icsVarD, false, (fdap) objS10), hxe.d(-1759682870, new vbb(hoxVar2, kphVar), hmlVarC), ixmVar, hmlVarC, 48);
            hmwVar.ab();
            fdat fdatVar8 = fdatVar;
            fdat fdatVar9 = fdatVar3;
            dthx.b(jqu.b(R.string.onboarding_title, hmlVarC), efy.i(icoVar, 4.0f, 0.0f, 2), glz.a(hmlVarC).s, 0L, null, null, 0L, new khk(3), 0L, 0, false, 0, 0, null, glz.d(hmlVarC).h, hmlVarC, 48, 0, 65016);
            hmlVarC = hmlVarC;
            egt.a(egq.e(icoVar, 12.0f), hmlVarC);
            String strB = jqu.b(R.string.onboarding_privacy, hmlVarC);
            String strB2 = jqu.b(R.string.onboarding_learn_more, hmlVarC);
            String strB3 = jqu.b(R.string.onboarding_settings, hmlVarC);
            String strC = jqu.c(true != z ? R.string.onboarding_body : R.string.onboarding_body_st_and_mr, new Object[]{strB, strB2, strB3}, hmlVarC);
            int iO = fdgn.O(strC, strB, 0, false, 6);
            int iO2 = fdgn.O(strC, strB2, 0, false, 6);
            int iO3 = fdgn.O(strC, strB3, 0, false, 6);
            hmlVarC.v(69213167);
            if (iO < 0 || iO2 < 0 || iO3 < 0) {
                i3 = 1;
                i4 = 6;
                obj = obj2;
            } else {
                diip[] diipVarArr = new diip[3];
                int length = iO + strB.length();
                hmlVarC.v(5004770);
                int i9 = i8 & 112;
                Object objS11 = hmwVar.S();
                i3 = 1;
                if (i9 != 32) {
                    obj = obj2;
                    if (objS11 == obj) {
                    }
                    hmwVar.ab();
                    diipVarArr[0] = new diio("https://www.google.com/policies/privacy/", iO, length, (fdap) objS11, 24);
                    int length2 = iO2 + strB2.length();
                    hmlVarC.v(5004770);
                    i5 = i8 & 896;
                    objS = hmwVar.S();
                    if (i5 != 256 || objS == obj) {
                        objS = new fdap() { // from class: vas
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                fdaeVar2.invoke();
                                return true;
                            }
                        };
                        hmwVar.af(objS);
                    }
                    hmwVar.ab();
                    diipVarArr[1] = new diio("https://support.google.com/messages?p=magic_compose", iO2, length2, (fdap) objS, 24);
                    dijs dijsVar = dijs.h;
                    int length3 = iO3 + strB3.length();
                    hmlVarC.v(5004770);
                    i6 = i8 & 7168;
                    objS2 = hmwVar.S();
                    if (i6 != 2048 || objS2 == obj) {
                        objS2 = new fdap() { // from class: vat
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                fdaeVar3.invoke();
                                return true;
                            }
                        };
                        hmwVar.af(objS2);
                    }
                    hmwVar.ab();
                    i8 = i8;
                    diipVarArr[2] = new diin(dijsVar, iO3, length3, strB3, (fdap) objS2);
                    i4 = 6;
                    dijr.f(new diju(strC, fcva.g(diipVarArr), 4), null, null, glz.a(hmlVarC).s, glz.d(hmlVarC).l.m(new jyq(0L, 0L, null, null, 0L, 3, 0L, 16744447)), null, 0L, null, false, null, null, null, null, hmlVarC, 0, 0, 8166);
                    hmlVarC = hmlVarC;
                } else {
                    obj = obj2;
                }
                objS11 = new fdap() { // from class: var
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        fdaeVar.invoke();
                        return true;
                    }
                };
                hmwVar.af(objS11);
                hmwVar.ab();
                diipVarArr[0] = new diio("https://www.google.com/policies/privacy/", iO, length, (fdap) objS11, 24);
                int length22 = iO2 + strB2.length();
                hmlVarC.v(5004770);
                i5 = i8 & 896;
                objS = hmwVar.S();
                if (i5 != 256) {
                    objS = new fdap() { // from class: vas
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj3) {
                            fdaeVar2.invoke();
                            return true;
                        }
                    };
                    hmwVar.af(objS);
                    hmwVar.ab();
                    diipVarArr[1] = new diio("https://support.google.com/messages?p=magic_compose", iO2, length22, (fdap) objS, 24);
                    dijs dijsVar2 = dijs.h;
                    int length32 = iO3 + strB3.length();
                    hmlVarC.v(5004770);
                    i6 = i8 & 7168;
                    objS2 = hmwVar.S();
                    if (i6 != 2048) {
                        objS2 = new fdap() { // from class: vat
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                fdaeVar3.invoke();
                                return true;
                            }
                        };
                        hmwVar.af(objS2);
                        hmwVar.ab();
                        i8 = i8;
                        diipVarArr[2] = new diin(dijsVar2, iO3, length32, strB3, (fdap) objS2);
                        i4 = 6;
                        dijr.f(new diju(strC, fcva.g(diipVarArr), 4), null, null, glz.a(hmlVarC).s, glz.d(hmlVarC).l.m(new jyq(0L, 0L, null, null, 0L, 3, 0L, 16744447)), null, 0L, null, false, null, null, null, null, hmlVarC, 0, 0, 8166);
                        hmlVarC = hmlVarC;
                    }
                }
            }
            hmwVar.ab();
            egt.a(egq.e(icoVar, 16.0f), hmlVarC);
            hmlVarC.n();
            egt.a(egq.e(icoVar, 4.0f), hmlVarC);
            ecj ecjVarG = ecr.g(8.0f);
            ics icsVarU = egq.u(efm.a(icoVar, i3), 40.0f, 0.0f, 2);
            ixm ixmVarA3 = egk.a(ecjVarG, ibw.m, hmlVarC, i4);
            int iA3 = vap.a(hmg.b(hmlVarC));
            hxi hxiVarAk3 = hmwVar.ak();
            ics icsVarB3 = icj.b(hmlVarC, icsVarU);
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar6);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA3, fdatVar8);
            hsk.b(hmlVarC, hxiVarAk3, fdatVar9);
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA3))) {
                Integer numValueOf3 = Integer.valueOf(iA3);
                hmwVar.af(numValueOf3);
                hmlVarC.h(numValueOf3, fdatVar6);
            }
            hsk.b(hmlVarC, icsVarB3, fdatVar2);
            egp egpVar = egp.a;
            hmlVarC.v(1849434622);
            Object objS12 = hmwVar.S();
            if (objS12 == obj) {
                hpl hplVar3 = new hpl(false, hsi.a);
                hmwVar.af(hplVar3);
                objS12 = hplVar3;
            }
            hox hoxVar3 = (hox) objS12;
            hmwVar.ab();
            dpn dpnVar2 = dpnVar;
            a(egpVar, jqu.b(R.string.onboarding_negative_button, hmlVarC), dpnVar2, hoxVar3, fdaeVar4, hmlVarC, (i8 & 57344) | 3078);
            a(egpVar, jqu.b(R.string.onboarding_positive_button, hmlVarC), dpnVar2, hoxVar3, fdaeVar5, hmlVarC, (57344 & (i8 >> 3)) | 3078);
            hmlVarC.n();
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: vau
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj3, Object obj4) {
                    ((Integer) obj4).intValue();
                    boolean z2 = z;
                    fdae fdaeVar7 = fdaeVar;
                    fdae fdaeVar8 = fdaeVar2;
                    fdae fdaeVar9 = fdaeVar3;
                    fdae fdaeVar10 = fdaeVar4;
                    vbd.b(z2, fdaeVar7, fdaeVar8, fdaeVar9, fdaeVar10, fdaeVar5, (hml) obj3, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
