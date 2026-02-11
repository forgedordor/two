package defpackage;

import io.grpc.Status;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caqp implements caar {
    private static final evrw a;
    private static final ekrg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        evrv evrvVar = (evrv) evrw.a.createBuilder();
        evrvVar.getClass();
        evrx.b(evrvVar);
        evrvVar.a("labels");
        a = evrx.a(evrvVar);
        b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/RemoveToBeDeliveredLabelWorkItemProcessor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((capz) obj).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v14, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00d2, code lost:
    
        if (defpackage.fdxs.c(r9, r0) == r1) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(caqq caqqVar, capz capzVar, fcxy fcxyVar) throws Throwable {
        caqn caqnVar;
        caqq caqqVar2;
        if (fcxyVar instanceof caqn) {
            caqnVar = (caqn) fcxyVar;
            int i = caqnVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                caqnVar.d = i - Integer.MIN_VALUE;
            } else {
                caqnVar = new caqn(this, fcxyVar);
            }
        }
        Object objC = caqnVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = caqnVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarQ = caqqVar.fr().q(capzVar.c);
            caqnVar.a = caqqVar;
            caqnVar.e = capzVar;
            caqnVar.d = 1;
            objC = fdxs.c(eijuVarQ, caqnVar);
            caqqVar2 = caqqVar;
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return cbcw.i();
        }
        capzVar = caqnVar.e;
        Object obj = caqnVar.a;
        fctl.b(objC);
        caqqVar2 = obj;
        eqnd eqndVar = (eqnd) objC;
        if (eqndVar.h.contains("TBDBSD")) {
            capy capyVar = (capy) capz.a.createBuilder();
            capyVar.getClass();
            caqa.b(capzVar.b, capyVar);
            String str = capzVar.c;
            str.getClass();
            caqa.c(str, capyVar);
            caqa.f(capyVar);
            evtg evtgVar = eqndVar.h;
            evtgVar.getClass();
            caqa.e(evtgVar, capyVar);
            caqa.d(eqndVar.j, capyVar);
            return cbcw.j(ekfv.a(fcva.b(cbcu.f("remove_to_be_delivered_label", caqa.a(capyVar)))));
        }
        ekrw ekrwVarE = b.e();
        ekrwVarE.X(eksq.a, "BugleCms");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/RemoveToBeDeliveredLabelWorkItemProcessor", "handleOldLastModSeq", 126, "RemoveToBeDeliveredLabelWorkItemProcessor.kt")).q("TO_BE_DELIVERED_BY_SIM_DEVICE label was removed by another client");
        eiju eijuVarE = caqqVar2.bz().e(eqndVar, true);
        caqnVar.a = null;
        caqnVar.e = null;
        caqnVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bc, code lost:
    
        if (r15 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e9, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(caqq caqqVar, capz capzVar, fcxy fcxyVar) throws Throwable {
        caqo caqoVar;
        if (fcxyVar instanceof caqo) {
            caqoVar = (caqo) fcxyVar;
            int i = caqoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                caqoVar.d = i - Integer.MIN_VALUE;
            } else {
                caqoVar = new caqo(this, fcxyVar);
            }
        }
        Object obj = caqoVar.b;
        Object obj2 = fcyl.a;
        int i2 = caqoVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                evtg evtgVar = capzVar.e;
                evtgVar.getClass();
                List listAq = fcva.aq(evtgVar);
                if (!listAq.remove("TBDBSD")) {
                    ekrw ekrwVarI = b.i();
                    ekrwVarI.X(eksq.a, "BugleCms");
                    ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/RemoveToBeDeliveredLabelWorkItemProcessor", "processCmsWorkItem", 76, "RemoveToBeDeliveredLabelWorkItemProcessor.kt")).q("TO_BE_DELIVERED_BY_SIM_DEVICE label not included on CMS Object");
                    return cbcw.k();
                }
                cpmc cpmcVarFr = caqqVar.fr();
                caqoVar.a = caqqVar;
                caqoVar.e = capzVar;
                caqoVar.d = 1;
                eqnc eqncVar = (eqnc) eqnd.a.createBuilder();
                String str = capzVar.c;
                eqncVar.copyOnWrite();
                eqnd eqndVar = (eqnd) eqncVar.instance;
                str.getClass();
                eqndVar.c = str;
                long j = capzVar.d;
                eqncVar.copyOnWrite();
                ((eqnd) eqncVar.instance).j = j;
                eqncVar.copyOnWrite();
                eqnd eqndVar2 = (eqnd) eqncVar.instance;
                eqndVar2.a();
                evpz.addAll(listAq, eqndVar2.h);
                eqnd eqndVar3 = (eqnd) eqncVar.build();
                evrw evrwVar = a;
                eqmh eqmhVar = (eqmh) eqmi.a.createBuilder();
                eqmhVar.getClass();
                eqmj.c(eqmhVar);
                Object objC = fdxs.c(cpmcVarFr.V(eqndVar3, evrwVar, eqmj.a(eqmhVar), false), caqoVar);
                if (objC != obj2) {
                    objC = fctx.a;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return obj;
                }
                capzVar = caqoVar.e;
                Object obj3 = caqoVar.a;
                fctl.b(obj);
            }
            return cbcw.j(ekfv.a(fcva.b(cbcu.f("insert_new_message_from_cms", capzVar))));
        } catch (fbtf e) {
            if (e.a.getCode() != Status.Code.INVALID_ARGUMENT) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleCms");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/RemoveToBeDeliveredLabelWorkItemProcessor", "processCmsWorkItem", 89, "RemoveToBeDeliveredLabelWorkItemProcessor.kt")).q("Could not update CMS Object");
                return cbcw.m();
            }
            caqoVar.a = null;
            caqoVar.e = null;
            caqoVar.d = 2;
            Object objB = b(caqqVar, capzVar, caqoVar);
            if (objB != obj2) {
                return objB;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return c((caqq) obj, (capz) obj2, fcxyVar);
    }
}
