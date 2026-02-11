package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akbi implements ajzi {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/DestinationPopulationOpenConversationListener");
    private final awnf b;
    private final fcsu c;
    private final fdjx d;
    private final cohg e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akbi(awnf awnfVar, fcsu fcsuVar, fdjx fdjxVar) {
        awnfVar.getClass();
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.b = awnfVar;
        this.c = fcsuVar;
        this.d = fdjxVar;
        this.e = new cohf("DestinationPopulationOpenConversationListener::onConversationOpened");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajzi
    public final eieu a() {
        return this.e.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajzi
    public final eiju b(BugleConversation bugleConversation, ajlm ajlmVar) {
        ajlmVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new akbf(this, bugleConversation, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d0, code lost:
    
        if (d(r14, r15, r0) == r1) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0180, code lost:
    
        if (defpackage.fdxs.c(r14, r0) == r1) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0111 A[PHI: r14 r15
      0x0111: PHI (r14v18 com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation) = 
      (r14v16 com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation)
      (r14v31 com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation)
     binds: [B:43:0x010f, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x0111: PHI (r15v26 java.lang.Object) = (r15v25 java.lang.Object), (r15v1 java.lang.Object) binds: [B:43:0x010f, B:18:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(BugleConversation bugleConversation, fcxy fcxyVar) throws Throwable {
        akbg akbgVar;
        awjl awjlVar;
        if (fcxyVar instanceof akbg) {
            akbgVar = (akbg) fcxyVar;
            int i = akbgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akbgVar.c = i - Integer.MIN_VALUE;
            } else {
                akbgVar = new akbg(this, fcxyVar);
            }
        }
        Object objC = akbgVar.a;
        Object obj = fcyl.a;
        int i2 = akbgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            DefaultConversation defaultConversation = (DefaultConversation) bugleConversation;
            eiju eijuVarB = defaultConversation.f.b();
            eijuVarB.getClass();
            akbgVar.d = defaultConversation;
            akbgVar.c = 1;
            objC = fdxs.c(eijuVarB, akbgVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    bugleConversation = akbgVar.d;
                    fctl.b(objC);
                    objC.getClass();
                    eiju eijuVarR = ((ResolvedRecipient) fcva.X((List) objC)).r();
                    eijuVarR.getClass();
                    akbgVar.d = (DefaultConversation) bugleConversation;
                    akbgVar.c = 4;
                    objC = fdxs.c(eijuVarR, akbgVar);
                    if (objC != obj) {
                        awjlVar = (awjl) objC;
                        if (!fdbq.f(awjlVar, awjl.a)) {
                        }
                    }
                    return obj;
                }
                if (i2 == 4) {
                    bugleConversation = akbgVar.d;
                    fctl.b(objC);
                    awjlVar = (awjl) objC;
                    if (!fdbq.f(awjlVar, awjl.a)) {
                        ekrw ekrwVarE = a.e();
                        ekrwVarE.X(eksq.a, "BugleCME");
                        ekrd ekrdVar = (ekrd) ekrwVarE;
                        ekrdVar.X(cqnc.t, ((DefaultConversation) bugleConversation).a);
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/DestinationPopulationOpenConversationListener", "onConversationOpenedInner", 104, "DestinationPopulationOpenConversationListener.kt")).q("Recipient does not have a destination token, so not updating the conversation.");
                        return fctx.a;
                    }
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleCME");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH;
                    BugleConversationId bugleConversationId = ((DefaultConversation) bugleConversation).a;
                    ekrdVar2.X(cqnc.t, bugleConversationId);
                    ekrdVar2.X(cqnc.ag, awjlVar);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/DestinationPopulationOpenConversationListener", "onConversationOpenedInner", 111, "DestinationPopulationOpenConversationListener.kt")).q("Setting the destination token for the one to one conversation.");
                    ajvr ajvrVar = (ajvr) this.c.b();
                    awjlVar.getClass();
                    eiju eijuVarQ = ajvrVar.Q(bugleConversationId, awjlVar);
                    akbgVar.d = null;
                    akbgVar.c = 5;
                } else if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            fctl.b(objC);
            return fctx.a;
        }
        bugleConversation = akbgVar.d;
        fctl.b(objC);
        ajts ajtsVar = (ajts) objC;
        ajtsVar.getClass();
        if (bvdi.e(ajtsVar.A()) || ajtsVar.I() != elwp.SEND_MODE_AUTO) {
            ekrw ekrwVarE2 = a.e();
            ekrwVarE2.X(eksq.a, "BugleCME");
            ekrd ekrdVar3 = (ekrd) ekrwVarE2;
            ekrdVar3.X(cqnc.t, ((DefaultConversation) bugleConversation).a);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/DestinationPopulationOpenConversationListener", "onConversationOpenedInner", 84, "DestinationPopulationOpenConversationListener.kt")).q("Not updating the destination token for xms conversation.");
            return fctx.a;
        }
        if (!fdbq.f(ajtsVar.G(), awjl.a)) {
            ekrw ekrwVarE3 = a.e();
            ekrwVarE3.X(eksq.a, "BugleCME");
            ekrd ekrdVar4 = (ekrd) ekrwVarE3;
            ekrdVar4.X(cqnc.t, ((DefaultConversation) bugleConversation).a);
            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/DestinationPopulationOpenConversationListener", "onConversationOpenedInner", 91, "DestinationPopulationOpenConversationListener.kt")).q("Destination token already populated for the conversation, not updating.");
            return fctx.a;
        }
        if (bvdi.d(ajtsVar.A())) {
            akbgVar.d = null;
            akbgVar.c = 2;
        } else {
            if (ajtsVar.c() == ajlj.GROUP) {
                throw new IllegalStateException("Check failed.");
            }
            DefaultConversation defaultConversation2 = (DefaultConversation) bugleConversation;
            eiju eijuVarB2 = defaultConversation2.d.b();
            eijuVarB2.getClass();
            akbgVar.d = defaultConversation2;
            akbgVar.c = 3;
            objC = fdxs.c(eijuVarB2, akbgVar);
            if (objC != obj) {
                objC.getClass();
                eiju eijuVarR2 = ((ResolvedRecipient) fcva.X((List) objC)).r();
                eijuVarR2.getClass();
                akbgVar.d = (DefaultConversation) bugleConversation;
                akbgVar.c = 4;
                objC = fdxs.c(eijuVarR2, akbgVar);
                if (objC != obj) {
                }
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v13, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        if (defpackage.fdxs.c(r11, r0) == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(BugleConversation bugleConversation, ajts ajtsVar, fcxy fcxyVar) throws Throwable {
        akbh akbhVar;
        BugleConversation bugleConversation2;
        awnf awnfVar;
        if (fcxyVar instanceof akbh) {
            akbhVar = (akbh) fcxyVar;
            int i = akbhVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akbhVar.d = i - Integer.MIN_VALUE;
            } else {
                akbhVar = new akbh(this, fcxyVar);
            }
        }
        Object obj = akbhVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = akbhVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            String strN = ajtsVar.N();
            if (strN == null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleCME");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.t, ((DefaultConversation) bugleConversation).a);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/DestinationPopulationOpenConversationListener", "updateRcsGroup", 124, "DestinationPopulationOpenConversationListener.kt")).q("RCS group conversation does not contain a group ID");
                return fctx.a;
            }
            awnf awnfVar2 = this.b;
            akbhVar.e = (DefaultConversation) bugleConversation;
            akbhVar.a = awnfVar2;
            akbhVar.d = 1;
            Object objM = awnfVar2.m(strN, akbhVar);
            if (objM != fcylVar) {
                bugleConversation2 = bugleConversation;
                awnfVar = awnfVar2;
                obj = objM;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        Object obj2 = akbhVar.a;
        bugleConversation2 = akbhVar.e;
        fctl.b(obj);
        awnfVar = obj2;
        awjl awjlVarA = awnfVar.a((awpx) obj);
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleCME");
        ekrd ekrdVar2 = (ekrd) ekrwVarH;
        BugleConversationId bugleConversationId = ((DefaultConversation) bugleConversation2).a;
        ekrdVar2.X(cqnc.t, bugleConversationId);
        ekrdVar2.X(cqnc.ag, awjlVarA);
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/api/messaging/conversation/bugle/destination/DestinationPopulationOpenConversationListener", "updateRcsGroup", 132, "DestinationPopulationOpenConversationListener.kt")).q("Setting the destination token for the RCS group conversation.");
        eiju eijuVarQ = ((ajvr) this.c.b()).Q(bugleConversationId, awjlVarA);
        akbhVar.e = null;
        akbhVar.a = null;
        akbhVar.d = 2;
    }
}
