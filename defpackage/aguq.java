package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.time.Duration;
import j$.util.Optional;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aguq extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ agur e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aguq(agur agurVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = agurVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aguq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v40, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e5, code lost:
    
        if (r2 != r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0116, code lost:
    
        if (r10 == r0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0196, code lost:
    
        if (r2 != r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0249, code lost:
    
        if (r4.a(r3, r8, (com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient) r2, r17) != r0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0296, code lost:
    
        if (r2 != r0) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a0 A[PHI: r8 r9
      0x01a0: PHI (r8v11 aoer) = (r8v6 aoer), (r8v6 aoer), (r8v12 aoer) binds: [B:39:0x017b, B:41:0x0183, B:45:0x019e] A[DONT_GENERATE, DONT_INLINE]
      0x01a0: PHI (r9v10 com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient) = 
      (r9v5 com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient)
      (r9v5 com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient)
      (r9v16 com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient)
     binds: [B:39:0x017b, B:41:0x0183, B:45:0x019e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d8 A[PHI: r2 r8 r9
      0x01d8: PHI (r2v51 com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient) = 
      (r2v41 com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient)
      (r2v53 com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient)
     binds: [B:50:0x01d6, B:8:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x01d8: PHI (r8v15 aoer) = (r8v11 aoer), (r8v17 aoer) binds: [B:50:0x01d6, B:8:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x01d8: PHI (r9v18 java.lang.Object) = (r9v15 java.lang.Object), (r9v26 java.lang.Object) binds: [B:50:0x01d6, B:8:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x024d A[PHI: r2
      0x024d: PHI (r2v54 com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient) = 
      (r2v51 com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient)
      (r2v57 com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient)
     binds: [B:52:0x01de, B:56:0x01fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v29, types: [addt, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0116 -> B:29:0x011a). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Iterator it;
        Object next;
        aoer aoerVar;
        Recipient recipientH;
        Object objC2;
        Object objC3;
        aoer aoerVar2;
        Recipient recipient;
        Object objG;
        Object objF;
        Object objC4;
        Object objC5;
        fcyl fcylVar = fcyl.a;
        switch (this.d) {
            case 0:
                fctl.b(obj);
                if (!((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() || !((Boolean) ((cczi) crbf.aG.get()).e()).booleanValue()) {
                    return cbcw.i();
                }
                agur agurVar = this.e;
                if (!((crnp) agurVar.j.b()).d()) {
                    ekrw ekrwVarE = agur.a.e();
                    ekrwVarE.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/penpal/conversation/autogenerate/PenpalConversationAutoGenerateHandler$processPendingWorkItemAsync$1", "invokeSuspend", 79, "PenpalConversationAutoGenerateHandler.kt")).q("skip auto-generate penpal conversation since GM is not default SMS app");
                    return cbcw.i();
                }
                eiju eijuVarB = ((aofc) agurVar.h.b()).a().b();
                eijuVarB.getClass();
                this.d = 1;
                objC = fdxs.c(eijuVarB, this);
                break;
            case 1:
                fctl.b(obj);
                objC = obj;
                ekgb ekgbVar = (ekgb) objC;
                ekgbVar.getClass();
                it = ekgbVar.iterator();
                if (!it.hasNext()) {
                    next = it.next();
                    aoer aoerVar3 = (aoer) next;
                    eiju eijuVarB2 = aoerVar3.f().b();
                    eijuVarB2.getClass();
                    this.a = it;
                    this.b = next;
                    this.c = aoerVar3;
                    this.d = 2;
                    objC3 = fdxs.c(eijuVarB2, this);
                    aoerVar2 = aoerVar3;
                    break;
                } else {
                    next = null;
                    aoerVar = (aoer) next;
                    if (aoerVar != null) {
                        ekrw ekrwVarE2 = agur.a.e();
                        ekrwVarE2.X(eksq.a, "Bugle");
                        ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/penpal/conversation/autogenerate/PenpalConversationAutoGenerateHandler$processPendingWorkItemAsync$1", "invokeSuspend", 93, "PenpalConversationAutoGenerateHandler.kt")).q("skip auto-generate penpal conversation since user doesn't have Rcs.");
                        return cbcw.i();
                    }
                    agur agurVar2 = this.e;
                    recipientH = ((anty) agurVar2.f.b()).h(((alrj) agurVar2.e.b()).v());
                    if (((Boolean) ((cczi) crbf.am.get()).e()).booleanValue()) {
                        Optional optional = agurVar2.d;
                        if (optional.isPresent()) {
                            ?? r2 = optional.get();
                            this.a = aoerVar;
                            this.b = recipientH;
                            this.c = null;
                            this.d = 3;
                            objC2 = r2.c(this);
                            break;
                        } else {
                            recipient = recipientH;
                            cgte cgteVar = (cgte) this.e.b.b();
                            this.a = aoerVar;
                            this.b = recipient;
                            this.c = null;
                            this.d = 4;
                            objG = cgteVar.g(this);
                            if (objG != fcylVar) {
                                if (((Boolean) objG).booleanValue()) {
                                    cgte cgteVar2 = (cgte) this.e.b.b();
                                    this.a = aoerVar;
                                    this.b = recipient;
                                    this.d = 5;
                                    objF = cgteVar2.f(this);
                                    if (objF != fcylVar) {
                                        if (!((Boolean) objF).booleanValue()) {
                                            eiju eijuVarM = ((ajln) this.e.g.b()).m(ekgb.r(recipient), null);
                                            eijuVarM.getClass();
                                            this.a = aoerVar;
                                            this.b = recipient;
                                            this.d = 7;
                                            objC5 = fdxs.c(eijuVarM, this);
                                            if (objC5 != fcylVar) {
                                                aguh aguhVar = (aguh) ((Optional) this.e.i.b()).get();
                                                ConversationId conversationIdD = ((Conversation) objC5).d();
                                                recipient.getClass();
                                                this.a = null;
                                                this.b = null;
                                                this.d = 8;
                                                break;
                                            }
                                        } else {
                                            ekrw ekrwVarE3 = agur.a.e();
                                            ekrwVarE3.X(eksq.a, "Bugle");
                                            ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/penpal/conversation/autogenerate/PenpalConversationAutoGenerateHandler$processPendingWorkItemAsync$1", "invokeSuspend", 114, "PenpalConversationAutoGenerateHandler.kt")).q("skip auto-generate penpal conversation since we already auto-generate penpal conversation once before or the user has disabled the entrypoint.");
                                            ajln ajlnVar = (ajln) this.e.g.b();
                                            ekgb ekgbVarR = ekgb.r(recipient);
                                            ekgbVarR.getClass();
                                            eiju eijuVarH = ajlnVar.h(new akzk(ekgbVarR, null, null, 3, false, null, false, false, 246));
                                            eijuVarH.getClass();
                                            this.a = null;
                                            this.b = null;
                                            this.d = 6;
                                            objC4 = fdxs.c(eijuVarH, this);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        return fcylVar;
                    }
                    return cbcw.i();
                }
            case 2:
                Object obj2 = this.c;
                next = this.b;
                it = (Iterator) this.a;
                fctl.b(obj);
                objC3 = obj;
                aoerVar2 = obj2;
                boolean zA = ((aoio) objC3).a();
                if (!aoerVar2.o().isEmpty() && zA) {
                    aoerVar = (aoer) next;
                    if (aoerVar != null) {
                    }
                } else if (!it.hasNext()) {
                }
                return cbcw.i();
            case 3:
                Recipient recipient2 = (Recipient) this.b;
                aoerVar = (aoer) this.a;
                fctl.b(obj);
                recipientH = recipient2;
                objC2 = obj;
                if (!((Boolean) objC2).booleanValue()) {
                    ekrw ekrwVarE4 = agur.a.e();
                    ekrwVarE4.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/penpal/conversation/autogenerate/PenpalConversationAutoGenerateHandler$processPendingWorkItemAsync$1", "invokeSuspend", 105, "PenpalConversationAutoGenerateHandler.kt")).q("skip auto-generate penpal conversation since user is not signed in .");
                    return cbcw.i();
                }
                recipient = recipientH;
                cgte cgteVar3 = (cgte) this.e.b.b();
                this.a = aoerVar;
                this.b = recipient;
                this.c = null;
                this.d = 4;
                objG = cgteVar3.g(this);
                if (objG != fcylVar) {
                }
                return fcylVar;
            case 4:
                recipient = (Recipient) this.b;
                aoerVar = (aoer) this.a;
                fctl.b(obj);
                objG = obj;
                if (((Boolean) objG).booleanValue()) {
                }
                return fcylVar;
            case 5:
                recipient = (Recipient) this.b;
                aoerVar = (aoer) this.a;
                fctl.b(obj);
                objF = obj;
                if (!((Boolean) objF).booleanValue()) {
                }
                return fcylVar;
            case 6:
                fctl.b(obj);
                objC4 = obj;
                objC4.getClass();
                ConversationId conversationId = (ConversationId) fcva.P((List) objC4);
                if (conversationId != null) {
                    agud agudVar = (agud) this.e.c.b();
                    ConversationIdType conversationIdTypeB = barn.b(conversationId.b());
                    dqqj dqqjVarP = crjq.a(conversationIdTypeB).b().p();
                    try {
                        brap brapVar = (brap) dqqjVarP;
                        if (brapVar.moveToFirst() && brapVar.l() < agudVar.a.f().minus(Duration.ofDays(3L)).toEpochMilli() && ((crif) agudVar.b.b()).b(brapVar.q()).isEmpty()) {
                            agudVar.a(conversationIdTypeB, brapVar.q());
                        }
                        fczl.a(dqqjVarP, null);
                    } finally {
                    }
                }
                return cbcw.i();
            case 7:
                recipient = (Recipient) this.b;
                aoer aoerVar4 = (aoer) this.a;
                fctl.b(obj);
                aoerVar = aoerVar4;
                objC5 = obj;
                aguh aguhVar2 = (aguh) ((Optional) this.e.i.b()).get();
                ConversationId conversationIdD2 = ((Conversation) objC5).d();
                recipient.getClass();
                this.a = null;
                this.b = null;
                this.d = 8;
                break;
            default:
                fctl.b(obj);
                return cbcw.i();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aguq(this.e, fcxyVar);
    }
}
