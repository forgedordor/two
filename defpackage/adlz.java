package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class adlz implements fdpm {
    final /* synthetic */ admb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adlz(admb admbVar) {
        this.a = admbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(ajlk ajlkVar, fcxy fcxyVar) throws Throwable {
        adly adlyVar;
        if (fcxyVar instanceof adly) {
            adlyVar = (adly) fcxyVar;
            int i = adlyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                adlyVar.c = i - Integer.MIN_VALUE;
            } else {
                adlyVar = new adly(this, fcxyVar);
            }
        }
        Object objF = adlyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = adlyVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            if (ajlkVar.f() == akbl.c) {
                admb admbVar = this.a;
                ConversationId conversationIdD = ajlkVar.d();
                conversationIdD.getClass();
                agec agecVar = new agec(conversationIdD, null, 2);
                adlyVar.c = 1;
                objF = admbVar.d.f(agecVar, adlyVar);
                if (objF == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objF);
        admb admbVar2 = this.a;
        admbVar2.d.h(agbl.a);
        ((ains) admbVar2.c.b()).c("Bugle.Kids.ApprovalDialog.ShownInConversationScreen.Count");
        return fctx.a;
    }
}
