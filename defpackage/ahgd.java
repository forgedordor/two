package defpackage;

import androidx.car.app.model.Alert;
import com.google.android.ims.rcs.singleregistration.SingleRegistrationVendorImsServiceResult;
import com.google.android.rcs.client.provisioning.singleregistration.SingleRegistrationVendorImsService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.BiFunction;

/* compiled from: PG */
@Deprecated
/* loaded from: classes2.dex */
public final class ahgd extends cayv {
    public final dggj b;
    private final eosd d;
    private final crru e;
    private final BiFunction f;
    private final boolean g;
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/rcsprovisioning/singleregistration/workhandler/VendorImsCallWorkItemHandler");
    static final cczv a = cdag.e(cdag.b, "vendor_ims_service_call_retry_delay_seconds", 10);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahgd(eosd eosdVar, BiFunction biFunction, crru crruVar, dggj dggjVar, fcsu fcsuVar) {
        this.d = eosdVar;
        this.f = biFunction;
        this.e = crruVar;
        this.b = dggjVar;
        this.g = ((arhf) fcsuVar.b()).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cbcw k(Exception exc) {
        dhja.i(exc, "[SR]: %s was raised while waiting to connect to SingleRegistrationVendorImsService.", exc.getClass().getSimpleName());
        return cbcw.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.b(caze.WAKELOCK);
        caxzVarL.c(Alert.DURATION_SHOW_INDEFINITELY);
        caxzVarL.f(pza.b);
        caxzVarL.g(((Integer) a.e()).intValue());
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("VendorImsCallWorkItemHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return ahfu.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    protected final /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ahfu ahfuVar = (ahfu) evuhVar;
        if (this.g) {
            ekrw ekrwVarI = c.i();
            ekrwVarI.X(eksq.a, "BugleRcsJibe");
            ekrd ekrdVar = (ekrd) ekrwVarI;
            ekrdVar.V(10, TimeUnit.MINUTES);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/rcsprovisioning/singleregistration/workhandler/VendorImsCallWorkItemHandler", "processPendingWorkItemAsync", 112, "VendorImsCallWorkItemHandler.java")).q("VendorImsCallWorkItemHandler#processPendingWorkItemAsync is deprecated, do not remove unless this is never logged to primes-crash");
            return eijx.e(cbcw.l(new UnsupportedOperationException("Single-Registration Vendor IMS Jibe Connection is deprecated.")));
        }
        ewjo ewjoVarB = ewjo.b(ahfuVar.d);
        if (ewjoVarB == null) {
            ewjoVarB = ewjo.OPERATION_TYPE_UNKNOWN;
        }
        final ahgc ahgcVar = ewjo.OPERATION_TYPE_SETUP_VENDOR_IMS.equals(ewjoVarB) ? new ahgc() { // from class: ahfw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ahgc
            public final SingleRegistrationVendorImsServiceResult a(SingleRegistrationVendorImsService singleRegistrationVendorImsService, int i) {
                return singleRegistrationVendorImsService.setupVendorIms(i);
            }
        } : new ahgc() { // from class: ahfx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ahgc
            public final SingleRegistrationVendorImsServiceResult a(SingleRegistrationVendorImsService singleRegistrationVendorImsService, int i) {
                return singleRegistrationVendorImsService.terminateVendorIms(i);
            }
        };
        final int i = ((caxm) cayyVar.a()).c;
        Integer numValueOf = Integer.valueOf(ahfuVar.c);
        ewjo ewjoVarB2 = ewjo.b(ahfuVar.d);
        if (ewjoVarB2 == null) {
            ewjoVarB2 = ewjo.OPERATION_TYPE_UNKNOWN;
        }
        dhja.c("[SR] Executing Vendor IMS call. subId: %d, operation: %s, runAttemptCount: %d", numValueOf, ewjoVarB2, Integer.valueOf(i));
        final int i2 = ahfuVar.c;
        ewjo ewjoVarB3 = ewjo.b(ahfuVar.d);
        if (ewjoVarB3 == null) {
            ewjoVarB3 = ewjo.OPERATION_TYPE_UNKNOWN;
        }
        final ewjo ewjoVar = ewjoVarB3;
        ewjm ewjmVarB = ewjm.b(ahfuVar.e);
        if (ewjmVarB == null) {
            ewjmVarB = ewjm.TRIGGER_UNKNOWN;
        }
        final ewjm ewjmVar = ewjmVarB;
        if (i2 < 0) {
            dhja.g("[SR]: invalid subscriptionId value. No retry expected.", new Object[0]);
            this.b.i(ewjoVar, ewjmVar, ewjk.FAILURE_REASON_INVALID_SUBSCRIPTION_ID, i);
            return eijx.e(cbcw.k());
        }
        eiju eijuVarA = this.e.a(this.f, SingleRegistrationVendorImsService.class);
        ejvr ejvrVar = new ejvr() { // from class: ahfy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:18:0x01dc A[Catch: efao -> 0x0243, TryCatch #0 {efao -> 0x0243, blocks: (B:3:0x0012, B:5:0x001c, B:18:0x01dc, B:20:0x01fd, B:22:0x0203, B:24:0x020f, B:26:0x0217, B:28:0x0223, B:7:0x0027, B:9:0x0031, B:10:0x00e2, B:12:0x00ea, B:13:0x00f3, B:15:0x00fd, B:16:0x01d3), top: B:33:0x0012 }] */
            /* JADX WARN: Removed duplicated region for block: B:20:0x01fd A[Catch: efao -> 0x0243, TryCatch #0 {efao -> 0x0243, blocks: (B:3:0x0012, B:5:0x001c, B:18:0x01dc, B:20:0x01fd, B:22:0x0203, B:24:0x020f, B:26:0x0217, B:28:0x0223, B:7:0x0027, B:9:0x0031, B:10:0x00e2, B:12:0x00ea, B:13:0x00f3, B:15:0x00fd, B:16:0x01d3), top: B:33:0x0012 }] */
            @Override // defpackage.ejvr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj) {
                int i3;
                ahgc ahgcVar2 = ahgcVar;
                ewjo ewjoVar2 = ewjoVar;
                ahgd ahgdVar = this.a;
                SingleRegistrationVendorImsService singleRegistrationVendorImsService = (SingleRegistrationVendorImsService) obj;
                int i4 = i2;
                ewjm ewjmVar2 = ewjmVar;
                int i5 = i;
                try {
                    SingleRegistrationVendorImsServiceResult singleRegistrationVendorImsServiceResultA = ahgcVar2.a(singleRegistrationVendorImsService, i4);
                    if (singleRegistrationVendorImsServiceResultA == null) {
                        ahgdVar.b.i(ewjoVar2, ewjmVar2, ewjk.FAILURE_REASON_UNKNOWN, i5);
                    } else if (singleRegistrationVendorImsServiceResultA.succeeded()) {
                        dggj dggjVar = ahgdVar.b;
                        ewig ewigVar = (ewig) ewih.a.createBuilder();
                        ewigVar.copyOnWrite();
                        ewih ewihVar = (ewih) ewigVar.instance;
                        ewihVar.f = 3;
                        ewihVar.b |= 2;
                        ewigVar.copyOnWrite();
                        ewih ewihVar2 = (ewih) ewigVar.instance;
                        ewihVar2.g = 2;
                        ewihVar2.b |= 4;
                        ewhh ewhhVar = (ewhh) ewhi.a.createBuilder();
                        ewji ewjiVar = (ewji) ewjp.a.createBuilder();
                        ewjiVar.copyOnWrite();
                        ewjp ewjpVar = (ewjp) ewjiVar.instance;
                        ewjpVar.c = ewjoVar2.d;
                        ewjpVar.b |= 1;
                        ewjiVar.copyOnWrite();
                        ewjp ewjpVar2 = (ewjp) ewjiVar.instance;
                        ewjpVar2.b |= 16;
                        ewjpVar2.g = i5;
                        ewjiVar.copyOnWrite();
                        ewjp ewjpVar3 = (ewjp) ewjiVar.instance;
                        ewjpVar3.b |= 2;
                        ewjpVar3.d = true;
                        ewjiVar.copyOnWrite();
                        ewjp ewjpVar4 = (ewjp) ewjiVar.instance;
                        ewjpVar4.h = ewjmVar2.l;
                        ewjpVar4.b |= 32;
                        ewhhVar.copyOnWrite();
                        ewhi ewhiVar = (ewhi) ewhhVar.instance;
                        ewjp ewjpVar5 = (ewjp) ewjiVar.build();
                        ewjpVar5.getClass();
                        ewhiVar.e = ewjpVar5;
                        ewhiVar.b |= 8;
                        ewigVar.copyOnWrite();
                        ewih ewihVar3 = (ewih) ewigVar.instance;
                        ewhi ewhiVar2 = (ewhi) ewhhVar.build();
                        ewhiVar2.getClass();
                        ewihVar3.d = ewhiVar2;
                        ewihVar3.c = 9;
                        ((dggg) dggjVar).h((ewih) ewigVar.build());
                    } else {
                        if (singleRegistrationVendorImsServiceResultA.getCode() != 28) {
                            ewjk ewjkVar = singleRegistrationVendorImsServiceResultA.b;
                            ewjk ewjkVar2 = ewjk.FAILURE_REASON_IMS_EXCEPTION;
                            if (ewjkVar.equals(ewjkVar2)) {
                                dggj dggjVar2 = ahgdVar.b;
                                ewgx ewgxVar = singleRegistrationVendorImsServiceResultA.a;
                                ewig ewigVar2 = (ewig) ewih.a.createBuilder();
                                ewigVar2.copyOnWrite();
                                ewih ewihVar4 = (ewih) ewigVar2.instance;
                                ewihVar4.f = 3;
                                ewihVar4.b |= 2;
                                ewigVar2.copyOnWrite();
                                ewih ewihVar5 = (ewih) ewigVar2.instance;
                                ewihVar5.g = 3;
                                ewihVar5.b |= 4;
                                ewhh ewhhVar2 = (ewhh) ewhi.a.createBuilder();
                                ewji ewjiVar2 = (ewji) ewjp.a.createBuilder();
                                ewjiVar2.copyOnWrite();
                                ewjp ewjpVar6 = (ewjp) ewjiVar2.instance;
                                i3 = 1;
                                ewjpVar6.c = ewjoVar2.d;
                                ewjpVar6.b |= 1;
                                ewjiVar2.copyOnWrite();
                                ewjp ewjpVar7 = (ewjp) ewjiVar2.instance;
                                ewjpVar7.b |= 16;
                                ewjpVar7.g = i5;
                                ewjiVar2.copyOnWrite();
                                ewjp ewjpVar8 = (ewjp) ewjiVar2.instance;
                                ewjpVar8.b |= 2;
                                ewjpVar8.d = false;
                                ewjiVar2.copyOnWrite();
                                ewjp ewjpVar9 = (ewjp) ewjiVar2.instance;
                                ewjpVar9.e = ewjkVar2.j;
                                ewjpVar9.b |= 4;
                                ewjiVar2.copyOnWrite();
                                ewjp ewjpVar10 = (ewjp) ewjiVar2.instance;
                                ewjpVar10.f = ewgxVar.e;
                                ewjpVar10.b |= 8;
                                ewjiVar2.copyOnWrite();
                                ewjp ewjpVar11 = (ewjp) ewjiVar2.instance;
                                ewjpVar11.h = ewjmVar2.l;
                                ewjpVar11.b |= 32;
                                ewhhVar2.copyOnWrite();
                                ewhi ewhiVar3 = (ewhi) ewhhVar2.instance;
                                ewjp ewjpVar12 = (ewjp) ewjiVar2.build();
                                ewjpVar12.getClass();
                                ewhiVar3.e = ewjpVar12;
                                ewhiVar3.b |= 8;
                                ewigVar2.copyOnWrite();
                                ewih ewihVar6 = (ewih) ewigVar2.instance;
                                ewhi ewhiVar4 = (ewhi) ewhhVar2.build();
                                ewhiVar4.getClass();
                                ewihVar6.d = ewhiVar4;
                                ewihVar6.c = 9;
                                ((dggg) dggjVar2).h((ewih) ewigVar2.build());
                            } else {
                                i3 = 1;
                                ahgdVar.b.i(ewjoVar2, ewjmVar2, ewjkVar, i5);
                            }
                            if (singleRegistrationVendorImsServiceResultA != null) {
                                Object[] objArr = new Object[i3];
                                objArr[0] = Integer.valueOf(((Integer) ahgd.a.e()).intValue() * i5);
                                dhja.g("[SR] task failed (result: null). retry expected in %d seconds", objArr);
                                return cbcw.m();
                            }
                            if (singleRegistrationVendorImsServiceResultA.succeeded()) {
                                dhja.k("[SR]: task completed. no retry expected", new Object[0]);
                                return cbcw.i();
                            }
                            if (singleRegistrationVendorImsServiceResultA.getCode() == 28) {
                                dhja.g("[SR]: task failed. SIM is missing - no retry expected", new Object[0]);
                                return cbcw.k();
                            }
                            dhja.g("[SR]: task failed. retry expected in %d seconds", Integer.valueOf(((Integer) ahgd.a.e()).intValue() * i5));
                            return cbcw.m();
                        }
                        ahgdVar.b.i(ewjoVar2, ewjmVar2, ewjk.FAILURE_REASON_SIM_NOT_FOUND, i5);
                    }
                    i3 = 1;
                    if (singleRegistrationVendorImsServiceResultA != null) {
                    }
                } catch (efao e) {
                    ahgdVar.b.j(ewjoVar2, ewjmVar2, ewjk.FAILURE_REASON_JIBE_SERVICE_EXCEPTION, e.getMessage(), i5);
                    return ahgd.k(e);
                }
            }
        };
        eosd eosdVar = this.d;
        return eijuVarA.h(ejvrVar, eosdVar).e(SecurityException.class, new ejvr() { // from class: ahfz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                SecurityException securityException = (SecurityException) obj;
                this.a.b.j(ewjoVar, ewjmVar, ewjk.FAILURE_REASON_SECURITY_EXCEPTION, securityException.getMessage(), i);
                return ahgd.k(securityException);
            }
        }, eosdVar).e(TimeoutException.class, new ejvr() { // from class: ahga
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                TimeoutException timeoutException = (TimeoutException) obj;
                this.a.b.j(ewjoVar, ewjmVar, ewjk.FAILURE_REASON_TIMEOUT_EXCEPTION, timeoutException.getMessage(), i);
                return ahgd.k(timeoutException);
            }
        }, eosdVar).e(crsk.class, new ejvr() { // from class: ahgb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                crsk crskVar = (crsk) obj;
                this.a.b.j(ewjoVar, ewjmVar, ewjk.FAILURE_REASON_RCS_SERVICE_CONNECTION_EXCEPTION, crskVar.getMessage(), i);
                return ahgd.k(crskVar);
            }
        }, eosdVar);
    }
}
