package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class annk extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ annn d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public annk(annn annnVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = annnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((annk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r11v17. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r8v2. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013b A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [ajlh, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object objC;
        ajts ajtsVar;
        ?? r2;
        Object objC2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        boolean z = true;
        if (i == 0) {
            fctl.b(obj);
            annn annnVar = this.d;
            if (!annnVar.f.get()) {
                return null;
            }
            eiju eijuVarB = annnVar.e.b();
            eijuVarB.getClass();
            this.c = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                obj2 = this.a;
                fctl.b(obj);
                ajts ajtsVar2 = (ajts) obj;
                eiju eijuVarB2 = this.d.d.b();
                eijuVarB2.getClass();
                this.a = obj2;
                this.b = ajtsVar2;
                this.c = 3;
                objC = fdxs.c(eijuVarB2, this);
                if (objC != fcylVar) {
                    Object obj3 = obj2;
                    ajtsVar = ajtsVar2;
                    obj = objC;
                    r2 = obj3;
                    annn annnVar2 = this.d;
                    ekgb ekgbVar = (ekgb) obj;
                    r2.getClass();
                    ajtsVar.getClass();
                    ekgbVar.getClass();
                    this.a = null;
                    this.b = null;
                    this.c = 4;
                    ConversationId conversationIdD = ajtsVar.d();
                    conversationIdD.getClass();
                    ConversationIdType conversationIdType = ((BugleConversationId) conversationIdD).a;
                    ajna ajnaVarE = r2.e();
                    if (!ajnaVarE.g) {
                    }
                    if (ajtsVar.A() != 2) {
                    }
                    if (objC2 != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i != 3) {
                fctl.b(obj);
                return null;
            }
            ?? r1 = this.b;
            Object obj4 = this.a;
            fctl.b(obj);
            ajtsVar = r1;
            r2 = obj4;
            annn annnVar22 = this.d;
            ekgb ekgbVar2 = (ekgb) obj;
            r2.getClass();
            ajtsVar.getClass();
            ekgbVar2.getClass();
            this.a = null;
            this.b = null;
            this.c = 4;
            ConversationId conversationIdD2 = ajtsVar.d();
            conversationIdD2.getClass();
            ConversationIdType conversationIdType2 = ((BugleConversationId) conversationIdD2).a;
            ajna ajnaVarE2 = r2.e();
            int i2 = !ajnaVarE2.g ? ajnaVarE2.h ? 40 : 30 : 10;
            if (ajtsVar.A() != 2) {
                if (annnVar22.f.get()) {
                    eiju eijuVarB3 = annnVar22.b.b(conversationIdType2, ajtsVar.O(), i2);
                    eijuVarB3.getClass();
                    objC2 = fdxs.c(eijuVarB3, this);
                    if (objC2 != fcylVar) {
                        objC2 = fctx.a;
                    }
                } else {
                    objC2 = fctx.a;
                }
            } else if (ajtsVar.A() == 0 && !ekgbVar2.isEmpty() && annnVar22.f.get()) {
                bydb bydbVar = annnVar22.b;
                alqm alqmVarG = ((ResolvedRecipient) ekgbVar2.get(0)).g();
                if (!ajtsVar.O()) {
                    if (!ekgbVar2.isEmpty()) {
                        Iterator it = ekgbVar2.iterator();
                        while (it.hasNext()) {
                            if (((ResolvedRecipient) it.next()).g().z()) {
                                break;
                            }
                        }
                    }
                    z = false;
                }
                eiju eijuVarO = bydbVar.o(conversationIdType2, alqmVarG, z, i2);
                eijuVarO.getClass();
                objC2 = fdxs.c(eijuVarO, this);
                if (objC2 != fcylVar) {
                    objC2 = fctx.a;
                }
            } else {
                objC2 = fctx.a;
            }
            if (objC2 != fcylVar) {
                return fcylVar;
            }
            return null;
        }
        fctl.b(obj);
        ajlh ajlhVar = (ajlh) obj;
        eiju eijuVarB4 = this.d.c.b();
        eijuVarB4.getClass();
        this.a = ajlhVar;
        this.c = 2;
        Object objC3 = fdxs.c(eijuVarB4, this);
        if (objC3 != fcylVar) {
            obj2 = ajlhVar;
            obj = objC3;
            ajts ajtsVar22 = (ajts) obj;
            eiju eijuVarB22 = this.d.d.b();
            eijuVarB22.getClass();
            this.a = obj2;
            this.b = ajtsVar22;
            this.c = 3;
            objC = fdxs.c(eijuVarB22, this);
            if (objC != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new annk(this.d, fcxyVar);
    }
}
