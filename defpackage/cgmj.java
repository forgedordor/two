package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgmj {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/notification2o/incomingmessage/ConversationAndMessagesDataCreatorExtension");
    public final fdjx b;
    public final cgpw c;
    public final cgph d;
    public final Context e;
    private final fcsu f;
    private final arpr g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgmj(fcsu fcsuVar, fdjx fdjxVar, cgpw cgpwVar, arpr arprVar, cgph cgphVar, Context context) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        cgpwVar.getClass();
        arprVar.getClass();
        cgphVar.getClass();
        context.getClass();
        this.f = fcsuVar;
        this.b = fdjxVar;
        this.c = cgpwVar;
        this.g = arprVar;
        this.d = cgphVar;
        this.e = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cgov cgovVar, ConversationId conversationId, fcxy fcxyVar) throws Throwable {
        cgmi cgmiVar;
        int i;
        int iA;
        if (fcxyVar instanceof cgmi) {
            cgmiVar = (cgmi) fcxyVar;
            int i2 = cgmiVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cgmiVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cgmiVar = new cgmi(this, fcxyVar);
            }
        }
        Object objC = cgmiVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cgmiVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            if (!this.g.a()) {
                return cgrc.b;
            }
            if ((cgovVar.b & 2) != 0 && (iA = cgou.a((i = cgovVar.d))) != 0 && iA != 1) {
                int iA2 = cgou.a(i);
                int i4 = (iA2 != 0 ? iA2 : 1) - 1;
                return i4 != 2 ? i4 != 3 ? i4 != 4 ? cgrc.b : cgrc.e : cgrc.d : cgrc.c;
            }
            eiju eijuVarL = ((ajln) this.f.b()).l(conversationId);
            eijuVarL.getClass();
            cgmiVar.c = 1;
            objC = fdxs.c(eijuVarL, cgmiVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return (cgrc) objC;
    }
}
