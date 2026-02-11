package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class agun extends fcyz implements fdat {
    int a;
    final /* synthetic */ aguo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agun(aguo aguoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = aguoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((agun) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d2, code lost:
    
        if (r14 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ekgb ekgbVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            if (!((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() && ((Boolean) ((cczi) crbf.aH.get()).e()).booleanValue()) {
                cgte cgteVar = (cgte) this.b.a.b();
                this.a = 1;
                obj = cgteVar.g(this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            return fctx.a;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            return fctx.a;
        }
        ekgbVar = (ekgb) obj;
        if (!ekgbVar.isEmpty()) {
            eiju eijuVarG = ((ajln) this.b.d.b()).G((ConversationId) ekgbVar.get(0), elka.CONVERSATION_FROM_BG_STARTUP_TASK);
            eijuVarG.getClass();
            this.a = 3;
            obj = fdxs.c(eijuVarG, this);
        }
        return fctx.a;
        if (((Boolean) obj).booleanValue()) {
            aguo aguoVar = this.b;
            ((cgte) aguoVar.a.b()).k();
            Recipient recipientH = ((anty) aguoVar.c.b()).h(((alrj) aguoVar.b.b()).v());
            ajln ajlnVar = (ajln) aguoVar.d.b();
            ekgb ekgbVarR = ekgb.r(recipientH);
            ekgbVarR.getClass();
            eiju eijuVarH = ajlnVar.h(new akzk(ekgbVarR, null, null, 3, false, null, false, false, 246));
            eijuVarH.getClass();
            this.a = 2;
            obj = fdxs.c(eijuVarH, this);
            if (obj != fcylVar) {
                ekgbVar = (ekgb) obj;
                if (!ekgbVar.isEmpty()) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new agun(this.b, fcxyVar);
    }
}
