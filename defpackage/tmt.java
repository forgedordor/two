package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tmt extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ tmu c;
    final /* synthetic */ ezjj d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tmt(tmu tmuVar, ezjj ezjjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = tmuVar;
        this.d = ezjjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tmt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v68, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x023b, code lost:
    
        if (defpackage.fdxs.c(r2, r16) == r0) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01fb  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object objC2;
        boolean zF;
        evqs evqsVar;
        Object objC3;
        Optional optional;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
        } catch (Exception e) {
            ekrw ekrwVarJ = tmu.a.j();
            ekrwVarJ.X(eksq.a, "BugleAlphaverse");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/cloudstore/cmsrpc/CmsRpcInboxMessageHandler$handleInboxMessage$1", "invokeSuspend", 159, "CmsRpcInboxMessageHandler.kt")).q("Error executing cmsInboxSendRpc");
        }
        if (i == 0) {
            fctl.b(obj);
            tmu tmuVar = this.c;
            if (!tmuVar.i.a()) {
                ekrw ekrwVarJ2 = tmu.a.j();
                ekrwVarJ2.X(eksq.a, "BugleAlphaverse");
                ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/cloudstore/cmsrpc/CmsRpcInboxMessageHandler$handleInboxMessage$1", "invokeSuspend", 54, "CmsRpcInboxMessageHandler.kt")).t("Device onboarding feature is not enabled. %s", tmu.b(this.d));
                return true;
            }
            ezjj ezjjVar = this.d;
            ezji ezjiVarB = ezji.b(ezjjVar.d);
            if (ezjiVarB == null) {
                ezjiVarB = ezji.UNRECOGNIZED;
            }
            if (ezjiVarB != ezji.CMS_RPC_MESSAGE) {
                ekrw ekrwVarJ3 = tmu.a.j();
                ekrwVarJ3.X(eksq.a, "BugleAlphaverse");
                ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/cloudstore/cmsrpc/CmsRpcInboxMessageHandler$handleInboxMessage$1", "invokeSuspend", 63, "CmsRpcInboxMessageHandler.kt")).t("Incorrect message type forwarded to handler. Expected CMS_RPC_MESSAGE. %s", tmu.b(ezjjVar));
                return true;
            }
            ListenableFuture listenableFutureC = ((egbf) tmuVar.c.b()).c(tmuVar.b);
            this.b = 1;
            objC = fdxs.c(listenableFutureC, this);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
            objC = obj;
        } else {
            if (i == 2) {
                fctl.b(obj);
                objC2 = obj;
                aumq aumqVar = (aumq) objC2;
                if (cpyl.a()) {
                    auml aumlVarB = auml.b(aumqVar.l);
                    if (aumlVarB == null) {
                        aumlVarB = auml.UNSPECIFIED_STATUS;
                    }
                    zF = aurw.f(aumlVarB);
                } else {
                    zF = aurw.g(aumqVar);
                }
                if (zF) {
                    ekrw ekrwVarJ4 = tmu.a.j();
                    ekrwVarJ4.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ4.h("com/google/android/apps/messaging/cloudstore/cmsrpc/CmsRpcInboxMessageHandler$handleInboxMessage$1", "invokeSuspend", 93, "CmsRpcInboxMessageHandler.kt")).t("Ignoring CMS onboarding, CMS feature disabled on device. %s", tmu.b(this.d));
                    return true;
                }
                tmu tmuVar2 = this.c;
                aumqVar.getClass();
                if (!tmuVar2.e.k(aumqVar)) {
                    ekrw ekrwVarJ5 = tmu.a.j();
                    ekrwVarJ5.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ5.h("com/google/android/apps/messaging/cloudstore/cmsrpc/CmsRpcInboxMessageHandler$handleInboxMessage$1", "invokeSuspend", 102, "CmsRpcInboxMessageHandler.kt")).t("Ignoring CMS onboarding, device has not yet restored keys. %s", tmu.b(this.d));
                    return true;
                }
                try {
                    epmp epmpVar = (epmp) evsn.parseFrom(epmp.a, this.d.e, evrr.a());
                    epmpVar.getClass();
                    ekrg ekrgVar = tmu.a;
                    ekrw ekrwVarE = ekrgVar.e();
                    ekrz ekrzVar = eksq.a;
                    ekrwVarE.X(ekrzVar, "BugleAlphaverse");
                    ekrd ekrdVar = (ekrd) ekrwVarE.h("com/google/android/apps/messaging/cloudstore/cmsrpc/CmsRpcInboxMessageHandler$handleInboxMessage$1", "invokeSuspend", 124, "CmsRpcInboxMessageHandler.kt");
                    ezjj ezjjVar2 = this.d;
                    ezji ezjiVarB2 = ezji.b(ezjjVar2.d);
                    if (ezjiVarB2 == null) {
                        ezjiVarB2 = ezji.UNRECOGNIZED;
                    }
                    ekrdVar.I("Processing, messageType: %s, messageId: %s, payloadCase: %s", ezjiVarB2.name(), ezjjVar2.c, epmo.a(epmpVar.b));
                    tmu tmuVar3 = this.c;
                    tmv tmvVar = (tmv) tmuVar3.h.get(epmo.a(epmpVar.b));
                    if (tmvVar == null) {
                        ekrw ekrwVarJ6 = ekrgVar.j();
                        ekrwVarJ6.X(ekrzVar, "BugleAlphaverse");
                        ((ekrd) ekrwVarJ6.h("com/google/android/apps/messaging/cloudstore/cmsrpc/CmsRpcInboxMessageHandler$handleInboxMessage$1", "invokeSuspend", 135, "CmsRpcInboxMessageHandler.kt")).t("No CmsRpcPayloadDelegate registered, payloadCase: %s", epmo.a(epmpVar.b));
                        return true;
                    }
                    evqsVar = ezjjVar2.h;
                    evqsVar.getClass();
                    eiju eijuVarA = tmvVar.a(ezjjVar2.m, evqsVar, epmpVar);
                    this.a = evqsVar;
                    this.b = 3;
                    objC3 = fdxs.c(eijuVarA, this);
                    if (objC3 != fcylVar) {
                        optional = (Optional) objC3;
                        if (!optional.isEmpty()) {
                        }
                    }
                    return fcylVar;
                } catch (evtj e2) {
                    ekrw ekrwVarJ7 = tmu.a.j();
                    ekrwVarJ7.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ((ekrd) ekrwVarJ7).g(e2).h("com/google/android/apps/messaging/cloudstore/cmsrpc/CmsRpcInboxMessageHandler$handleInboxMessage$1", "invokeSuspend", 119, "CmsRpcInboxMessageHandler.kt")).t("Exception parsing CmsRpcMessage. %s", tmu.b(this.d));
                    return true;
                }
            }
            if (i != 3) {
                fctl.b(obj);
                return true;
            }
            Object obj2 = this.a;
            fctl.b(obj);
            evqsVar = obj2;
            objC3 = obj;
            optional = (Optional) objC3;
            if (!optional.isEmpty()) {
                ekrw ekrwVarE2 = tmu.a.e();
                ekrwVarE2.X(eksq.a, "BugleAlphaverse");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/cloudstore/cmsrpc/CmsRpcInboxMessageHandler$handleInboxMessage$1", "invokeSuspend", 148, "CmsRpcInboxMessageHandler.kt")).q("skip sending CmsRpcPayloadResponse since it is empty");
                return true;
            }
            ezol ezolVar = this.d.g;
            if (ezolVar == null) {
                ezolVar = ezol.a;
            }
            ezolVar.getClass();
            tmu tmuVar4 = this.c;
            epmp epmpVar2 = (epmp) optional.get();
            Optional optional2 = (Optional) tmuVar4.f.a.b();
            optional2.getClass();
            evqsVar.getClass();
            eiju eijuVarA2 = ((cemk) tmuVar4.g.b()).a(new cfaa(optional2, epmpVar2, ezolVar, evqsVar));
            this.a = null;
            this.b = 4;
        }
        egbe egbeVar = (egbe) objC;
        ezol ezolVar2 = this.d.g;
        if (ezolVar2 == null) {
            ezolVar2 = ezol.a;
        }
        if (!cssr.f(ezolVar2.c, egbeVar.b().g)) {
            ekrw ekrwVarJ8 = tmu.a.j();
            ekrwVarJ8.X(eksq.a, "BugleAlphaverse");
            ((ekrd) ekrwVarJ8.h("com/google/android/apps/messaging/cloudstore/cmsrpc/CmsRpcInboxMessageHandler$handleInboxMessage$1", "invokeSuspend", 78, "CmsRpcInboxMessageHandler.kt")).q("skip sending CmsRpcPayloadResponse since the destId and accountId do not match");
            return true;
        }
        eiju eijuVarK = this.c.d.k();
        this.b = 2;
        objC2 = fdxs.c(eijuVarK, this);
        if (objC2 != fcylVar) {
            aumq aumqVar2 = (aumq) objC2;
            if (cpyl.a()) {
            }
            if (zF) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new tmt(this.c, this.d, fcxyVar);
    }
}
