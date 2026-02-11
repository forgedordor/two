package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akku extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ akkv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akku(akkv akkvVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = akkvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akku) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079 A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        akkx akkxVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.c.d.b();
            eijuVarB.getClass();
            this.b = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj != fcylVar) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                return obj;
            }
            Object obj2 = this.a;
            fctl.b(obj);
            akkxVar = obj2;
            akkv akkvVar = this.c;
            ekgb ekgbVar = (ekgb) obj;
            akcv akcvVar = (akcv) akkvVar.a.b();
            ekgbVar.getClass();
            akkxVar.getClass();
            ConversationId conversationIdD = akkvVar.b.d();
            this.a = null;
            this.b = 3;
            Object objA = akcvVar.a(ekgbVar, akkxVar, akkvVar.c, conversationIdD, false, this);
            return objA != fcylVar ? fcylVar : objA;
        }
        fctl.b(obj);
        akkx akkxVar2 = (akkx) obj;
        eiju eijuVarB2 = this.c.b.g().b();
        eijuVarB2.getClass();
        this.a = akkxVar2;
        this.b = 2;
        Object objC = fdxs.c(eijuVarB2, this);
        if (objC != fcylVar) {
            akkxVar = akkxVar2;
            obj = objC;
            akkv akkvVar2 = this.c;
            ekgb ekgbVar2 = (ekgb) obj;
            akcv akcvVar2 = (akcv) akkvVar2.a.b();
            ekgbVar2.getClass();
            akkxVar.getClass();
            ConversationId conversationIdD2 = akkvVar2.b.d();
            this.a = null;
            this.b = 3;
            Object objA2 = akcvVar2.a(ekgbVar2, akkxVar, akkvVar2.c, conversationIdD2, false, this);
            if (objA2 != fcylVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akku(this.c, fcxyVar);
    }
}
