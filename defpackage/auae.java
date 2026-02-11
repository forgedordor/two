package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auae implements atzy {
    private final ajln a;
    private final aofc b;
    private final aoew c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auae(ajln ajlnVar, aofc aofcVar, aoew aoewVar) {
        ajlnVar.getClass();
        aofcVar.getClass();
        aoewVar.getClass();
        this.a = ajlnVar;
        this.b = aofcVar;
        this.c = aoewVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atzy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(awjl awjlVar, fcxy fcxyVar) throws Throwable {
        auac auacVar;
        if (fcxyVar instanceof auac) {
            auacVar = (auac) fcxyVar;
            int i = auacVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                auacVar.c = i - Integer.MIN_VALUE;
            } else {
                auacVar = new auac(this, fcxyVar);
            }
        }
        Object objC = auacVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = auacVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarI = this.a.i(awjlVar);
            eijuVarI.getClass();
            auacVar.c = 1;
            objC = fdxs.c(eijuVarI, auacVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ConversationId conversationId = (ConversationId) objC;
        return conversationId != null ? barn.b(conversationId.b()) : barn.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
    
        if (r11 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atzy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(awjl awjlVar, axcm axcmVar, ajsm ajsmVar, fcxy fcxyVar) throws Throwable {
        auad auadVar;
        awjl awjlVar2;
        Object obj;
        ajsm ajsmVar2;
        aoer aoerVar;
        if (fcxyVar instanceof auad) {
            auadVar = (auad) fcxyVar;
            int i = auadVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                auadVar.d = i - Integer.MIN_VALUE;
            } else {
                auadVar = new auad(this, fcxyVar);
            }
        }
        Object objA = auadVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = auadVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            aoew aoewVar = this.c;
            auadVar.e = awjlVar;
            auadVar.f = ajsmVar;
            auadVar.d = 1;
            objA = aoewVar.a(axcmVar, auadVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            ajsmVar = auadVar.f;
            awjlVar = auadVar.e;
            fctl.b(objA);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return barn.b(((ConversationId) objA).b());
            }
            obj = auadVar.a;
            ajsmVar2 = auadVar.f;
            awjlVar2 = auadVar.e;
            fctl.b(objA);
            objA.getClass();
            aoerVar = (aoer) fdct.b((Optional) objA);
            if (aoerVar != null) {
                throw new IllegalStateException(a.h(obj, "Received empty SelfIdentity, for the given SelfIdentityId: ", "."));
            }
            eiju eijuVarN = this.a.n(awjlVar2, aoerVar, ajsmVar2);
            eijuVarN.getClass();
            auadVar.e = null;
            auadVar.f = null;
            auadVar.a = null;
            auadVar.d = 3;
            objA = fdxs.c(eijuVarN, auadVar);
        }
        SelfIdentityId selfIdentityId = (SelfIdentityId) objA;
        eiju eijuVarE = this.b.e(selfIdentityId);
        auadVar.e = awjlVar;
        auadVar.f = ajsmVar;
        auadVar.a = selfIdentityId;
        auadVar.d = 2;
        Object objC = fdxs.c(eijuVarE, auadVar);
        if (objC != fcylVar) {
            ajsm ajsmVar3 = ajsmVar;
            awjlVar2 = awjlVar;
            obj = selfIdentityId;
            objA = objC;
            ajsmVar2 = ajsmVar3;
            objA.getClass();
            aoerVar = (aoer) fdct.b((Optional) objA);
            if (aoerVar != null) {
            }
        }
        return fcylVar;
    }
}
