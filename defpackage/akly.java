package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akly extends fcyz implements fdat {
    int a;
    final /* synthetic */ aklz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akly(aklz aklzVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = aklzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akly) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r4 == r0) goto L17;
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
            obj.getClass();
            return obj;
        }
        aklz aklzVar = this.b;
        this.a = 1;
        obj = aklzVar.a(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        Conversation conversation = (Conversation) obj;
        if (conversation == null) {
            return fcvo.a;
        }
        eiju eijuVarD = conversation.j().d();
        this.a = 2;
        obj = fdxs.c(eijuVarD, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akly(this.b, fcxyVar);
    }
}
