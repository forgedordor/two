package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgsl implements cgst {
    private final cgst a;
    private final cgss b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgsl(fdjx fdjxVar, cgst cgstVar) {
        fdjxVar.getClass();
        this.a = cgstVar;
        this.b = new cgss();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgst
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(axcm axcmVar, ConversationIdType conversationIdType, fcxy fcxyVar) {
        cgsk cgskVar;
        Object objB;
        if (fcxyVar instanceof cgsk) {
            cgskVar = (cgsk) fcxyVar;
            int i = cgskVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgskVar.c = i - Integer.MIN_VALUE;
            } else {
                cgskVar = new cgsk(this, fcxyVar);
            }
        }
        Object obj = cgskVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgskVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cgss cgssVar = this.b;
            axcmVar.getClass();
            conversationIdType.getClass();
            cgsr cgsrVar = (cgsr) cgssVar.a.get(new cgsv(axcmVar, conversationIdType));
            if (cgsrVar != null) {
                return cgsrVar;
            }
            cgst cgstVar = this.a;
            cgskVar.d = axcmVar;
            cgskVar.e = conversationIdType;
            cgskVar.c = 1;
            objB = cgstVar.b(axcmVar, conversationIdType, cgskVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationIdType = cgskVar.e;
            axcmVar = cgskVar.d;
            fctl.b(obj);
            objB = ((fctk) obj).a;
        }
        cgsr cgsrVar2 = (cgsr) (true != (objB instanceof fctj) ? objB : null);
        if (cgsrVar2 == null) {
            return objB;
        }
        cgss cgssVar2 = this.b;
        axcmVar.getClass();
        conversationIdType.getClass();
        cgssVar2.a.put(new cgsv(axcmVar, conversationIdType), cgsrVar2);
        return objB;
    }
}
