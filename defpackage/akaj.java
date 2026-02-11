package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akaj implements akbd {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/BugleConversationDestinationTokenUpdater");
    private final fcsu b;
    private final fdjx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akaj(fcsu fcsuVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.b = fcsuVar;
        this.c = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c7, code lost:
    
        if (defpackage.fdxs.c(r9, r0) == r1) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ResolvedRecipient resolvedRecipient, ajts ajtsVar, fcxy fcxyVar) throws Throwable {
        akai akaiVar;
        ajts ajtsVar2;
        if (fcxyVar instanceof akai) {
            akaiVar = (akai) fcxyVar;
            int i = akaiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akaiVar.d = i - Integer.MIN_VALUE;
            } else {
                akaiVar = new akai(this, fcxyVar);
            }
        }
        Object objC = akaiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = akaiVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarR = resolvedRecipient.r();
            eijuVarR.getClass();
            akaiVar.a = ajtsVar;
            akaiVar.d = 1;
            objC = fdxs.c(eijuVarR, akaiVar);
            ajtsVar2 = ajtsVar;
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        Object obj = akaiVar.a;
        fctl.b(objC);
        ajtsVar2 = obj;
        awjl awjlVar = (awjl) objC;
        if (fdbq.f(awjlVar, awjl.a)) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleCME");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.t, ajtsVar2.d());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/BugleConversationDestinationTokenUpdater", "updateDestinationToken", 71, "BugleConversationDestinationTokenUpdater.kt")).q("Recipient should have a valid destination token for an RCS conversation.");
            return fctx.a;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleCME");
        ekrd ekrdVar2 = (ekrd) ekrwVarH;
        ekrdVar2.X(cqnc.t, ajtsVar2.d());
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/BugleConversationDestinationTokenUpdater", "updateDestinationToken", 77, "BugleConversationDestinationTokenUpdater.kt")).q("Updating the destination token for the RCS conversation.");
        ajvr ajvrVar = (ajvr) this.b.b();
        ConversationId conversationIdD = ajtsVar2.d();
        conversationIdD.getClass();
        awjlVar.getClass();
        eiju eijuVarQ = ajvrVar.Q(conversationIdD, awjlVar);
        akaiVar.a = null;
        akaiVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akbd
    public final void b(ajts ajtsVar, List list) {
        ajtsVar.getClass();
        list.getClass();
        if (!fdbq.f(ajtsVar.G(), awjl.a)) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleCME");
            ekrd ekrdVar = (ekrd) ekrwVarE;
            ekrdVar.X(cqnc.t, ajtsVar.d());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/BugleConversationDestinationTokenUpdater", "onConversationRcs", 44, "BugleConversationDestinationTokenUpdater.kt")).q("Not updating token for conversation, since it's already set.");
            return;
        }
        if (ajtsVar.c() != ajlj.GROUP) {
            auvw.m(this.c, null, new akah(this, list, ajtsVar, null), 3);
            return;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleCME");
        ekrd ekrdVar2 = (ekrd) ekrwVarH;
        ekrdVar2.X(cqnc.t, ajtsVar.d());
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/BugleConversationDestinationTokenUpdater", "onConversationRcs", 51, "BugleConversationDestinationTokenUpdater.kt")).q("Not updating destination token for a RCS group conversation. This should be done elsewhere.");
    }
}
