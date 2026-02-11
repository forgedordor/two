package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdon implements bakm {
    public final aptm a;
    private final fcsu b;
    private final fdjx c;
    private final fcsu d;
    private final anty e;
    private final akbs f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdon(fcsu fcsuVar, fdjx fdjxVar, fcsu fcsuVar2, anty antyVar, aptm aptmVar, akbs akbsVar) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        fcsuVar2.getClass();
        antyVar.getClass();
        aptmVar.getClass();
        akbsVar.getClass();
        this.b = fcsuVar;
        this.c = fdjxVar;
        this.d = fcsuVar2;
        this.e = antyVar;
        this.a = aptmVar;
        this.f = akbsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bakm
    public final void a(ConversationIdType conversationIdType, ajsm ajsmVar) {
        auvw.k(this.c, null, null, new cdom(this, conversationIdType, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        cdok cdokVar;
        if (fcxyVar instanceof cdok) {
            cdokVar = (cdok) fcxyVar;
            int i = cdokVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdokVar.c = i - Integer.MIN_VALUE;
            } else {
                cdokVar = new cdok(this, fcxyVar);
            }
        }
        Object objH = cdokVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cdokVar.c;
        if (i2 == 0) {
            fctl.b(objH);
            akbs akbsVar = this.f;
            BugleConversationId bugleConversationId = new BugleConversationId(conversationIdType);
            cdokVar.d = conversationIdType;
            cdokVar.c = 1;
            objH = akbsVar.h(bugleConversationId, cdokVar);
            if (objH == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationIdType = cdokVar.d;
            fctl.b(objH);
        }
        cdmg.e(conversationIdType, new akbj((akbk) objH));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
    
        if (r7 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @fcsv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        cdol cdolVar;
        if (fcxyVar instanceof cdol) {
            cdolVar = (cdol) fcxyVar;
            int i = cdolVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdolVar.c = i - Integer.MIN_VALUE;
            } else {
                cdolVar = new cdol(this, fcxyVar);
            }
        }
        Object objC = cdolVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cdolVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.e.e(new BugleConversationId(conversationIdType)).b();
            cdolVar.d = conversationIdType;
            cdolVar.c = 1;
            objC = fdxs.c(eijuVarB, cdolVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationIdType = cdolVar.d;
            fctl.b(objC);
            if (!((Boolean) objC).booleanValue()) {
                cdmg.b(conversationIdType);
            }
            return fctx.a;
        }
        conversationIdType = cdolVar.d;
        fctl.b(objC);
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((ResolvedRecipient) it.next()).g());
        }
        anvh anvhVar = (anvh) this.b.b();
        cdolVar.d = conversationIdType;
        cdolVar.c = 2;
        objC = anvhVar.b(arrayList, cdolVar);
    }
}
