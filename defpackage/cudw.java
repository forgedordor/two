package defpackage;

import android.view.MotionEvent;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cudw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final dihq dihqVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-262230002);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dihqVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            final lvj lvjVar = (lvj) hmlVarC.e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            int i4 = adc.a;
            ach achVarA = adc.a(hmlVarC);
            if (achVarA == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final ace aceVarC = achVarA.c();
            hmlVarC.v(-1746271574);
            boolean zF = hmlVarC.F(aceVarC) | ((i2 & 14) == 4) | hmlVarC.F(lvjVar);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (zF || objS == hmk.a) {
                objS = new fdap() { // from class: cudj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        ((hny) obj).getClass();
                        dihq dihqVar2 = dihqVar;
                        cudp cudpVar = new cudp(dihqVar2, dihqVar2.f);
                        aceVarC.b(lvjVar, cudpVar);
                        return new cudq(cudpVar);
                    }
                };
                hmwVar.af(objS);
            }
            hmwVar.ab();
            hob.c(dihqVar, (fdap) objS, hmlVarC);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: cudk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i5 = i;
                    cudw.a(dihqVar, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(igr igrVar, hml hmlVar, final int i) {
        int i2;
        final igr igrVar2;
        igrVar.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1947308496);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(igrVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
            igrVar2 = igrVar;
        } else {
            View view = (View) hmlVarC.e(AndroidCompositionLocals_androidKt.f);
            dpir dpirVar = (dpir) hmlVarC.e(dpjg.a);
            jpb jpbVar = (jpb) hmlVarC.e(jmh.o);
            hmlVarC.v(-1224400529);
            boolean zD = hmlVarC.D(jpbVar) | ((i2 & 14) == 4) | hmlVarC.F(dpirVar) | hmlVarC.F(view);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (zD || objS == hmk.a) {
                igrVar2 = igrVar;
                cudt cudtVar = new cudt(jpbVar, igrVar2, dpirVar, view, null);
                hmwVar.af(cudtVar);
                objS = cudtVar;
            } else {
                igrVar2 = igrVar;
            }
            hmwVar.ab();
            hob.g(jpbVar, (fdat) objS, hmlVarC);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: cudl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    cudw.b(igrVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final cudh cudhVar, hml hmlVar, final int i) {
        int i2;
        hsf hsfVar;
        boolean z;
        int i3;
        igr igrVar;
        cudg cudgVar;
        boolean z2;
        ico icoVar;
        ics icsVarA;
        ics icsVarA2;
        dpjd dpjdVarF;
        int i4 = i & 6;
        hml hmlVarC = hmlVar.c(-754392025);
        if (i4 == 0) {
            i2 = i | (true != ((i & 8) == 0 ? hmlVarC.D(cudhVar) : hmlVarC.F(cudhVar)) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hsf hsfVarA = hro.a(cudhVar.a, hmlVarC);
            hsf hsfVarA2 = hro.a(cudhVar.b, hmlVarC);
            hsf hsfVarA3 = hro.a(cudhVar.c, hmlVarC);
            dloh dlohVar = e(hsfVarA2).a;
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new igr();
                hmwVar.af(objS);
            }
            igr igrVar2 = (igr) objS;
            hmwVar.ab();
            cudg cudgVar2 = cudhVar.d;
            boolean z3 = cudgVar2.a;
            if (z3) {
                hmlVarC.v(1471679129);
                final dpir dpirVar = (dpir) hmlVarC.e(dpjg.a);
                hmlVarC.v(1849434622);
                z = true;
                Object objS2 = hmwVar.S();
                if (objS2 == obj) {
                    if (dpirVar == null || (dpjdVarF = dpirVar.f()) == null) {
                        dpjdVarF = dpjd.d;
                    }
                    hpl hplVar = new hpl(dpjdVarF, hsi.a);
                    hmwVar.af(hplVar);
                    objS2 = hplVar;
                }
                final hox hoxVar = (hox) objS2;
                hmwVar.ab();
                Object objE = hmlVarC.e(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                hmlVarC.v(-1633490746);
                boolean zF = hmlVarC.F(dpirVar);
                hsfVar = hsfVarA;
                Object objS3 = hmwVar.S();
                if (zF || objS3 == obj) {
                    objS3 = new fdap() { // from class: cudm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            ((hny) obj2).getClass();
                            cudu cuduVar = new cudu(hoxVar);
                            dpir dpirVar2 = dpirVar;
                            if (dpirVar2 != null) {
                                dpirVar2.l(cuduVar);
                            }
                            return new cudv(dpirVar2, cuduVar);
                        }
                    };
                    hmwVar.af(objS3);
                }
                hmwVar.ab();
                hob.c(objE, (fdap) objS3, hmlVarC);
                if (e(hsfVarA2).b && ((dpjd) hoxVar.a()) != dpjd.a) {
                    hmlVarC.v(1472711894);
                    a(dlohVar.b, hmlVarC, 0);
                    hmwVar.ab();
                }
                hmwVar.ab();
                i3 = 0;
            } else {
                hsfVar = hsfVarA;
                z = true;
                hmlVarC.v(1472826563);
                if (e(hsfVarA2).b) {
                    hmlVarC.v(1473757462);
                    i3 = 0;
                    a(dlohVar.b, hmlVarC, 0);
                    hmwVar.ab();
                } else {
                    i3 = 0;
                }
                hmwVar.ab();
            }
            ico icoVar2 = ics.e;
            ecq ecqVar = ecr.c;
            ibx ibxVar = ibw.j;
            ixm ixmVarA = edl.a(ecqVar, ibxVar, hmlVarC, i3);
            int iA = cudi.a(hmg.b(hmlVarC));
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icoVar2);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar);
            fdat fdatVar2 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar2);
            fdat fdatVar3 = jbb.f;
            if (hmwVar.z) {
                igrVar = igrVar2;
            } else {
                igrVar = igrVar2;
                if (!fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                }
                fdat fdatVar4 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar4);
                hmlVarC.v(369923656);
                if (!z3) {
                    if ((!e(hsfVarA2).b) && (hmlVarC.e(aidp.a) == aidm.b ? z : false)) {
                        cudgVar = cudgVar2;
                        z2 = z;
                    } else {
                        cudgVar = cudgVar2;
                        z2 = false;
                    }
                    hmwVar.ab();
                    cudg cudgVar3 = cudgVar;
                    igr igrVar3 = igrVar;
                    dlor.c(dlohVar, null, null, null, z2, null, hmlVarC, 0, 46);
                    hmlVarC.v(369931147);
                    if (cudgVar3.b) {
                        icoVar = icoVar2;
                        icsVarA = dkl.a(efy.j(icoVar2, 12.0f, 0.0f, 12.0f, 8.0f, 2), dljt.a(hmlVarC).F, glz.c(hmlVarC).e);
                    } else {
                        icoVar = icoVar2;
                        icsVarA = icoVar;
                    }
                    hmwVar.ab();
                    ixm ixmVarA2 = edl.a(ecqVar, ibxVar, hmlVarC, 0);
                    int iA2 = cudi.a(hmg.b(hmlVarC));
                    hxi hxiVarAk2 = hmwVar.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarA);
                    hmlVarC.x();
                    if (hmwVar.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    hsk.b(hmlVarC, ixmVarA2, fdatVar);
                    hsk.b(hmlVarC, hxiVarAk2, fdatVar2);
                    if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                        Integer numValueOf = Integer.valueOf(iA2);
                        hmwVar.af(numValueOf);
                        hmlVarC.h(numValueOf, fdatVar3);
                    }
                    hsk.b(hmlVarC, icsVarB2, fdatVar4);
                    hmlVarC.v(100481321);
                    if (cudgVar3.c) {
                        hmlVarC.v(1849434622);
                        Object objS4 = hmwVar.S();
                        if (objS4 == obj) {
                            objS4 = new fdap() { // from class: cudn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj2) {
                                    MotionEvent motionEvent = (MotionEvent) obj2;
                                    motionEvent.getClass();
                                    cezn.a.b(motionEvent);
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(objS4);
                        }
                        hmwVar.ab();
                        icsVarA2 = isx.a(icoVar, (fdap) objS4);
                    } else {
                        icsVarA2 = icoVar;
                    }
                    hmwVar.ab();
                    djkd.f(d(hsfVar).a, icsVarA2, igrVar3, hmlVarC, 384);
                    cuck.a((cucx) hsfVarA3.a(), hmlVarC, 0);
                    hmlVarC.n();
                    cuak.a(d(hsfVar).b, hmlVarC, 0);
                    hmlVarC.n();
                    b(igrVar3, hmlVarC, 6);
                }
            }
            Integer numValueOf2 = Integer.valueOf(iA);
            hmwVar.af(numValueOf2);
            hmlVarC.h(numValueOf2, fdatVar3);
            fdat fdatVar42 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar42);
            hmlVarC.v(369923656);
            if (!z3) {
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: cudo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    int i5 = i;
                    cudw.c(cudhVar, (hml) obj2, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final cuce d(hsf hsfVar) {
        return (cuce) hsfVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final cuci e(hsf hsfVar) {
        return (cuci) hsfVar.a();
    }
}
