package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cljk implements clji {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/dunestar/periodpull/CheckCarrierHelperImpl");
    private final fcsu b;
    private final crny c;
    private final ewto d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cljk(fcsu fcsuVar, crny crnyVar, ewto ewtoVar) {
        fcsuVar.getClass();
        crnyVar.getClass();
        this.b = fcsuVar;
        this.c = crnyVar;
        this.d = ewtoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.clji
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cljj cljjVar;
        String strT;
        if (fcxyVar instanceof cljj) {
            cljjVar = (cljj) fcxyVar;
            int i = cljjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cljjVar.c = i - Integer.MIN_VALUE;
            } else {
                cljjVar = new cljj(this, fcxyVar);
            }
        }
        Object objU = cljjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cljjVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objU);
                cmlb cmlbVar = (cmlb) this.b.b();
                cljjVar.c = 1;
                objU = cmlbVar.u();
                if (objU == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objU);
            }
            Iterator it = ((Set) objU).iterator();
            while (it.hasNext()) {
                cmmh cmmhVar = (cmmh) it.next();
                try {
                    crny crnyVar = this.c;
                    strT = crnyVar.g().t(crnyVar.h(cmmhVar.d).D());
                } catch (Exception e) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSatellite");
                    ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/periodpull/CheckCarrierHelperImpl", "isCarrierEnabledForPullMessages", 44, "CheckCarrierHelperImpl.kt")).q("Failed to get mccMncString for simSubscriptionInfo");
                }
                if (this.d.b.contains(strT)) {
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleSatellite");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/periodpull/CheckCarrierHelperImpl", "isCarrierEnabledForPullMessages", 40, "CheckCarrierHelperImpl.kt")).t("Carrier %s in list, return true", strT);
                    return true;
                }
                continue;
            }
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/periodpull/CheckCarrierHelperImpl", "isCarrierEnabledForPullMessages", 48, "CheckCarrierHelperImpl.kt")).q("No carrier in list, return false");
            return false;
        } catch (Exception e2) {
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleSatellite");
            ((ekrd) ((ekrd) ekrwVarJ2).g(e2).h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/periodpull/CheckCarrierHelperImpl", "isCarrierEnabledForPullMessages", 51, "CheckCarrierHelperImpl.kt")).q("Failed to get active sim subscription infos.");
            return false;
        }
    }
}
