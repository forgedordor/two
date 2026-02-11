package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cgqq extends fcyz implements fdat {
    boolean a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    int g;
    final /* synthetic */ ekgb h;
    final /* synthetic */ cgqs i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgqq(ekgb ekgbVar, cgqs cgqsVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = ekgbVar;
        this.i = cgqsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cgqq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r16v1, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r9v8, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ea, code lost:
    
        if (r0.n(r1, r2, r3, r4, r5, r6) != r7) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:33:0x00e3, B:27:0x00c9], limit reached: 114 */
    /* JADX WARN: Path cross not found for [B:36:0x00ec, B:46:0x010f], limit reached: 114 */
    /* JADX WARN: Path cross not found for [B:46:0x010f, B:39:0x00f5], limit reached: 114 */
    /* JADX WARN: Path cross not found for [B:4:0x0015, B:15:0x0088], limit reached: 114 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0216  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x02a4 -> B:93:0x0210). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean z;
        boolean z2;
        ekqg it;
        Object objL;
        ConversationIdType conversationIdType;
        ConversationId conversationId;
        String str;
        Object objM;
        cgrc cgrcVar;
        boolean z3;
        ConversationIdType conversationIdType2;
        ekgb ekgbVar;
        Object next;
        Duration durationOfMillis;
        ekqg ekqgVar;
        cgrc cgrcVar2;
        cgqv cgqvVar;
        Object objOfMillis;
        Object obj2;
        Object objM2;
        akbr akbrVar;
        boolean z4;
        ekqg ekqgVar2;
        cgqv cgqvVar2;
        Object objL2;
        ConversationId conversationId2;
        cgqq cgqqVar = this;
        fcyl fcylVar = fcyl.a;
        int i = cgqqVar.g;
        if (i == 0) {
            fctl.b(obj);
            ekrg ekrgVar = cgqs.a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "BugleNotifications");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/pwq/ConversationNotificationHandler$processPendingWorkItemAsync$1", "invokeSuspend", 80, "ConversationNotificationHandler.kt");
            ekgb ekgbVar2 = cgqqVar.h;
            ekrdVar.r("ConversationNotificationHandler is triggered, with IncomingMessageNotificationWorkItemParameters.size=%s", ((ekoe) ekgbVar2).c);
            if (ekgbVar2.isEmpty()) {
                return cbcw.i();
            }
            cgqv cgqvVar3 = (cgqv) fcva.P(ekgbVar2);
            if (cgqvVar3 != null && (str = cgqvVar3.c) != null && !ekgbVar2.isEmpty()) {
                ekqh it2 = ekgbVar2.iterator();
                while (it2.hasNext()) {
                    if (!fdbq.f(((cgqv) it2.next()).c, str)) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            cgqv cgqvVar4 = (cgqv) fcva.P(ekgbVar2);
            if (cgqvVar4 != null) {
                boolean z5 = cgqvVar4.e;
                if (!ekgbVar2.isEmpty()) {
                    ekqh it3 = ekgbVar2.iterator();
                    while (it3.hasNext()) {
                        if (((cgqv) it3.next()).e != z5) {
                            z2 = false;
                            break;
                        }
                    }
                }
            }
            z2 = true;
            cgqs cgqsVar = cgqqVar.i;
            Object objN = fcva.N(ekgbVar2);
            objN.getClass();
            ConversationIdType conversationIdTypeO = cgqs.o((cgqv) objN);
            ConversationId conversationIdK = cgqsVar.k(conversationIdTypeO);
            if (z && conversationIdK == null) {
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrz ekrzVar2 = eksq.a;
                ekrwVarH2.X(ekrzVar, "BugleNotifications");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/pwq/ConversationNotificationHandler$processPendingWorkItemAsync$1", "invokeSuspend", 97, "ConversationNotificationHandler.kt")).t("MAPI ConversationId not found for all ConversationIdType=%s.", conversationIdTypeO);
                return cbcw.i();
            }
            if (!z) {
                ekrw ekrwVarJ = ekrgVar.j();
                ekrz ekrzVar3 = eksq.a;
                ekrwVarJ.X(ekrzVar, "BugleNotifications");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/pwq/ConversationNotificationHandler$processPendingWorkItemAsync$1", "invokeSuspend", 126, "ConversationNotificationHandler.kt")).q("Warning: ConversationNotificationQueue is misconfigured and not sub queued by ConversationId. This will degrade performance.");
                it = ekgbVar2.iterator();
                it.getClass();
                while (it.hasNext()) {
                }
                return cbcw.i();
            }
            conversationIdK.getClass();
            cgqqVar.b = conversationIdTypeO;
            cgqqVar.c = conversationIdK;
            cgqqVar.a = z2;
            cgqqVar.g = 1;
            objL = cgqsVar.l(conversationIdK, cgqqVar);
            if (objL != fcylVar) {
                conversationIdType = conversationIdTypeO;
                conversationId = conversationIdK;
                cgqs cgqsVar2 = cgqqVar.i;
                cgrc cgrcVar3 = (cgrc) objL;
                conversationId.getClass();
                cgqqVar.b = conversationIdType;
                cgqqVar.c = cgrcVar3;
                cgqqVar.a = z2;
                cgqqVar.g = 2;
                objM = cgqsVar2.m(conversationId, cgqqVar);
                if (objM != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i == 1) {
            boolean z6 = cgqqVar.a;
            conversationId = (ConversationId) cgqqVar.c;
            conversationIdType = (ConversationIdType) cgqqVar.b;
            fctl.b(obj);
            z2 = z6;
            objL = obj;
            cgqs cgqsVar22 = cgqqVar.i;
            cgrc cgrcVar32 = (cgrc) objL;
            conversationId.getClass();
            cgqqVar.b = conversationIdType;
            cgqqVar.c = cgrcVar32;
            cgqqVar.a = z2;
            cgqqVar.g = 2;
            objM = cgqsVar22.m(conversationId, cgqqVar);
            if (objM != fcylVar) {
                cgrcVar = cgrcVar32;
                z3 = z2;
                conversationIdType2 = conversationIdType;
                ekgbVar = cgqqVar.h;
                akbr akbrVar2 = (akbr) objM;
                if (ekgbVar.isEmpty()) {
                }
                boolean z7 = z3;
                cgqs cgqsVar3 = cgqqVar.i;
                if (!z7) {
                }
                cgqqVar.b = null;
                cgqqVar.c = null;
                cgqqVar.g = 3;
            }
            return fcylVar;
        }
        if (i != 2) {
            if (i == 3) {
                fctl.b(obj);
                return cbcw.i();
            }
            if (i == 4) {
                conversationId2 = (ConversationId) cgqqVar.f;
                obj2 = cgqqVar.e;
                objOfMillis = cgqqVar.d;
                cgqv cgqvVar5 = (cgqv) cgqqVar.c;
                ekqg ekqgVar3 = (ekqg) cgqqVar.b;
                fctl.b(obj);
                ekqgVar2 = ekqgVar3;
                cgqvVar2 = cgqvVar5;
                objL2 = obj;
                cgrc cgrcVar4 = (cgrc) objL2;
                cgqqVar.b = ekqgVar2;
                cgqqVar.c = cgqvVar2;
                cgqqVar.d = objOfMillis;
                cgqqVar.e = obj2;
                cgqqVar.f = cgrcVar4;
                cgqqVar.g = 5;
                objM2 = cgqqVar.i.m(conversationId2, cgqqVar);
                if (objM2 != fcylVar) {
                }
                return fcylVar;
            }
            if (i == 5) {
                cgrc cgrcVar5 = (cgrc) cgqqVar.f;
                obj2 = cgqqVar.e;
                objOfMillis = cgqqVar.d;
                cgqvVar = (cgqv) cgqqVar.c;
                ekqg ekqgVar4 = (ekqg) cgqqVar.b;
                fctl.b(obj);
                ekqgVar = ekqgVar4;
                cgrcVar2 = cgrcVar5;
                objM2 = obj;
                akbrVar = (akbr) objM2;
                objOfMillis.getClass();
                z4 = cgqvVar.e;
                cgqqVar.b = ekqgVar;
                cgqqVar.c = null;
                cgqqVar.d = null;
                cgqqVar.e = null;
                cgqqVar.f = null;
                cgqqVar.g = 6;
                if (cgqqVar.i.n((ConversationIdType) obj2, (Duration) objOfMillis, z4, cgrcVar2, akbrVar, cgqqVar) != fcylVar) {
                }
                return fcylVar;
            }
            it = (ekqg) cgqqVar.b;
            fctl.b(obj);
            while (it.hasNext()) {
                cgqv cgqvVar6 = (cgqv) it.next();
                objOfMillis = Duration.ofMillis(cgqvVar6.d);
                cgqs cgqsVar4 = cgqqVar.i;
                cgqvVar6.getClass();
                ConversationIdType conversationIdTypeO2 = cgqs.o(cgqvVar6);
                ConversationId conversationIdK2 = cgqsVar4.k(conversationIdTypeO2);
                if (conversationIdK2 != null) {
                    cgqqVar.b = it;
                    cgqqVar.c = cgqvVar6;
                    cgqqVar.d = objOfMillis;
                    cgqqVar.e = conversationIdTypeO2;
                    cgqqVar.f = conversationIdK2;
                    cgqqVar.g = 4;
                    objL2 = cgqsVar4.l(conversationIdK2, cgqqVar);
                    if (objL2 != fcylVar) {
                        ekqgVar2 = it;
                        conversationId2 = conversationIdK2;
                        cgqvVar2 = cgqvVar6;
                        obj2 = conversationIdTypeO2;
                        cgrc cgrcVar42 = (cgrc) objL2;
                        cgqqVar.b = ekqgVar2;
                        cgqqVar.c = cgqvVar2;
                        cgqqVar.d = objOfMillis;
                        cgqqVar.e = obj2;
                        cgqqVar.f = cgrcVar42;
                        cgqqVar.g = 5;
                        objM2 = cgqqVar.i.m(conversationId2, cgqqVar);
                        if (objM2 != fcylVar) {
                            cgqv cgqvVar7 = cgqvVar2;
                            cgrcVar2 = cgrcVar42;
                            cgqvVar = cgqvVar7;
                            ekqgVar = ekqgVar2;
                            akbrVar = (akbr) objM2;
                            objOfMillis.getClass();
                            z4 = cgqvVar.e;
                            cgqqVar.b = ekqgVar;
                            cgqqVar.c = null;
                            cgqqVar.d = null;
                            cgqqVar.e = null;
                            cgqqVar.f = null;
                            cgqqVar.g = 6;
                            if (cgqqVar.i.n((ConversationIdType) obj2, (Duration) objOfMillis, z4, cgrcVar2, akbrVar, cgqqVar) != fcylVar) {
                                cgqqVar = this;
                                it = ekqgVar;
                                while (it.hasNext()) {
                                }
                            }
                        }
                    }
                    return fcylVar;
                }
                ekrw ekrwVarH3 = cgqs.a.h();
                ekrwVarH3.X(eksq.a, "BugleNotifications");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/pwq/ConversationNotificationHandler$processPendingWorkItemAsync$1", "invokeSuspend", 136, "ConversationNotificationHandler.kt")).t("MAPI ConversationId not found for ConversationIdType=%s, skipping", conversationIdTypeO2);
            }
            return cbcw.i();
        }
        z3 = cgqqVar.a;
        cgrc cgrcVar6 = (cgrc) cgqqVar.c;
        ConversationIdType conversationIdType3 = (ConversationIdType) cgqqVar.b;
        fctl.b(obj);
        conversationIdType2 = conversationIdType3;
        cgrcVar = cgrcVar6;
        objM = obj;
        ekgbVar = cgqqVar.h;
        akbr akbrVar22 = (akbr) objM;
        if (ekgbVar.isEmpty()) {
            ekqh it4 = ekgbVar.iterator();
            if (it4.hasNext()) {
                next = it4.next();
                if (it4.hasNext()) {
                    long j = ((cgqv) next).d;
                    do {
                        Object next2 = it4.next();
                        long j2 = ((cgqv) next2).d;
                        if (j > j2) {
                            j = j2;
                        }
                        if (j > j2) {
                            next = next2;
                        }
                    } while (it4.hasNext());
                }
            } else {
                next = null;
            }
            cgqv cgqvVar8 = (cgqv) next;
            Long lValueOf = cgqvVar8 != null ? Long.valueOf(cgqvVar8.d) : null;
            lValueOf.getClass();
            durationOfMillis = Duration.ofMillis(lValueOf.longValue());
            durationOfMillis.getClass();
        } else {
            durationOfMillis = Duration.ZERO;
            durationOfMillis.getClass();
        }
        boolean z72 = z3;
        cgqs cgqsVar32 = cgqqVar.i;
        boolean z8 = !z72 ? ((cgqv) fcva.N(ekgbVar)).e : false;
        cgqqVar.b = null;
        cgqqVar.c = null;
        cgqqVar.g = 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cgqq(this.h, this.i, fcxyVar);
    }
}
