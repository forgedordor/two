package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tfx {
    public final cogw a;
    public final fcsu b;
    public final fdpl c;
    public final ConversationId d;
    public final anpj e;
    private final teu f;
    private final anty g;
    private final fcsu h;
    private boolean i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tfx(cogw cogwVar, teu teuVar, anty antyVar, fcsu fcsuVar, fcsu fcsuVar2, fdpl fdplVar, ConversationId conversationId) {
        cogwVar.getClass();
        antyVar.getClass();
        fcsuVar.getClass();
        fdplVar.getClass();
        conversationId.getClass();
        this.a = cogwVar;
        this.f = teuVar;
        this.g = antyVar;
        this.b = fcsuVar;
        this.h = fcsuVar2;
        this.c = fdplVar;
        this.d = conversationId;
        this.e = antyVar.e(conversationId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(akcf akcfVar, akcf akcfVar2, ekgb ekgbVar, fcxy fcxyVar) throws Throwable {
        tfw tfwVar;
        Object obj;
        Object obj2;
        if (fcxyVar instanceof tfw) {
            tfwVar = (tfw) fcxyVar;
            int i = tfwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                tfwVar.d = i - Integer.MIN_VALUE;
            } else {
                tfwVar = new tfw(this, fcxyVar);
            }
        }
        Object objC = tfwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = tfwVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (akcfVar2 == null && akcfVar != null && ((Boolean) ((cczi) tet.k.get()).e()).booleanValue()) {
                obj = ekgbVar;
                if (((Boolean) ((cczi) tet.c.get()).e()).booleanValue()) {
                    eiju eijuVarA = ((crkw) this.h.b()).a();
                    eijuVarA.getClass();
                    tfwVar.e = akcfVar;
                    tfwVar.a = ekgbVar;
                    tfwVar.d = 1;
                    objC = fdxs.c(eijuVarA, tfwVar);
                    obj2 = ekgbVar;
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                }
                if (akcfVar.b != aukd.CONVERSATION_CLASSIFICATION_STATE_DISMISSED) {
                    long j = akcfVar.c;
                    cczi ccziVar = tet.m;
                    if (j == ((Number) ccziVar.e()).intValue() - 1) {
                        this.i = true;
                    } else if (j < ((Number) ccziVar.e()).intValue() || this.i) {
                    }
                    ekgb ekgbVar2 = (ekgb) obj;
                    if (ekgbVar2.size() == 1) {
                        ResolvedRecipient resolvedRecipient = (ResolvedRecipient) ekgbVar2.get(0);
                        teu teuVar = this.f;
                        String strB = teuVar.b(resolvedRecipient.v(), resolvedRecipient.w(), R.string.save_banner_title_name, R.string.save_banner_title_no_name);
                        String string = teuVar.a.getString(R.string.save_banner_body);
                        string.getClass();
                        return new tfr(true, strB, string, resolvedRecipient);
                    }
                }
            }
            return new tfr(false, null, null, null);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj3 = tfwVar.a;
        akcfVar = tfwVar.e;
        fctl.b(objC);
        obj2 = obj3;
        obj = obj2;
        if (((Boolean) objC).booleanValue()) {
            if (akcfVar.b != aukd.CONVERSATION_CLASSIFICATION_STATE_DISMISSED) {
            }
        }
        return new tfr(false, null, null, null);
    }
}
