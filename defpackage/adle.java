package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class adle extends fcyz implements fdat {
    int a;
    final /* synthetic */ adlf b;
    final /* synthetic */ boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public adle(adlf adlfVar, boolean z, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = adlfVar;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((adle) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r8 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        if (r8 == r0) goto L27;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            adlf adlfVar = this.b;
            adlfVar.g.f(true);
            ConversationId conversationId = null;
            if (this.c) {
                ajln ajlnVar = (ajln) adlfVar.e.b();
                aoer aoerVar = adlfVar.i;
                if (aoerVar == null) {
                    fdbq.c("selfIdentity");
                    aoerVar = null;
                }
                ConversationId conversationId2 = adlfVar.h;
                if (conversationId2 == null) {
                    fdbq.c("conversationId");
                } else {
                    conversationId = conversationId2;
                }
                eiju eijuVarF = ajlnVar.f(aoerVar, conversationId);
                eijuVarF.getClass();
                this.a = 1;
                obj = fdxs.c(eijuVarF, this);
            } else {
                ajln ajlnVar2 = (ajln) adlfVar.e.b();
                aoer aoerVar2 = adlfVar.i;
                if (aoerVar2 == null) {
                    fdbq.c("selfIdentity");
                    aoerVar2 = null;
                }
                ConversationId conversationId3 = adlfVar.h;
                if (conversationId3 == null) {
                    fdbq.c("conversationId");
                } else {
                    conversationId = conversationId3;
                }
                eiju eijuVarG = ajlnVar2.g(aoerVar2, conversationId);
                eijuVarG.getClass();
                this.a = 2;
                obj = fdxs.c(eijuVarG, this);
            }
            return fcylVar;
        }
        if (i != 1) {
        }
        adlf adlfVar2 = this.b;
        adlfVar2.g.f(false);
        adlfVar2.f.f(Boolean.valueOf(this.c));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new adle(this.b, this.c, fcxyVar);
    }
}
