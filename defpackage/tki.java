package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tki extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ tkk c;
    final /* synthetic */ tlk d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tki(tkk tkkVar, tlk tlkVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = tkkVar;
        this.d = tlkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tki) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0092, code lost:
    
        if (r2.e.a(r15, null, true, r8, r14) == r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        ResolvedRecipient resolvedRecipient;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            tkk tkkVar = this.c;
            tlk tlkVar = this.d;
            this.b = 1;
            ConversationId conversationId = tlkVar.b;
            barn.b(conversationId.b());
            obj = ((cpjw) tkkVar.d.b()).c(cpkg.a(1 == (9069 & 1) ? null : null, (9069 & 2) != 0 ? null : true, (9069 & 4) != 0 ? csdl.b : null, (9069 & 16) != 0 ? null : conversationId, null, (9069 & 128) != 0 ? null : null, (!((9069 & 512) == 0)) | false, (9069 & 1024) != 0 ? null : elka.CONVERSATION_FROM_UNSPAM_ACTION, 3, tlkVar.f, (9069 & 8192) != 0 ? 2 : 5, (9069 & 16384) != 0 ? null : null), this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            Object obj3 = this.a;
            fctl.b(obj);
            obj2 = obj3;
            resolvedRecipient = (ResolvedRecipient) obj;
            if (resolvedRecipient != null) {
                final tkk tkkVar2 = this.c;
                String string = resolvedRecipient.g().G(true).toString();
                final tlk tlkVar2 = this.d;
                final cpkr cpkrVar = (cpkr) obj2;
                fdae fdaeVar = new fdae() { // from class: tkh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        cpkh cpkhVarC = cpkg.c(cpkrVar, elka.CONVERSATION_FROM_UNSPAM_ACTION, tlkVar2.f);
                        tkk tkkVar3 = tkkVar2;
                        auvw.k(tkkVar3.a, tkkVar3.b, null, new tkj(tkkVar3, cpkhVarC, null), 2);
                        return fctx.a;
                    }
                };
                this.a = null;
                this.b = 3;
            }
            return fctx.a;
        }
        fctl.b(obj);
        cpkr cpkrVar2 = (cpkr) obj;
        if (cpkrVar2 != null) {
            cpjw cpjwVar = (cpjw) this.c.d.b();
            this.a = cpkrVar2;
            this.b = 2;
            obj = cpjwVar.b(cpkrVar2, this);
            obj2 = cpkrVar2;
            if (obj != fcylVar) {
                resolvedRecipient = (ResolvedRecipient) obj;
                if (resolvedRecipient != null) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new tki(this.c, this.d, fcxyVar);
    }
}
