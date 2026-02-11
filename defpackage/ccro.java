package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccro {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/logging/MlsMetricsCollector");
    public final fdjx a;
    private final ccpm c;
    private final arnx d;
    private final ahmf e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccro(fdjx fdjxVar, awzf awzfVar, ccpm ccpmVar, ahmf ahmfVar, apwn apwnVar, arnx arnxVar) {
        fdjxVar.getClass();
        awzfVar.getClass();
        ccpmVar.getClass();
        ahmfVar.getClass();
        apwnVar.getClass();
        this.a = fdjxVar;
        this.c = ccpmVar;
        this.e = ahmfVar;
        this.d = arnxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
    
        if (r12 != r1) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0087 -> B:35:0x008a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        ccrm ccrmVar;
        Iterator it;
        Iterator it2;
        Iterator it3;
        if (fcxyVar instanceof ccrm) {
            ccrmVar = (ccrm) fcxyVar;
            int i = ccrmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccrmVar.d = i - Integer.MIN_VALUE;
            } else {
                ccrmVar = new ccrm(this, fcxyVar);
            }
        }
        Object objE = ccrmVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ccrmVar.d;
        if (i2 == 0) {
            fctl.b(objE);
            return !((eoth) ((arnc) this.d).a.b()).a("bugle.log_mls_provisioning_state_in_daily_metrics") ? elyq.UNKNOWN_PROVISIONING_STATE : elyq.DISABLED;
        }
        if (i2 == 1) {
            fctl.b(objE);
            it = ((Iterable) objE).iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = ccrmVar.a;
                fctl.b(objE);
                it3 = obj;
                if (((Boolean) objE).booleanValue()) {
                    ekrw ekrwVarH = b.h();
                    ekrwVarH.X(eksq.a, "BugleE2eeMls");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/logging/MlsMetricsCollector", "collectMlsProvisioningState", 59, "MlsMetricsCollector.kt")).q("MLS is provisioned on at least one identity");
                    return elyq.PROVISIONED;
                }
                ekrw ekrwVarH2 = b.h();
                ekrwVarH2.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/e2ee/mls/logging/MlsMetricsCollector", "collectMlsProvisioningState", 62, "MlsMetricsCollector.kt")).q("MLS is not provisioned on identity");
                it = it3;
                if (it.hasNext()) {
                    ekrw ekrwVarH3 = b.h();
                    ekrwVarH3.X(eksq.a, "BugleE2eeMls");
                    ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/e2ee/mls/logging/MlsMetricsCollector", "collectMlsProvisioningState", 65, "MlsMetricsCollector.kt")).q("No MLS provisioned");
                    return elyq.NOT_PROVISIONED;
                }
                awxn awxnVar = (awxn) it.next();
                ccpm ccpmVar = this.c;
                axcm axcmVarB = awxnVar.b();
                ccrmVar.a = it;
                ccrmVar.d = 2;
                Object objB = ccpmVar.b(axcmVarB, ccrmVar);
                if (objB != fcylVar) {
                    it2 = it;
                    objE = objB;
                    ccil ccilVarA = this.e.a(((ccpl) objE).b(), 4);
                    ccrmVar.a = it2;
                    ccrmVar.d = 3;
                    objE = ccilVarA.e(ccrmVar);
                    it3 = it2;
                }
                return fcylVar;
            }
            Object obj2 = ccrmVar.a;
            try {
                fctl.b(objE);
                it2 = obj2;
                ccil ccilVarA2 = this.e.a(((ccpl) objE).b(), 4);
                ccrmVar.a = it2;
                ccrmVar.d = 3;
                objE = ccilVarA2.e(ccrmVar);
                it3 = it2;
            } catch (ccot e) {
                ekrw ekrwVarI = b.i();
                ekrwVarI.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/logging/MlsMetricsCollector", "collectMlsProvisioningState", 46, "MlsMetricsCollector.kt")).q("Empty MLS identity when collecting provisioning state.");
                return elyq.ERROR;
            } catch (IllegalArgumentException e2) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ((ekrd) ekrwVarJ).g(e2).h("com/google/android/apps/messaging/shared/e2ee/mls/logging/MlsMetricsCollector", "collectMlsProvisioningState", 52, "MlsMetricsCollector.kt")).q("Invalid my identity when collecting provisioning state.");
                return elyq.ERROR;
            }
        }
    }
}
