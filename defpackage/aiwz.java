package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aiwz {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/analytics/mmsgroup/DeidentifiedMmsGroupEventLogger");
    private final fdjx b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final aimb f;
    private final fcsu g;
    private final cogw h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aiwz(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, aimb aimbVar, fcsu fcsuVar4, cogw cogwVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        aimbVar.getClass();
        fcsuVar4.getClass();
        cogwVar.getClass();
        this.b = fdjxVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = aimbVar;
        this.g = fcsuVar4;
        this.h = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0092, code lost:
    
        if (r2 == r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b8, code lost:
    
        if (r2 == r1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0140 A[LOOP:0: B:38:0x013a->B:40:0x0140, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x016e A[LOOP:1: B:42:0x0168->B:44:0x016e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationIdType conversationIdType, SelfIdentityId selfIdentityId, fcxy fcxyVar) throws Throwable {
        aiww aiwwVar;
        BugleConversationId bugleConversationId;
        Object objC;
        Object objC2;
        aoer aoerVarH;
        ConversationIdType conversationIdType2;
        alqm alqmVar;
        Optional optionalO;
        Iterator<E> it;
        Iterator<E> it2;
        if (fcxyVar instanceof aiww) {
            aiwwVar = (aiww) fcxyVar;
            int i = aiwwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aiwwVar.d = i - Integer.MIN_VALUE;
            } else {
                aiwwVar = new aiww(this, fcxyVar);
            }
        }
        Object objC3 = aiwwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = aiwwVar.d;
        if (i2 == 0) {
            fctl.b(objC3);
            bugleConversationId = new BugleConversationId(conversationIdType);
            if (selfIdentityId == null) {
                eiju eijuVarB = ((DefaultConversation) ((ajvr) this.c.b()).L(bugleConversationId, false)).f.b();
                eijuVarB.getClass();
                aiwwVar.e = conversationIdType;
                aiwwVar.a = null;
                aiwwVar.f = bugleConversationId;
                aiwwVar.d = 1;
                objC2 = fdxs.c(eijuVarB, aiwwVar);
            } else {
                eiju eijuVarE = ((aofc) this.d.b()).e(selfIdentityId);
                aiwwVar.e = conversationIdType;
                aiwwVar.a = selfIdentityId;
                aiwwVar.f = bugleConversationId;
                aiwwVar.d = 2;
                objC = fdxs.c(eijuVarE, aiwwVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            BugleConversationId bugleConversationId2 = aiwwVar.f;
            selfIdentityId = (SelfIdentityId) aiwwVar.a;
            ConversationIdType conversationIdType3 = aiwwVar.e;
            fctl.b(objC3);
            bugleConversationId = bugleConversationId2;
            conversationIdType = conversationIdType3;
            objC2 = objC3;
            aoerVarH = ((ajts) objC2).h();
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                alqmVar = (alqm) aiwwVar.a;
                conversationIdType2 = aiwwVar.e;
                fctl.b(objC3);
                ekgb ekgbVar = (ekgb) objC3;
                ekrd ekrdVar = (ekrd) a.f();
                ekrdVar.X(cqnc.s, conversationIdType2);
                ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/analytics/mmsgroup/DeidentifiedMmsGroupEventLogger", "getAllParticipants", 187, "DeidentifiedMmsGroupEventLogger.kt");
                ekgbVar.getClass();
                ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
                it = ekgbVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(cqcv.b(((ResolvedRecipient) it.next()).g().toString()));
                }
                ekrdVar2.t("Retrieved recipients for conversation: %s", arrayList);
                ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVar, 10));
                it2 = ekgbVar.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ResolvedRecipient) it2.next()).g());
                }
                return fcva.ai(arrayList2, alqmVar);
            }
            BugleConversationId bugleConversationId3 = aiwwVar.f;
            selfIdentityId = (SelfIdentityId) aiwwVar.a;
            ConversationIdType conversationIdType4 = aiwwVar.e;
            fctl.b(objC3);
            bugleConversationId = bugleConversationId3;
            conversationIdType = conversationIdType4;
            objC = objC3;
            objC.getClass();
            aoerVarH = (aoer) fdct.b((Optional) objC);
        }
        SelfIdentityId selfIdentityId2 = selfIdentityId;
        conversationIdType2 = conversationIdType;
        alqm alqmVar2 = (aoerVarH == null || (optionalO = aoerVarH.o()) == null) ? null : (alqm) fdct.b(optionalO);
        ekrd ekrdVar3 = (ekrd) a.f();
        ekrdVar3.X(cqnc.G, alqmVar2);
        ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/analytics/mmsgroup/DeidentifiedMmsGroupEventLogger", "getAllParticipants", 176, "DeidentifiedMmsGroupEventLogger.kt")).t("Retrieved selfIdentity for %s.", selfIdentityId2);
        eiju eijuVarB2 = ((anty) this.e.b()).e(bugleConversationId).b();
        aiwwVar.e = conversationIdType2;
        aiwwVar.a = alqmVar2;
        aiwwVar.f = null;
        aiwwVar.d = 3;
        objC3 = fdxs.c(eijuVarB2, aiwwVar);
        if (objC3 != fcylVar) {
            alqmVar = alqmVar2;
            ekgb ekgbVar2 = (ekgb) objC3;
            ekrd ekrdVar4 = (ekrd) a.f();
            ekrdVar4.X(cqnc.s, conversationIdType2);
            ekrd ekrdVar22 = (ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/analytics/mmsgroup/DeidentifiedMmsGroupEventLogger", "getAllParticipants", 187, "DeidentifiedMmsGroupEventLogger.kt");
            ekgbVar2.getClass();
            ArrayList arrayList3 = new ArrayList(fcva.p(ekgbVar2, 10));
            it = ekgbVar2.iterator();
            while (it.hasNext()) {
            }
            ekrdVar22.t("Retrieved recipients for conversation: %s", arrayList3);
            ArrayList arrayList22 = new ArrayList(fcva.p(ekgbVar2, 10));
            it2 = ekgbVar2.iterator();
            while (it2.hasNext()) {
            }
            return fcva.ai(arrayList22, alqmVar);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: enox.a(enbv):enbx */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d3 A[LOOP:1: B:44:0x00cd->B:46:0x00d3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ConversationIdType conversationIdType, SelfIdentityId selfIdentityId, int i, fcxy fcxyVar) throws Throwable {
        aiwy aiwyVar;
        long jC;
        Optional optionalC;
        enbx enbxVarA;
        Iterator it;
        Iterator it2;
        if (fcxyVar instanceof aiwy) {
            aiwyVar = (aiwy) fcxyVar;
            int i2 = aiwyVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aiwyVar.c = i2 - Integer.MIN_VALUE;
            } else {
                aiwyVar = new aiwy(this, fcxyVar);
            }
        }
        Object objA = aiwyVar.a;
        Object obj = fcyl.a;
        int i3 = aiwyVar.c;
        if (i3 == 0) {
            fctl.b(objA);
            aiwyVar.d = i;
            aiwyVar.c = 1;
            objA = a(conversationIdType, selfIdentityId, aiwyVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = aiwyVar.d;
            fctl.b(objA);
        }
        List<alqm> list = (List) objA;
        if (list.size() < 3) {
            ((ekrd) a.e().h("com/google/android/apps/messaging/shared/analytics/mmsgroup/DeidentifiedMmsGroupEventLogger", "logEventAsync", 94, "DeidentifiedMmsGroupEventLogger.kt")).r("List of participants is too short (%d). Assuming this is not a group conversation.", list.size());
            return fctx.a;
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            list.getClass();
            it = list.iterator();
            while (it.hasNext()) {
            }
            int i4 = elcz.a;
            elcu elcuVar = elcx.a;
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            it2 = list.iterator();
            while (it2.hasNext()) {
            }
            String strAF = fcva.aF(fcva.ak(arrayList), "|", null, null, null, 62);
            int length = strAF.length();
            elcv elcvVarD = ((elcj) elcuVar).d(length + length);
            elcvVarD.l(strAF);
            jC = elcvVarD.r().c();
        } else {
            for (alqm alqmVar : list) {
                String str = null;
                if (alqmVar != null && (optionalC = alqmVar.c()) != null) {
                    str = (String) fdct.b(optionalC);
                }
                if (str == null || str.length() == 0) {
                    ((ekrd) a.h().h("com/google/android/apps/messaging/shared/analytics/mmsgroup/DeidentifiedMmsGroupEventLogger", "getParticipantsDigest", 133, "DeidentifiedMmsGroupEventLogger.kt")).q("Not all participants have valid internationalDestination.");
                    jC = -1;
                    break;
                }
            }
            list.getClass();
            it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    throw new IllegalArgumentException(a.h(list, "null element found in ", "."));
                }
            }
            int i42 = elcz.a;
            elcu elcuVar2 = elcx.a;
            ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
            it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((alqm) it2.next()).c().get());
            }
            String strAF2 = fcva.aF(fcva.ak(arrayList2), "|", null, null, null, 62);
            int length2 = strAF2.length();
            elcv elcvVarD2 = ((elcj) elcuVar2).d(length2 + length2);
            elcvVarD2.l(strAF2);
            jC = elcvVarD2.r().c();
        }
        ellg ellgVar = (ellg) ellh.a.createBuilder();
        ellgVar.getClass();
        elgr.g(ellf.MMS_GROUP_EVENT, ellgVar);
        if (((apvy) this.g.b()).a()) {
            enbv enbvVar = (enbv) enbx.a.createBuilder();
            enbvVar.getClass();
            enox.c(i, enbvVar);
            enox.b(jC, enbvVar);
            int size = list.size();
            enbvVar.copyOnWrite();
            enbx enbxVar = (enbx) enbvVar.instance;
            enbxVar.b |= 4;
            enbxVar.e = size;
            enbxVarA = enox.a(enbvVar);
        } else {
            enbv enbvVar2 = (enbv) enbx.a.createBuilder();
            enbvVar2.getClass();
            enox.c(i, enbvVar2);
            enox.b(jC, enbvVar2);
            enbxVarA = enox.a(enbvVar2);
        }
        ellgVar.copyOnWrite();
        ellh ellhVar = (ellh) ellgVar.instance;
        ellhVar.cl = enbxVarA;
        ellhVar.h |= 4194304;
        ellh ellhVarA = elgr.a(ellgVar);
        ailn ailnVarA = this.f.a();
        ailnVarA.d(emxt.MMS_GROUP_EVENT);
        ainn ainnVarA = ainm.a(this.h);
        ailnVarA.f(new ainn(ainn.a(ainnVarA.a), ainn.a(ainnVarA.b)));
        ailnVarA.j((ellg) ellhVarA.toBuilder(), aioj.LOG_SPEC_MMS_GROUP_EVENT);
        ekrd ekrdVar = (ekrd) a.f().h("com/google/android/apps/messaging/shared/analytics/mmsgroup/DeidentifiedMmsGroupEventLogger", "logEventAsync", 124, "DeidentifiedMmsGroupEventLogger.kt");
        enbx enbxVar2 = ellhVarA.cl;
        if (enbxVar2 == null) {
            enbxVar2 = enbx.a;
        }
        ekrdVar.t("MMS group event logged: %s", enbxVar2);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(ConversationIdType conversationIdType, SelfIdentityId selfIdentityId, int i) {
        ((ekrd) a.e().h("com/google/android/apps/messaging/shared/analytics/mmsgroup/DeidentifiedMmsGroupEventLogger", "logEvent", 79, "DeidentifiedMmsGroupEventLogger.kt")).t("Logging MMS group event: %s", i != 2 ? i != 3 ? i != 4 ? "MMS_GROUP_UPGRADE_NOT_ELIGIBLE" : "MMS_GROUP_UPGRADE_ELIGIBLE" : "MMS_GROUP_MESSAGE_RECEIVED" : "MMS_GROUP_MESSAGE_SENT");
        auvw.k(this.b, null, null, new aiwx(this, conversationIdType, selfIdentityId, i, null), 3);
    }
}
