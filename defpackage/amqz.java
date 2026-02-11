package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.emergency.EmergencyConversationId;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amqz {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/session/EmergencySessionTimeoutTracker");
    public final fdjx b;
    public final fcsu c;
    public final EmergencyConversationId d;
    public final Map e = new ConcurrentHashMap();
    public final cqtq f;
    private final fcsu g;
    private final anpj h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amqz(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, cqtp cqtpVar, EmergencyConversationId emergencyConversationId, anpj anpjVar) {
        this.b = fdjxVar;
        this.g = fcsuVar;
        this.c = fcsuVar2;
        this.d = emergencyConversationId;
        this.h = anpjVar;
        this.f = cqtpVar.a(new amqv());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a0, code lost:
    
        if (defpackage.fdxs.c(r9, r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(amqj amqjVar, fcxy fcxyVar) throws Throwable {
        amqw amqwVar;
        if (fcxyVar instanceof amqw) {
            amqwVar = (amqw) fcxyVar;
            int i = amqwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                amqwVar.c = i - Integer.MIN_VALUE;
            } else {
                amqwVar = new amqw(this, fcxyVar);
            }
        }
        Object objC = amqwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = amqwVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return fctx.a;
            }
            fctl.b(objC);
            if (((akep) objC).I() == elwp.SEND_MODE_XMS_LATCH) {
                ((ekrd) a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/session/EmergencySessionTimeoutTracker", "onSessionTimeout", 138, "EmergencySessionTimeoutTracker.kt")).q("Unlatching emergency conversation from XMS due to XMS session timeout.");
                eiju eijuVarP = ((ajvr) this.g.b()).P(this.d.c(), elwp.SEND_MODE_AUTO);
                amqwVar.c = 2;
            }
            return fctx.a;
        }
        fctl.b(objC);
        ((ekrd) a.h().h("com/google/android/apps/messaging/shared/api/messaging/message/compose/emergency/session/EmergencySessionTimeoutTracker", "onSessionTimeout", 133, "EmergencySessionTimeoutTracker.kt")).t("Emergency session timeout: %s", amqjVar);
        if (amqjVar.b == amrb.b) {
            eiju eijuVarB = this.h.b();
            eijuVarB.getClass();
            amqwVar.c = 1;
            objC = fdxs.c(eijuVarB, amqwVar);
            if (objC != fcylVar) {
                if (((akep) objC).I() == elwp.SEND_MODE_XMS_LATCH) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }
}
