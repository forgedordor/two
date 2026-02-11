package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agug implements ajzi {
    public final fcsu a;
    private final fdjx b;
    private final cohg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agug(fdjx fdjxVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.b = fdjxVar;
        this.a = fcsuVar;
        this.c = new cohf("PenpalOpenConversationListener::onConversationOpened");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajzi
    public final eieu a() {
        return this.c.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajzi
    public final eiju b(BugleConversation bugleConversation, ajlm ajlmVar) {
        ajlmVar.getClass();
        if (!((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
            eiju eijuVarE = eijx.e(null);
            eijuVarE.getClass();
            return eijuVarE;
        }
        fdjx fdjxVar = this.b;
        fcyi fcyiVar = fcyi.a;
        return auvw.a(fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new aguf(null, bugleConversation, this)));
    }
}
