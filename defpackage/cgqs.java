package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgqs extends cayl {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/notification2o/incomingmessage/pwq/ConversationNotificationHandler");
    private final fdjx b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final cgpw g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgqs(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cgpw cgpwVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        cgpwVar.getClass();
        this.b = fdjxVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = cgpwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ConversationIdType o(cgqv cgqvVar) {
        return barn.b(cgqvVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayl, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.b(caze.WAKELOCK);
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("QueueNotificationHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = cgqv.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayl
    public final eiju j(cayy cayyVar, ekgb ekgbVar) {
        ekgbVar.getClass();
        return auvw.c(this.b, fcyi.a, fdjz.a, new cgqq(ekgbVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ConversationId k(ConversationIdType conversationIdType) {
        badt badtVarB = this.g.b(conversationIdType);
        if (badtVarB != null) {
            return badtVarB.H();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(ConversationId conversationId, fcxy fcxyVar) throws Throwable {
        cgqo cgqoVar;
        if (fcxyVar instanceof cgqo) {
            cgqoVar = (cgqo) fcxyVar;
            int i = cgqoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgqoVar.c = i - Integer.MIN_VALUE;
            } else {
                cgqoVar = new cgqo(this, fcxyVar);
            }
        }
        Object objC = cgqoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgqoVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarL = ((ajln) this.c.b()).l(conversationId);
            eijuVarL.getClass();
            cgqoVar.c = 1;
            objC = fdxs.c(eijuVarL, cgqoVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(ConversationId conversationId, fcxy fcxyVar) throws Throwable {
        cgqp cgqpVar;
        if (fcxyVar instanceof cgqp) {
            cgqpVar = (cgqp) fcxyVar;
            int i = cgqpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgqpVar.c = i - Integer.MIN_VALUE;
            } else {
                cgqpVar = new cgqp(this, fcxyVar);
            }
        }
        Object objC = cgqpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgqpVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((akbs) this.f.b()).b(conversationId);
            cgqpVar.c = 1;
            objC = fdxs.c(eijuVarB, cgqpVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(ConversationIdType conversationIdType, Duration duration, boolean z, cgrc cgrcVar, akbr akbrVar, fcxy fcxyVar) throws Throwable {
        cgqr cgqrVar;
        cgqw cgqwVar;
        if (fcxyVar instanceof cgqr) {
            cgqrVar = (cgqr) fcxyVar;
            int i = cgqrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgqrVar.c = i - Integer.MIN_VALUE;
            } else {
                cgqrVar = new cgqr(this, fcxyVar);
            }
        }
        Object obj = cgqrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgqrVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (cgrcVar == cgrc.b) {
                Object objB = this.d.b();
                objB.getClass();
                cgqwVar = (cgqw) objB;
            } else {
                Object objB2 = this.e.b();
                objB2.getClass();
                cgqwVar = (cgqw) objB2;
            }
            cgqrVar.d = conversationIdType;
            cgqrVar.c = 1;
            if (cgqwVar.a(conversationIdType, duration, z, cgrcVar, akbrVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationIdType = cgqrVar.d;
            fctl.b(obj);
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleNotifications");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/pwq/ConversationNotificationHandler", "queueNotification", 227, "ConversationNotificationHandler.kt")).t("queued notification work item for conversation %s", conversationIdType);
        return fctx.a;
    }
}
