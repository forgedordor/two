package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.rbm.RbmConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akmk extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ ConversationId f;
    final /* synthetic */ akml g;
    final /* synthetic */ aoer h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akmk(ConversationId conversationId, akml akmlVar, aoer aoerVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = conversationId;
        this.g = akmlVar;
        this.h = aoerVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akmk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:8:0x0015 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009f, code lost:
    
        if (defpackage.fdxs.c(r2, r9) != r0) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00b1: MOVE (r1 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:178), block:B:30:0x00b1 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        akml akmlVar;
        aoer aoerVar;
        eieu eieuVar;
        ConversationId conversationId;
        eieu eieuVar2;
        Object obj3 = fcyl.a;
        ?? r1 = this.e;
        try {
            try {
                if (r1 == 0) {
                    fctl.b(obj);
                    ConversationId conversationId2 = this.f;
                    akml akmlVar2 = this.g;
                    aoer aoerVar2 = this.h;
                    eieu eieuVarA = eiiy.a("RbmConversationRepository#setActiveSelfIdentity");
                    if (!(conversationId2 instanceof RbmConversationId)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    eiju eijuVarX = ((ajvr) akmlVar2.b.b()).x(((RbmConversationId) conversationId2).b, aoerVar2);
                    eijuVarX.getClass();
                    this.a = eieuVarA;
                    this.b = conversationId2;
                    this.c = akmlVar2;
                    this.d = aoerVar2;
                    this.e = 1;
                    Object objC = fdxs.c(eijuVarX, this);
                    if (objC != obj3) {
                        akmlVar = akmlVar2;
                        obj = objC;
                        aoerVar = aoerVar2;
                        eieuVar = eieuVarA;
                        conversationId = conversationId2;
                    }
                    return obj3;
                }
                if (r1 != 1) {
                    obj3 = (Boolean) this.b;
                    ?? r12 = this.a;
                    fctl.b(obj);
                    eieuVar2 = r12;
                    fczl.a(eieuVar2, null);
                    obj3.getClass();
                    return obj3;
                }
                ?? r13 = this.d;
                ?? r2 = this.c;
                ConversationId conversationId3 = (ConversationId) this.b;
                ?? r5 = this.a;
                fctl.b(obj);
                aoerVar = r13;
                eieuVar = r5;
                conversationId = conversationId3;
                akmlVar = r2;
                Boolean bool = (Boolean) obj;
                if (bool.booleanValue()) {
                    bydc bydcVar = (bydc) akmlVar.d.b();
                    ConversationIdType conversationIdType = ((RbmConversationId) conversationId).a;
                    conversationIdType.getClass();
                    eiju eijuVarH = bydcVar.h(conversationIdType, aoerVar.h(), Optional.of(aoerVar));
                    this.a = eieuVar;
                    this.b = bool;
                    this.c = null;
                    this.d = null;
                    this.e = 2;
                }
                obj3 = bool;
                eieuVar2 = eieuVar;
                fczl.a(eieuVar2, null);
                obj3.getClass();
                return obj3;
            } catch (Throwable th) {
                th = th;
                try {
                    throw th;
                } catch (Throwable th2) {
                    fczl.a(r1, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            r1 = obj2;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akmk(this.f, this.g, this.h, fcxyVar);
    }
}
