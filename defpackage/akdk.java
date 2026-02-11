package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akdk extends fcyz implements fdat {
    int a;
    final /* synthetic */ akdm b;
    final /* synthetic */ efoi c;
    final /* synthetic */ akdl d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akdk(akdm akdmVar, efoi efoiVar, akdl akdlVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = akdmVar;
        this.c = efoiVar;
        this.d = akdlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akdk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0040, code lost:
    
        if (defpackage.fdxs.c(r5, r4) == r0) goto L13;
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
        eiju eijuVarP = this.b.b.p(this.c.c);
        this.a = 1;
        obj = fdxs.c(eijuVarP, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        akdm akdmVar = this.b;
        BugleConversationId bugleConversationId = new BugleConversationId(this.c.a);
        akdl akdlVar = this.d;
        eiju eijuVarQ = akdmVar.a.q(bugleConversationId, akdlVar, (ResolvedRecipient) obj);
        eijuVarQ.getClass();
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akdk(this.b, this.c, this.d, fcxyVar);
    }
}
