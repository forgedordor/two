package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ajwg implements ajwc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/ConversationLeaverImpl");
    public final fcyh b;
    public final fcsu c;
    private final fdjx d;
    private final cijw e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajwg(fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, cijw cijwVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar2.getClass();
        cijwVar.getClass();
        this.d = fdjxVar;
        this.b = fcyhVar;
        this.c = fcsuVar;
        this.e = cijwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajwc
    public final eiju a(Conversation conversation, int i, auib auibVar) {
        auibVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new ajwe(this, conversation, i, auibVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ciju cijuVar, fcxy fcxyVar) throws Throwable {
        ajwf ajwfVar;
        if (fcxyVar instanceof ajwf) {
            ajwfVar = (ajwf) fcxyVar;
            int i = ajwfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajwfVar.c = i - Integer.MIN_VALUE;
            } else {
                ajwfVar = new ajwf(this, fcxyVar);
            }
        }
        Object objC = ajwfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ajwfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.e.a(cijuVar);
            ajwfVar.c = 1;
            objC = fdxs.c(eijuVarA, ajwfVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return Boolean.valueOf(((cbcw) objC).e());
        }
        fctl.b(objC);
        eiju eijuVarA2 = ((cazi) objC).a();
        eijuVarA2.getClass();
        ajwfVar.c = 2;
        objC = fdxs.c(eijuVarA2, ajwfVar);
    }
}
