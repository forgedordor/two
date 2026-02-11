package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tfn extends fcyz implements fdat {
    int a;
    final /* synthetic */ tfq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tfn(tfq tfqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = tfqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tfn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r5 == r0) goto L17;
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
        this.a = 1;
        tfx tfxVar = tfqVar.h;
        Object objC = ((bakh) tfxVar.b.b()).c(barn.b(tfxVar.d.b()), aukf.CONVERSATION_CLASSIFICATION_TYPE_SAVE_BIRTHDAY, this);
        if (objC != fcylVar) {
            objC = fctx.a;
        }
        if (objC != fcylVar) {
        }
        return fcylVar;
        tfq tfqVar2 = this.b;
        ConversationIdType conversationIdTypeB = barn.b(tfqVar2.d.b());
        aukf aukfVar = aukf.CONVERSATION_CLASSIFICATION_TYPE_SAVE_BIRTHDAY;
        this.a = 2;
        Object objC2 = tfqVar2.e.c(conversationIdTypeB, 5, aukfVar, this);
        if (objC2 != fcylVar) {
            objC2 = fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new tfn(this.b, fcxyVar);
    }
}
