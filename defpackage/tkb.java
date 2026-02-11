package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tkb extends fcyz implements fdat {
    int a;
    Object b;
    int c;
    final /* synthetic */ tkd d;
    final /* synthetic */ tlk e;
    final /* synthetic */ ahat f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tkb(tkd tkdVar, tlk tlkVar, ahat ahatVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = tkdVar;
        this.e = tlkVar;
        this.f = ahatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tkb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c1, code lost:
    
        if (r7.a(r8, r9, (java.lang.Boolean) r4, r1, r14) == r0) goto L34;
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
            tkd tkdVar = this.d;
            Boolean bool = tkdVar.e.d ? true : null;
            tlk tlkVar = this.e;
            ResolvedRecipient resolvedRecipient = tlkVar.a;
            resolvedRecipient.getClass();
            cczi ccziVar = crtr.a;
            int i3 = true != ((Boolean) ((cczi) crtr.T.get()).e()).booleanValue() ? 4 : 3;
            this.b = bool;
            this.a = 1;
            this.c = 1;
            ConversationId conversationId = tlkVar.b;
            barn.b(conversationId.b());
            obj = ((cpjw) tkdVar.d.b()).c(cpkg.a(1 == (9069 & 1) ? null : true, (9069 & 2) != 0 ? null : bool, (9069 & 4) != 0 ? csdl.b : null, (9069 & 16) != 0 ? null : conversationId, null, (9069 & 128) != 0 ? null : resolvedRecipient, (!((9069 & 512) == 0)) | false, (9069 & 1024) != 0 ? null : fdbq.f(true, true) ? elka.CONVERSATION_FROM_UNBLOCK_ACTION : elka.CONVERSATION_FROM_UNSPAM_ACTION, 3, tlkVar.f, (9069 & 8192) != 0 ? 2 : i3, (9069 & 16384) != 0 ? null : null), this);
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
        i = this.a;
        obj2 = this.b;
        fctl.b(obj);
        boolean z = 1 == i;
        final cpkr cpkrVar = (cpkr) obj;
        this.f.a();
        final tlk tlkVar2 = this.e;
        final tkd tkdVar2 = this.d;
        ResolvedRecipient resolvedRecipient2 = tlkVar2.a;
        resolvedRecipient2.getClass();
        String string = resolvedRecipient2.g().G(true).toString();
        Boolean boolValueOf = Boolean.valueOf(z);
        fdae fdaeVar = cpkrVar != null ? new fdae() { // from class: tjz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                tlk tlkVar3 = tlkVar2;
                ResolvedRecipient resolvedRecipient3 = tlkVar3.a;
                resolvedRecipient3.getClass();
                cpkh cpkhVarC = cpkg.c(cpkrVar, elka.CONVERSATION_FROM_UNBLOCK_ACTION, tlkVar3.f);
                tkd tkdVar3 = tkdVar2;
                auvw.k(tkdVar3.a, tkdVar3.b, null, new tkc(tkdVar3, cpkhVarC, resolvedRecipient3, null), 2);
                return fctx.a;
            }
        } : new fdae() { // from class: tka
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        };
        tiy tiyVar = tkdVar2.g;
        this.b = null;
        this.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new tkb(this.d, this.e, this.f, fcxyVar);
    }
}
