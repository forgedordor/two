package defpackage;

import j$.util.Optional;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqhx implements cqhp {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/connectivity/TachyonSatelliteNetworkStateUpdater");
    private final fcsu b;
    private final awzf c;
    private final cfrc d;
    private final awyu e;
    private final dggw f;
    private final ahms g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqhx(fcsu fcsuVar, ahms ahmsVar, awzf awzfVar, cfrc cfrcVar, awyu awyuVar, dggw dggwVar) {
        fcsuVar.getClass();
        ahmsVar.getClass();
        awzfVar.getClass();
        cfrcVar.getClass();
        awyuVar.getClass();
        dggwVar.getClass();
        this.b = fcsuVar;
        this.g = ahmsVar;
        this.c = awzfVar;
        this.d = cfrcVar;
        this.e = awyuVar;
        this.f = dggwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        if (r2.v((java.lang.String) r9.get()) != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cqhp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(axcm axcmVar, felf felfVar, fcxy fcxyVar) throws Throwable {
        cqhw cqhwVar;
        axcm axcmVar2;
        felf felfVar2;
        if (fcxyVar instanceof cqhw) {
            cqhwVar = (cqhw) fcxyVar;
            int i = cqhwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqhwVar.c = i - Integer.MIN_VALUE;
            } else {
                cqhwVar = new cqhw(this, fcxyVar);
            }
        }
        Object objG = cqhwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cqhwVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            awzf awzfVar = this.c;
            cqhwVar.d = axcmVar;
            cqhwVar.e = felfVar;
            cqhwVar.c = 1;
            objG = awzfVar.g(axcmVar, cqhwVar);
            if (objG != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            felfVar2 = cqhwVar.e;
            axcmVar2 = cqhwVar.d;
            fctl.b(objG);
            objG.getClass();
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/connectivity/TachyonSatelliteNetworkStateUpdater", "updateStateOnServer", 71, "TachyonSatelliteNetworkStateUpdater.kt")).I("Executed NetworkTransition RPC for token: %s, transitioning to: %s, response: %s", axcmVar2, felfVar2.name(), (ezvw) objG);
            return fctx.a;
        }
        felfVar = cqhwVar.e;
        axcmVar = cqhwVar.d;
        fctl.b(objG);
        awxn awxnVar = (awxn) objG;
        awxl awxlVarA = awxnVar.a();
        awxl awxlVar = awxl.a;
        if (awxlVarA != awxlVar) {
            Objects.toString(axcmVar);
            throw new IllegalStateException("Address type is not Phone for MyIdentity: ".concat(String.valueOf(axcmVar)));
        }
        awyv awyvVarA = this.e.a(awxnVar);
        dggw dggwVar = this.f;
        Optional optionalC = awyvVarA.c();
        optionalC.getClass();
        if (!optionalC.isPresent()) {
            ekhx<Integer> ekhxVarA = awyvVarA.a();
            ekhxVarA.getClass();
            if (!ekhxVarA.isEmpty()) {
                for (Integer num : ekhxVarA) {
                    num.getClass();
                    if (dggwVar.w(num.intValue())) {
                        cfrc cfrcVar = this.d;
                        if (awyvVarA.a.a() != awxlVar) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        alqm alqmVarB = cfrcVar.a.a(awyvVarA).b();
                        if (alqmVarB == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        Optional optionalE = alqmVarB.e();
                        optionalE.getClass();
                        if (!optionalE.isPresent()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        aubp aubpVarB = aubp.b(((aubq) optionalE.get()).c);
                        if (aubpVarB == null) {
                            aubpVarB = aubp.UNKNOWN_TYPE;
                        }
                        if (!aubpVarB.equals(aubp.PHONE)) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        cfen cfenVar = new cfen((fdjx) this.g.a.a.a.m.b(), felfVar, axcmVar, new cfre(((aubq) optionalE.get()).d));
                        ekrw ekrwVarH2 = a.h();
                        ekrwVarH2.X(eksq.a, "BugleSatellite");
                        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/util/connectivity/TachyonSatelliteNetworkStateUpdater", "updateStateOnServer", 61, "TachyonSatelliteNetworkStateUpdater.kt")).I("Executing NetworkTransition RPC for token: %s, transitioning to: %s. RPC RequestId: %s", axcmVar, felfVar.name(), cfenVar.b);
                        eiju eijuVarA = ((cemk) this.b.b()).a(cfenVar);
                        cqhwVar.d = axcmVar;
                        cqhwVar.e = felfVar;
                        cqhwVar.c = 2;
                        objG = fdxs.c(eijuVarA, cqhwVar);
                        if (objG != fcylVar) {
                            felf felfVar3 = felfVar;
                            axcmVar2 = axcmVar;
                            felfVar2 = felfVar3;
                            objG.getClass();
                            ekrw ekrwVarH3 = a.h();
                            ekrwVarH3.X(eksq.a, "BugleSatellite");
                            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/util/connectivity/TachyonSatelliteNetworkStateUpdater", "updateStateOnServer", 71, "TachyonSatelliteNetworkStateUpdater.kt")).I("Executed NetworkTransition RPC for token: %s, transitioning to: %s, response: %s", axcmVar2, felfVar2.name(), (ezvw) objG);
                            return fctx.a;
                        }
                        return fcylVar;
                    }
                }
            }
            ekrw ekrwVarH4 = a.h();
            ekrwVarH4.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/util/connectivity/TachyonSatelliteNetworkStateUpdater", "updateStateOnServer", 52, "TachyonSatelliteNetworkStateUpdater.kt")).t("RCS is not enabled, skip updating state on server for token: %s", axcmVar);
            return fctx.a;
        }
    }
}
