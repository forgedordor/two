package defpackage;

import android.app.Activity;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wbi {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List a(hsf hsfVar) {
        return (List) hsfVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final dplv dplvVar, final ics icsVar, wel welVar, hml hmlVar, final int i) {
        int i2;
        final wel welVar2;
        hmw hmwVar;
        hpx hpxVarL;
        icsVar.getClass();
        hml hmlVarC = hmlVar.c(-416580864);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.F(dplvVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != ((i & 512) == 0 ? hmlVarC.D(welVar) : hmlVarC.F(welVar)) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.v(1849434622);
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS = hmwVar2.S();
            Object obj = hmk.a;
            if (objS == obj) {
                objS = new hph(0);
                hmwVar2.af(objS);
            }
            hri hriVar = (hri) objS;
            hmwVar2.ab();
            fdvc fdvcVar = welVar.c;
            final hsf hsfVarB = hsb.b(fdvcVar, fcvo.a, null, hmlVarC, 2);
            hmlVarC.v(-902233423);
            boolean zA = wem.a(welVar, hmlVarC);
            hmwVar2.ab();
            if (!zA) {
                if (a(hsfVarB).isEmpty()) {
                    welVar2 = welVar;
                    hmlVarC.v(-902171384);
                    hmlVarC.v(306905591);
                    ((List) hro.a(fdvcVar, hmlVarC).a()).isEmpty();
                    hmwVar2.ab();
                    hmwVar2.ab();
                    ekrw ekrwVarJ = weo.a.j();
                    ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/directsend/DirectSendContentUiKt", "DirectSendContentUi", 104, "DirectSendContentUi.kt")).q("Nothing to render from DirectSendContentUi");
                } else {
                    hmlVarC.v(2096243032);
                    int iE = fcva.e(a(hsfVarB));
                    final List listA = a(hsfVarB);
                    listA.getClass();
                    hmlVarC.v(-827883366);
                    int i3 = fddu.i(iE, 0, listA.isEmpty() ? 0 : fcva.e(listA));
                    hmlVarC.v(5004770);
                    boolean zF = hmlVarC.F(listA);
                    Object objS2 = hmwVar2.S();
                    if (zF || objS2 == obj) {
                        objS2 = new fdae() { // from class: dppi
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return Integer.valueOf(listA.size());
                            }
                        };
                        hmwVar2.af(objS2);
                    }
                    hmwVar2.ab();
                    etv etvVarB = eua.b(i3, (fdae) objS2, hmlVarC, 2);
                    hmwVar2.ab();
                    Integer numValueOf = Integer.valueOf(a(hsfVarB).size());
                    hmlVarC.v(-1746271574);
                    boolean zD = hmlVarC.D(hsfVarB) | hmlVarC.D(etvVarB);
                    Object objS3 = hmwVar2.S();
                    if (zD || objS3 == obj) {
                        objS3 = new wbg(etvVarB, hriVar, hsfVarB, null);
                        hmwVar2.af(objS3);
                    }
                    hmwVar2.ab();
                    hob.g(numValueOf, (fdat) objS3, hmlVarC);
                    welVar2 = welVar;
                    dppw.a(dplvVar, a(hsfVarB), etvVarB, false, false, dplvVar.d(icsVar, hmlVarC), null, null, false, null, null, hmlVarC, i2 & 14, 0, 4056);
                    hox hoxVar = welVar2.b;
                    List listA2 = a(hsfVarB);
                    hmlVarC.v(5004770);
                    boolean zD2 = hmlVarC.D(hsfVarB);
                    Object objS4 = hmwVar2.S();
                    if (zD2 || objS4 == obj) {
                        objS4 = new fdae() { // from class: wbc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fcva.T(wbi.a(hsfVarB));
                            }
                        };
                        hmwVar = hmwVar2;
                        hmwVar.af(objS4);
                    } else {
                        hmwVar = hmwVar2;
                    }
                    hmwVar.ab();
                    dpqq.a(hoxVar, etvVarB, listA2, (fdae) objS4, hmlVarC, 0);
                    hmwVar.ab();
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: wbd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj2, Object obj3) {
                            ((Integer) obj3).intValue();
                            dplv dplvVar2 = dplvVar;
                            ics icsVar2 = icsVar;
                            int i4 = i;
                            wbi.b(dplvVar2, icsVar2, welVar2, (hml) obj2, hpy.a(i4 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            hmlVarC.v(2095573990);
            dpip.b(hmlVarC, 0);
            wat watVar = welVar.f;
            ics icsVarG = icj.g(joj.a(icsVar, "DirectSend:Camera"), new ehq());
            fdpl fdplVar = watVar.b;
            dmlr.a(icsVarG, fdplVar, hmlVarC, 0, 0);
            c(hmlVarC, 0);
            welVar.b.b(new dpqk((dmoz) hsb.b(fdplVar, null, null, hmlVarC, 2).a(), 0.0f, null));
            hmwVar2.ab();
        }
        welVar2 = welVar;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(hml hmlVar, int i) {
        final Activity activityB;
        hmw hmwVar;
        Object objS;
        Object obj;
        final int iIntValue;
        boolean zF;
        Object objS2;
        final int i2;
        hml hmlVarC = hmlVar.c(-381327225);
        if (i == 0) {
            i2 = 0;
            if (hmlVarC.I()) {
                hmlVarC.s();
            } else {
                i = 0;
                Context context = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
                activityB = dpgx.b(context);
                hmlVarC.v(1849434622);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                obj = hmk.a;
                if (objS == obj) {
                    objS = Integer.valueOf(activityB.getRequestedOrientation());
                    hmwVar.af(objS);
                }
                iIntValue = ((Number) objS).intValue();
                hmwVar.ab();
                hmlVarC.v(-1633490746);
                zF = hmlVarC.F(activityB);
                objS2 = hmwVar.S();
                if (!zF || objS2 == obj) {
                    objS2 = new fdap() { // from class: wbe
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            ((hny) obj2).getClass();
                            Activity activity = activityB;
                            activity.setRequestedOrientation(1);
                            return new wbh(activity, iIntValue);
                        }
                    };
                    hmwVar.af(objS2);
                }
                hmwVar.ab();
                hob.c(context, (fdap) objS2, hmlVarC);
                i2 = i;
            }
        } else {
            Context context2 = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
            activityB = dpgx.b(context2);
            hmlVarC.v(1849434622);
            hmwVar = (hmw) hmlVarC;
            objS = hmwVar.S();
            obj = hmk.a;
            if (objS == obj) {
            }
            iIntValue = ((Number) objS).intValue();
            hmwVar.ab();
            hmlVarC.v(-1633490746);
            zF = hmlVarC.F(activityB);
            objS2 = hmwVar.S();
            if (!zF) {
                objS2 = new fdap() { // from class: wbe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        ((hny) obj2).getClass();
                        Activity activity = activityB;
                        activity.setRequestedOrientation(1);
                        return new wbh(activity, iIntValue);
                    }
                };
                hmwVar.af(objS2);
                hmwVar.ab();
                hob.c(context2, (fdap) objS2, hmlVarC);
                i2 = i;
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: wbf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    wbi.c((hml) obj2, hpy.a(i2 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
