package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckkm extends cayv {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/FiMultiSyncGrpcHandler");
    private final fdjx b;
    private final cjxi c;
    private final fcsu d;
    private final fcsu e;
    private final ckkt f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckkm(fdjx fdjxVar, ckkt ckktVar, cjxi cjxiVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fdjxVar.getClass();
        cjxiVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fdjxVar;
        this.f = ckktVar;
        this.c = cjxiVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0017 A[PHI: r0
      0x0017: PHI (r0v2 int) = (r0v1 int), (r0v3 int) binds: [B:5:0x0009, B:9:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void l(String str, dbfp dbfpVar) {
        int iOrdinal = dbfpVar.ordinal();
        int i = 2;
        if (iOrdinal != 1) {
            int i2 = 3;
            if (iOrdinal != 2) {
                i = 4;
                if (iOrdinal != 3) {
                    i2 = 5;
                    i = iOrdinal != 4 ? iOrdinal != 5 ? 7 : 6 : i2;
                }
            }
        }
        ((ckkx) this.d.b()).b(str, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.b(caze.WORKMANAGER_ONLY);
        caxzVarL.f(pza.a);
        caxzVarL.g(((Long) dfpi.t().a.as.a()).longValue() * 1000);
        caxzVarL.c(((Integer) dfpi.t().a.at.a()).intValue());
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("FiMultiSyncGrpcHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = ckko.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final String f() {
        return "fi_multi_sync_grpc_queue";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ckko ckkoVar = (ckko) evuhVar;
        ckkoVar.getClass();
        return auvw.c(this.b, fcyi.a, fdjz.a, new ckkl(this, ckkoVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:66:0x0024 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v0, resolved type: ckkm */
    /* JADX DEBUG: Multi-variable search result rejected for r12v0, resolved type: ckko */
    /* JADX DEBUG: Multi-variable search result rejected for r12v1, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(final ckko ckkoVar, fcxy fcxyVar) {
        ckkk ckkkVar;
        if (fcxyVar instanceof ckkk) {
            ckkkVar = (ckkk) fcxyVar;
            int i = ckkkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckkkVar.c = i - Integer.MIN_VALUE;
            } else {
                ckkkVar = new ckkk(this, fcxyVar);
            }
        }
        Object objB = ckkkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ckkkVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                ekrg ekrgVar = a;
                ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/FiMultiSyncGrpcHandler", "handleFiMultiSyncGrpcInternal", 82, "FiMultiSyncGrpcHandler.kt")).q("Handling FiMultiSyncGrpc Work.");
                String str = ckkoVar.c;
                str.getClass();
                if (!((dflo) this.e.b()).a()) {
                    ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/FiMultiSyncGrpcHandler", "handleFiMultiSyncGrpcInternal", 85, "FiMultiSyncGrpcHandler.kt")).q("Feature Flag is off, skipping FiMultiSyncGrpc Work.");
                    return cbcw.i();
                }
                ckkx ckkxVar = (ckkx) this.d.b();
                eoby eobyVar = (eoby) eobz.a.createBuilder();
                eobyVar.getClass();
                eocg eocgVar = (eocg) eoch.a.createBuilder();
                eocgVar.getClass();
                eocb eocbVar = (eocb) eocc.a.createBuilder();
                eocbVar.getClass();
                evsn evsnVarBuild = eocbVar.build();
                evsnVarBuild.getClass();
                eocgVar.copyOnWrite();
                eoch eochVar = (eoch) eocgVar.instance;
                eochVar.c = (eocc) evsnVarBuild;
                eochVar.b = 2;
                eoca.b(eoci.a(eocgVar), eobyVar);
                ckkxVar.a(eoca.a(eobyVar), str);
                ckkt ckktVar = this.f;
                ckkkVar.d = str;
                ckkkVar.c = 1;
                ((ekrd) ckkt.a.h().h("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/TychoGrpcClientImpl", "getMultiDeviceIntegrationStatus", 33, "TychoGrpcClientImpl.kt")).q("About to Make gRPC to Tycho's OnDeviceServer to get Fi Multi Sync Status");
                Object objB2 = ckktVar.b.b();
                objB2.getClass();
                dbft dbftVar = new dbft((fbnd) objB2, fbnc.a);
                dbfl dbflVar = (dbfl) dbfm.a.createBuilder();
                dbflVar.getClass();
                dbflVar.copyOnWrite();
                dbfm dbfmVar = (dbfm) dbflVar.instance;
                dbfmVar.b |= 1;
                dbfmVar.c = str;
                evsn evsnVarBuild2 = dbflVar.build();
                evsnVarBuild2.getClass();
                objB = dbftVar.b((dbfm) evsnVarBuild2, new fbrg(), ckkkVar);
                ckkoVar = str;
                if (objB == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str2 = ckkkVar.d;
                fctl.b(objB);
                ckkoVar = str2;
            }
            dbfp dbfpVarB = dbfp.b(((dbfq) objB).b);
            if (dbfpVarB == null) {
                dbfpVarB = dbfp.MULTI_DEVICE_INTEGRATION_STATUS_UNSPECIFIED;
            }
            dbfpVarB.getClass();
            int iOrdinal = dbfpVarB.ordinal();
            if (iOrdinal == 1) {
                ((ekrd) a.j().h("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/FiMultiSyncGrpcHandler", "handleMultiDeviceIntegrationStatusResponse", 120, "FiMultiSyncGrpcHandler.kt")).t("MultiDeviceIntegrationStatus response: %s, request will not be re-tried", dbfpVarB.name());
                l(ckkoVar, dbfpVarB);
                return cbcw.i();
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3 || iOrdinal == 4) {
                    ((ekrd) a.h().h("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/FiMultiSyncGrpcHandler", "handleMultiDeviceIntegrationStatusResponse", 112, "FiMultiSyncGrpcHandler.kt")).t("MultiDeviceIntegrationStatus response: %s", dbfpVarB.name());
                    cjxi cjxiVar = this.c;
                    int iOrdinal2 = dbfpVarB.ordinal();
                    final cjqo cjqoVar = iOrdinal2 != 3 ? iOrdinal2 != 4 ? cjqo.FI_MULTI_SYNC_STATUS_UNSPECIFIED : cjqo.FI_MULTI_SYNC_STATUS_DISABLED : cjqo.FI_MULTI_SYNC_STATUS_ENABLED;
                    cjxiVar.d.m(new ejvr() { // from class: cjwz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            cjub cjubVar = (cjub) ((cjuu) obj).toBuilder();
                            String str3 = ckkoVar;
                            str3.getClass();
                            cjqo cjqoVar2 = cjqoVar;
                            cjqoVar2.getClass();
                            cjubVar.copyOnWrite();
                            cjuu cjuuVar = (cjuu) cjubVar.instance;
                            evub evubVar = cjuuVar.t;
                            if (!evubVar.b) {
                                cjuuVar.t = evubVar.a();
                            }
                            new evtf(cjuuVar.t, cjuu.v).put(str3, cjqoVar2);
                            return (cjuu) cjubVar.build();
                        }
                    });
                    l(ckkoVar, dbfpVarB);
                    return cbcw.i();
                }
                if (iOrdinal != 5) {
                    ((ekrd) a.j().h("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/FiMultiSyncGrpcHandler", "handleMultiDeviceIntegrationStatusResponse", 139, "FiMultiSyncGrpcHandler.kt")).t("Unexpected MultiDeviceIntegrationStatus response: %s", dbfpVarB);
                    l(ckkoVar, dbfpVarB);
                    return cbcw.i();
                }
            }
            ((ekrd) a.h().h("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/FiMultiSyncGrpcHandler", "handleMultiDeviceIntegrationStatusResponse", 131, "FiMultiSyncGrpcHandler.kt")).t("MultiDeviceIntegrationStatus response: %s, request will be re-tried unless the limit is reached", dbfpVarB.name());
            l(ckkoVar, dbfpVarB);
            return cbcw.m();
        } catch (Exception e) {
            ((ckkx) this.d.b()).b(ckkoVar, 8);
            if ((e instanceof ExecutionException) || (e instanceof InterruptedException) || (e instanceof CancellationException)) {
                ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/FiMultiSyncGrpcHandler", "handleExceptionInResponse", 153, "FiMultiSyncGrpcHandler.kt")).q("getMultiDeviceIntegrationStatus failed. Request will be re-tried unless the limit is reached");
            } else if (e instanceof TimeoutException) {
                ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/FiMultiSyncGrpcHandler", "handleExceptionInResponse", 161, "FiMultiSyncGrpcHandler.kt")).q("getMultiDeviceIntegrationStatus timed out. Request will be re-tried unless the limit is reached");
            } else {
                ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/apps/messaging/shared/rcsprovisioning/tychogrpc/FiMultiSyncGrpcHandler", "handleExceptionInResponse", 169, "FiMultiSyncGrpcHandler.kt")).q("getMultiDeviceIntegrationStatus unknown communication exception. Request will be re-tried unless the limit is reached");
            }
            return cbcw.m();
        }
    }
}
