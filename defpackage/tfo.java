package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tfo extends fcyz implements fdat {
    int a;
    final /* synthetic */ tfq b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tfo(fcxy fcxyVar, tfq tfqVar) {
        super(2, fcxyVar);
        this.b = tfqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tfo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
    
        if (r5 == r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        tfq tfqVar = this.b;
        ConversationIdType conversationIdTypeB = barn.b(tfqVar.d.b());
        this.a = 1;
        if (tfqVar.f.c(conversationIdTypeB, this) != fcylVar) {
        }
        return fcylVar;
        tfq tfqVar2 = this.b;
        ConversationIdType conversationIdTypeB2 = barn.b(tfqVar2.d.b());
        this.a = 2;
        Object objC = tfqVar2.e.c(conversationIdTypeB2, 6, aukf.CONVERSATION_CLASSIFICATION_TYPE_SAVE_BIRTHDAY, this);
        if (objC != fcylVar) {
            objC = fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        tfo tfoVar = new tfo(fcxyVar, this.b);
        tfoVar.c = obj;
        return tfoVar;
    }
}
