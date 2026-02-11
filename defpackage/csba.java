package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csba implements ajzi {
    public final fcsu a;
    private final fdjx b;
    private final cohg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csba(fdjx fdjxVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.b = fdjxVar;
        this.a = fcsuVar;
        this.c = new cohf("AutomationDetectionOpenConversationListener::onConversationOpened");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajzi
    public final eieu a() {
        return this.c.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajzi
    public final eiju b(BugleConversation bugleConversation, ajlm ajlmVar) {
        if (crtr.a()) {
            return auvw.c(this.b, fcyi.a, fdjz.a, new csaz(bugleConversation, this, null));
        }
        eiju eijuVarE = eijx.e(null);
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(BugleConversation bugleConversation, fcxy fcxyVar) {
        csay csayVar;
        if (fcxyVar instanceof csay) {
            csayVar = (csay) fcxyVar;
            int i = csayVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csayVar.c = i - Integer.MIN_VALUE;
            } else {
                csayVar = new csay(this, fcxyVar);
            }
        }
        Object objC = csayVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csayVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarO = bugleConversation.m().O(2);
            csayVar.c = 1;
            objC = fdxs.c(eijuVarO, csayVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ekgb ekgbVar = (ekgb) objC;
        if (ekgbVar.size() > 1) {
            return false;
        }
        if (ekgbVar.isEmpty()) {
            return true;
        }
        return Boolean.valueOf(((ajlt) ekgbVar.get(0)).d().d() == 3);
    }
}
