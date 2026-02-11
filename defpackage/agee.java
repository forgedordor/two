package defpackage;

import android.app.PendingIntent;
import android.content.IntentSender;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.InvalidConversationId;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agee implements afyy {
    private final cdoj a;
    private final agax b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agee(cdoj cdojVar, agax agaxVar) {
        cdojVar.getClass();
        this.a = cdojVar;
        this.b = agaxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b(Lafzx;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r9 != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
    
        if (r9 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
    
        if (r9 != r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.afyy
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(agec agecVar, fcxy fcxyVar) throws Throwable {
        aged agedVar;
        PendingIntent pendingIntent;
        if (fcxyVar instanceof aged) {
            agedVar = (aged) fcxyVar;
            int i = agedVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agedVar.c = i - Integer.MIN_VALUE;
            } else {
                agedVar = new aged(this, fcxyVar);
            }
        }
        Object objA = agedVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agedVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ConversationId conversationId = agecVar.a;
            if (conversationId instanceof InvalidConversationId) {
                List list = agecVar.b;
                if (list.isEmpty()) {
                    throw new IllegalArgumentException("Either ConversationId or messaging identities must be provided.");
                }
                cdoj cdojVar = this.a;
                agedVar.c = 2;
                Object objB = cdojVar.c.b();
                objB.getClass();
                objA = fdin.a(eicg.a((fcyh) objB), new cdog(null, list, cdojVar), agedVar);
            } else {
                cdoj cdojVar2 = this.a;
                String strB = conversationId.b();
                strB.getClass();
                agedVar.c = 1;
                objA = cdojVar2.a(strB, agedVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objA);
            pendingIntent = (PendingIntent) objA;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return ((adh) objA).a == -1 ? agef.a : agef.b;
            }
            fctl.b(objA);
            pendingIntent = (PendingIntent) objA;
        }
        if (pendingIntent == null) {
            return agef.b;
        }
        IntentSender intentSender = pendingIntent.getIntentSender();
        intentSender.getClass();
        adt adtVar = new adt(intentSender, null, 0, 0);
        agax agaxVar = this.b;
        aep aepVar = new aep();
        agedVar.c = 3;
        objA = agaxVar.a("PARENTAL_APPROVAL_DIALOG_KEY", aepVar, adtVar, null, agedVar);
    }
}
