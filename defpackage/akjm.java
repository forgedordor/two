package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akjm implements akkd {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate");
    public static final Set b = fcwm.d(cins.a, cins.b, cins.c, cins.d, cins.e, cins.f, cins.g);
    public final ciok c;
    public final cogw d;
    public final fcsu e;
    public final fcsu f;
    private final fdjx g;
    private final fdjx h;
    private final fcsu i;
    private final asre j;
    private final cioj k;
    private final akkc l;
    private final aiwz m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akjm(fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, asre asreVar, cioj ciojVar, akkc akkcVar, ciok ciokVar, aiwz aiwzVar, cogw cogwVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        asreVar.getClass();
        ciojVar.getClass();
        ciokVar.getClass();
        cogwVar.getClass();
        fcsuVar3.getClass();
        this.g = fdjxVar;
        this.h = fdjxVar2;
        this.i = fcsuVar;
        this.j = asreVar;
        this.k = ciojVar;
        this.l = akkcVar;
        this.c = ciokVar;
        this.m = aiwzVar;
        this.d = cogwVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean g(akkf akkfVar) {
        return akkfVar == akkf.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akkd
    public final eiju a() {
        return auvw.c(this.g, fcyi.a, fdjz.a, new akjh(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akkd
    public final eiju b(BugleConversation bugleConversation) {
        return auvw.c(this.h, fcyi.a, fdjz.a, new akjl(bugleConversation, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, aubq aubqVar, List list, fcxy fcxyVar) {
        akjc akjcVar;
        if (fcxyVar instanceof akjc) {
            akjcVar = (akjc) fcxyVar;
            int i = akjcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akjcVar.c = i - Integer.MIN_VALUE;
            } else {
                akjcVar = new akjc(this, fcxyVar);
            }
        }
        Object objC = akjcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akjcVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            asre asreVar = this.j;
            aucd aucdVar = (aucd) auce.a.createBuilder();
            aucdVar.getClass();
            aucf.b(str, aucdVar);
            aucf.d(aubqVar, aucdVar);
            DesugarCollections.unmodifiableList(((auce) aucdVar.instance).g).getClass();
            aucf.e(list, aucdVar);
            auea aueaVar = (auea) aueb.a.createBuilder();
            aueaVar.getClass();
            auec.b(true, aueaVar);
            aueb auebVarA = auec.a(aueaVar);
            aucdVar.copyOnWrite();
            auce auceVar = (auce) aucdVar.instance;
            auceVar.i = auebVarA;
            auceVar.b |= 32;
            auca aucaVar = (auca) aucb.a.createBuilder();
            aucaVar.getClass();
            aucc.b(str, aucaVar);
            String string = UUID.randomUUID().toString();
            string.getClass();
            aucaVar.copyOnWrite();
            aucb aucbVar = (aucb) aucaVar.instance;
            aucbVar.b |= 8;
            aucbVar.f = string;
            aucf.c(aucc.a(aucaVar).toByteString(), aucdVar);
            eiju eijuVarB = asreVar.b(aucf.a(aucdVar));
            eijuVarB.getClass();
            akjcVar.c = 1;
            objC = fdxs.c(eijuVarB, akjcVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(BugleConversationId bugleConversationId, fcxy fcxyVar) {
        akji akjiVar;
        ench enchVar;
        if (fcxyVar instanceof akji) {
            akjiVar = (akji) fcxyVar;
            int i = akjiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akjiVar.c = i - Integer.MIN_VALUE;
            } else {
                akjiVar = new akji(this, fcxyVar);
            }
        }
        Object objD = akjiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akjiVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            akkc akkcVar = this.l;
            akjiVar.d = bugleConversationId;
            akjiVar.c = 1;
            objD = akkcVar.d(bugleConversationId, akjiVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bugleConversationId = akjiVar.d;
            fctl.b(objD);
        }
        akjn akjnVar = (akjn) objD;
        akkf akkfVar = akjnVar.a;
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleGroupManagement");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.t, bugleConversationId);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate", "isGroupRcsUpgradeEligible", 255, "DefaultMmsGroupUpgradeDelegate.kt")).t("eligibilityStatus: %s", akkfVar);
        if (g(akkfVar)) {
            ciok ciokVar = this.c;
            ConversationIdType conversationIdType = bugleConversationId.a;
            enbz enbzVar = (enbz) encn.b.createBuilder();
            enbzVar.getClass();
            enuu.b(((aika) ciokVar.a.b()).b(conversationIdType), enbzVar);
            enuu.c(2, enbzVar);
            enuu.d(2, enbzVar);
            enuu.f(2, enbzVar);
            ciokVar.a(enuu.a(enbzVar));
            this.m.c(conversationIdType, null, 4);
            return akjnVar;
        }
        ciok ciokVar2 = this.c;
        ConversationIdType conversationIdType2 = bugleConversationId.a;
        List<akkf> listB = fcva.b(akkfVar);
        List<akke> listH = fcva.h(akjnVar.c);
        enbz enbzVar2 = (enbz) encn.b.createBuilder();
        enbzVar2.getClass();
        enuu.b(((aika) ciokVar2.a.b()).b(conversationIdType2), enbzVar2);
        enuu.c(2, enbzVar2);
        enuu.d(2, enbzVar2);
        enuu.f(3, enbzVar2);
        new evsz(((encn) enbzVar2.instance).i, encn.a);
        ArrayList arrayList = new ArrayList(fcva.p(listB, 10));
        for (akkf akkfVar2 : listB) {
            switch (akkfVar2.ordinal()) {
                case 1:
                    enchVar = ench.SELF_NOT_ACTIVE_UPGRADER;
                    break;
                case 2:
                    enchVar = ench.CONVERSATION_NOT_ACTIVE;
                    break;
                case 3:
                    enchVar = ench.ACTIVE_SELF_NOT_FOUND;
                    break;
                case 4:
                    enchVar = ench.MAX_GROUP_SIZE_EXCEEDED;
                    break;
                case 5:
                    enchVar = ench.SELF_NOT_RCS_CAPABLE;
                    break;
                case 6:
                    enchVar = ench.SELF_NOT_REGISTERED;
                    break;
                case 7:
                    enchVar = ench.PARTICIPANT_NOT_RCS_CAPABLE;
                    break;
                case 8:
                    enchVar = ench.PARTICIPANT_NOT_UPGRADE_CAPABLE;
                    break;
                case 9:
                    enchVar = ench.REMOTE_PARTICIPANT_NOT_NORMALIZED;
                    break;
                case 10:
                    enchVar = ench.GROUP_SIZE_TOO_LARGE;
                    break;
                case 11:
                    enchVar = ench.PARTICIPANT_NOT_GOOGLE_MESSAGES;
                    break;
                case 12:
                    enchVar = ench.DUPLICATE_RCS_GROUP_EXISTS;
                    break;
                case 13:
                    enchVar = ench.SELF_IDENTITY_IN_PARTICIPANTS;
                    break;
                default:
                    throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(String.valueOf(akkfVar2))));
            }
            enchVar.getClass();
            arrayList.add(enchVar);
        }
        enbzVar2.copyOnWrite();
        encn encnVar = (encn) enbzVar2.instance;
        evsx evsxVar = encnVar.i;
        if (!evsxVar.c()) {
            encnVar.i = evsn.mutableCopy(evsxVar);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            encnVar.i.h(((ench) it.next()).o);
        }
        for (akke akkeVar : listH) {
            DesugarCollections.unmodifiableList(((encn) enbzVar2.instance).j).getClass();
            enck enckVar = (enck) encl.a.createBuilder();
            enckVar.getClass();
            alwk alwkVar = akkeVar.a;
            enckVar.copyOnWrite();
            encl enclVar = (encl) enckVar.instance;
            enclVar.c = alwkVar.a();
            enclVar.b |= 1;
            long j = akkeVar.b;
            enckVar.copyOnWrite();
            encl enclVar2 = (encl) enckVar.instance;
            enclVar2.b |= 2;
            enclVar2.d = j;
            long j2 = akkeVar.c;
            enckVar.copyOnWrite();
            encl enclVar3 = (encl) enckVar.instance;
            enclVar3.b |= 4;
            enclVar3.e = j2;
            boolean z = akkeVar.d;
            enckVar.copyOnWrite();
            encl enclVar4 = (encl) enckVar.instance;
            enclVar4.b |= 8;
            enclVar4.f = z;
            long j3 = akkeVar.e;
            enckVar.copyOnWrite();
            encl enclVar5 = (encl) enckVar.instance;
            enclVar5.b |= 16;
            enclVar5.g = j3;
            evsn evsnVarBuild = enckVar.build();
            evsnVarBuild.getClass();
            encl enclVar6 = (encl) evsnVarBuild;
            enbzVar2.copyOnWrite();
            encn encnVar2 = (encn) enbzVar2.instance;
            evtg evtgVar = encnVar2.j;
            if (!evtgVar.c()) {
                encnVar2.j = evsn.mutableCopy(evtgVar);
            }
            encnVar2.j.add(enclVar6);
        }
        ciokVar2.a(enuu.a(enbzVar2));
        this.m.c(conversationIdType2, null, 5);
        return akjnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (r13 == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bd, code lost:
    
        if (r13 != r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0142, code lost:
    
        if (f(r10, r11, r0) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(BugleConversationId bugleConversationId, ajts ajtsVar, aubk aubkVar, fcxy fcxyVar) throws Throwable {
        akjj akjjVar;
        ConversationIdType conversationIdType;
        int iOrdinal;
        cins cinsVar;
        if (fcxyVar instanceof akjj) {
            akjjVar = (akjj) fcxyVar;
            int i = akjjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                akjjVar.d = i - Integer.MIN_VALUE;
            } else {
                akjjVar = new akjj(this, fcxyVar);
            }
        }
        Object objA = akjjVar.b;
        Object obj = fcyl.a;
        int i2 = akjjVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            conversationIdType = bugleConversationId.a;
            if (ajtsVar.H() == cins.g) {
                cioj ciojVar = this.k;
                akjjVar.a = aubkVar;
                akjjVar.e = conversationIdType;
                akjjVar.d = 1;
                objA = ciojVar.a(conversationIdType, akjjVar);
            } else {
                iOrdinal = aubkVar.ordinal();
                if (iOrdinal != 1 || iOrdinal == 2) {
                    ciok ciokVar = this.c;
                    conversationIdType.getClass();
                    enbz enbzVar = (enbz) encn.b.createBuilder();
                    enbzVar.getClass();
                    enuu.b(((aika) ciokVar.a.b()).b(conversationIdType), enbzVar);
                    enuu.c(4, enbzVar);
                    enuu.d(2, enbzVar);
                    ciokVar.a(enuu.a(enbzVar));
                    cinsVar = cins.h;
                    akjjVar.a = null;
                    akjjVar.e = null;
                    akjjVar.d = 3;
                } else {
                    cioj ciojVar2 = this.k;
                    conversationIdType.getClass();
                    akjjVar.a = conversationIdType;
                    akjjVar.e = null;
                    akjjVar.d = 2;
                    objA = fdin.a(eicg.a(ciojVar2.b), new ciny(null, ciojVar2, conversationIdType), akjjVar);
                }
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return fctx.a;
            }
            conversationIdType = (ConversationIdType) akjjVar.a;
            fctl.b(objA);
            Integer num = (Integer) objA;
            if (num != null) {
                ciok ciokVar2 = this.c;
                int iIntValue = num.intValue();
                conversationIdType.getClass();
                enbz enbzVar2 = (enbz) encn.b.createBuilder();
                enbzVar2.getClass();
                enuu.b(((aika) ciokVar2.a.b()).b(conversationIdType), enbzVar2);
                enuu.c(5, enbzVar2);
                enuu.d(2, enbzVar2);
                ciokVar2.a(enuu.a(enbzVar2));
                cinsVar = iIntValue < ((int) ((Number) this.i.b()).longValue()) ? cins.g : cins.i;
                akjjVar.a = null;
                akjjVar.e = null;
                akjjVar.d = 3;
            }
            return fctx.a;
        }
        conversationIdType = akjjVar.e;
        aubkVar = (aubk) akjjVar.a;
        fctl.b(objA);
        if (!((Boolean) objA).booleanValue()) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleGroupManagement");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.s, conversationIdType);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate", "updateMmsGroupStatusAndRetries", 207, "DefaultMmsGroupUpgradeDelegate.kt")).q("Conversation no longer exists.");
            return fctx.a;
        }
        iOrdinal = aubkVar.ordinal();
        if (iOrdinal != 1) {
        }
        ciok ciokVar3 = this.c;
        conversationIdType.getClass();
        enbz enbzVar3 = (enbz) encn.b.createBuilder();
        enbzVar3.getClass();
        enuu.b(((aika) ciokVar3.a.b()).b(conversationIdType), enbzVar3);
        enuu.c(4, enbzVar3);
        enuu.d(2, enbzVar3);
        ciokVar3.a(enuu.a(enbzVar3));
        cinsVar = cins.h;
        akjjVar.a = null;
        akjjVar.e = null;
        akjjVar.d = 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ConversationIdType conversationIdType, cins cinsVar, fcxy fcxyVar) throws Throwable {
        akjk akjkVar;
        if (fcxyVar instanceof akjk) {
            akjkVar = (akjk) fcxyVar;
            int i = akjkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                akjkVar.c = i - Integer.MIN_VALUE;
            } else {
                akjkVar = new akjk(this, fcxyVar);
            }
        }
        Object objA = akjkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = akjkVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            cioj ciojVar = this.k;
            akjkVar.d = conversationIdType;
            akjkVar.e = cinsVar;
            akjkVar.c = 1;
            objA = fdin.a(eicg.a(ciojVar.b), new cioc(null, cinsVar, conversationIdType), akjkVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cinsVar = akjkVar.e;
            conversationIdType = akjkVar.d;
            fctl.b(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleGroupManagement");
            ekrd ekrdVar = (ekrd) ekrwVarE;
            ekrdVar.X(cqnc.s, conversationIdType);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate", "updateMmsGroupUpgradeStatus", 247, "DefaultMmsGroupUpgradeDelegate.kt")).t("Updated MmsGroupUpgradeStatus to %s", cinsVar);
        }
        return fctx.a;
    }
}
