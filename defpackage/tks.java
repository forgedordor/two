package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tks extends fcyz implements fdat {
    Object a;
    int b;
    int c;
    final /* synthetic */ tku d;
    final /* synthetic */ tlk e;
    final /* synthetic */ ahat f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tks(tku tkuVar, tlk tlkVar, ahat ahatVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = tkuVar;
        this.e = tlkVar;
        this.f = ahatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tks) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a8, code lost:
    
        if (r7.a(r8, (java.lang.Boolean) r4, r10, r11, r14) == r0) goto L30;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int i;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i2 = this.c;
        if (i2 == 0) {
            fctl.b(obj);
            tku tkuVar = this.d;
            Boolean bool = tkuVar.e.d ? true : null;
            tlk tlkVar = this.e;
            ResolvedRecipient resolvedRecipient = tlkVar.a;
            resolvedRecipient.getClass();
            this.a = bool;
            this.b = 1;
            this.c = 1;
            ConversationId conversationId = tlkVar.b;
            barn.b(conversationId.b());
            obj = ((cpjw) tkuVar.d.b()).c(cpkg.a(1 == (9069 & 1) ? null : bool, (9069 & 2) != 0 ? null : true, (9069 & 4) != 0 ? csdl.b : null, (9069 & 16) != 0 ? null : conversationId, null, (9069 & 128) != 0 ? null : resolvedRecipient, (!((9069 & 512) == 0)) | false, (9069 & 1024) != 0 ? null : fdbq.f(bool, true) ? elka.CONVERSATION_FROM_UNBLOCK_ACTION : elka.CONVERSATION_FROM_UNSPAM_ACTION, 3, tlkVar.f, (9069 & 8192) != 0 ? 2 : 4, (9069 & 16384) != 0 ? null : null), this);
            if (obj != fcylVar) {
                i = 1;
                obj2 = bool;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        i = this.b;
        Object obj3 = this.a;
        fctl.b(obj);
        obj2 = obj3;
        boolean z = 1 == i;
        final cpkr cpkrVar = (cpkr) obj;
        this.f.a();
        final tlk tlkVar2 = this.e;
        final tku tkuVar2 = this.d;
        ResolvedRecipient resolvedRecipient2 = tlkVar2.a;
        resolvedRecipient2.getClass();
        String string = resolvedRecipient2.g().G(true).toString();
        Boolean boolValueOf = Boolean.valueOf(z);
        fdae fdaeVar = cpkrVar == null ? new fdae() { // from class: tkq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        } : new fdae() { // from class: tkr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                tlk tlkVar3 = tlkVar2;
                ResolvedRecipient resolvedRecipient3 = tlkVar3.a;
                resolvedRecipient3.getClass();
                cpkh cpkhVarC = cpkg.c(cpkrVar, elka.CONVERSATION_FROM_UNBLOCK_ACTION, tlkVar3.f);
                tku tkuVar3 = tkuVar2;
                auvw.k(tkuVar3.a, tkuVar3.b, null, new tkt(tkuVar3, cpkhVarC, resolvedRecipient3, null), 2);
                return fctx.a;
            }
        };
        tiy tiyVar = tkuVar2.g;
        this.a = null;
        this.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new tks(this.d, this.e, this.f, fcxyVar);
    }
}
