package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnek extends cayv {
    private final Map a;
    private final fcsu b;
    private final fcsu c;
    private final fdjx d;
    private final ekrg e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnek(Map map, fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        this.a = map;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fdjxVar;
        this.e = ekrg.c("com/google/android/apps/messaging/shared/tachygram/chat/TachygramInboxMessageRetryWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        fcsu fcsuVar = this.b;
        caxz caxzVarL = caya.l();
        caxzVarL.c((int) ((Number) fcsuVar.b()).longValue());
        Object objB = this.c.b();
        objB.getClass();
        caxzVarL.g(((Number) objB).longValue());
        caxzVarL.f(pza.a);
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("TachygramInboxMessageRetryWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = ezjj.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ezjj ezjjVar = (ezjj) evuhVar;
        ezjjVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new cnej(this, ezjjVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(ezjj ezjjVar, fcxy fcxyVar) {
        cnei cneiVar;
        if (fcxyVar instanceof cnei) {
            cneiVar = (cnei) fcxyVar;
            int i = cneiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cneiVar.c = i - Integer.MIN_VALUE;
            } else {
                cneiVar = new cnei(this, fcxyVar);
            }
        }
        Object obj = cneiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cneiVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                ekrd ekrdVar = (ekrd) this.e.h();
                ekrdVar.X(cqnc.e, ezjjVar.c);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramInboxMessageRetryWorkHandler", "processPendingWorkItem", 66, "TachygramInboxMessageRetryWorkHandler.kt")).q("Starting retry");
                Map map = this.a;
                ezji ezjiVarB = ezji.b(ezjjVar.d);
                if (ezjiVarB == null) {
                    ezjiVarB = ezji.UNRECOGNIZED;
                }
                Object obj2 = map.get(ezjiVarB);
                if (obj2 == null) {
                    ezji ezjiVarB2 = ezji.b(ezjjVar.d);
                    if (ezjiVarB2 == null) {
                        ezjiVarB2 = ezji.UNRECOGNIZED;
                    }
                    throw new IllegalStateException("No handler factory registered for InboxMessage.MessageType: " + ezjiVarB2.a());
                }
                cnjz cnjzVarA = ((cneg) obj2).a(ezjjVar);
                cneiVar.d = ezjjVar;
                cneiVar.c = 1;
                if (cnjzVarA.b(ezjjVar, cneiVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ezjj ezjjVar2 = cneiVar.d;
                fctl.b(obj);
            }
            return cbcw.i();
        } catch (cnfx e) {
            ekrd ekrdVar2 = (ekrd) ((ekrd) this.e.j()).g(e);
            ekrdVar2.X(cqnc.e, ezjjVar.c);
            ekrd ekrdVar3 = (ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramInboxMessageRetryWorkHandler", "processPendingWorkItem", 86, "TachygramInboxMessageRetryWorkHandler.kt");
            boolean z = e.a;
            dzir dzirVar = new dzir(z);
            ezji ezjiVarB3 = ezji.b(ezjjVar.d);
            if (ezjiVarB3 == null) {
                ezjiVarB3 = ezji.UNRECOGNIZED;
            }
            ekrdVar3.D("Tachygram could not process retry for incoming InboxMessage. Failed with TachygramProcessingException. isPermanent: %s. messageType: %s.", dzirVar, new dziu(ezjiVarB3));
            return z ? cbcw.k() : cbcw.m();
        } catch (eqcx e2) {
            ekrd ekrdVar4 = (ekrd) ((ekrd) this.e.j()).g(e2);
            ekrdVar4.X(cqnc.e, ezjjVar.c);
            ekrd ekrdVar5 = (ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramInboxMessageRetryWorkHandler", "processPendingWorkItem", 97, "TachygramInboxMessageRetryWorkHandler.kt");
            ezji ezjiVarB4 = ezji.b(ezjjVar.d);
            if (ezjiVarB4 == null) {
                ezjiVarB4 = ezji.UNRECOGNIZED;
            }
            ekrdVar5.t("Tachygram could not process retry for incoming InboxMessage. Permanently failing message due to TachygramException. messageType: %s.", new dziu(ezjiVarB4));
            return cbcw.k();
        } catch (Throwable th) {
            ekrd ekrdVar6 = (ekrd) ((ekrd) this.e.j()).g(th);
            ekrdVar6.X(cqnc.e, ezjjVar.c);
            ekrd ekrdVar7 = (ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/tachygram/chat/TachygramInboxMessageRetryWorkHandler", "processPendingWorkItem", 108, "TachygramInboxMessageRetryWorkHandler.kt");
            ezji ezjiVarB5 = ezji.b(ezjjVar.d);
            if (ezjiVarB5 == null) {
                ezjiVarB5 = ezji.UNRECOGNIZED;
            }
            ekrdVar7.t("Tachygram could not process retry for incoming InboxMessage. Permanently failing message. messageType: %s.", new dziu(ezjiVarB5));
            return cbcw.k();
        }
    }
}
