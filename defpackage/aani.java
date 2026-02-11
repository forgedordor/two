package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aani {
    private static final ekrg g = ekrg.c("com/google/android/apps/messaging/custodian/inspectors/forking/conversationstable/ForkedConversationReporterV2");
    public final alrj a;
    public final aweh b;
    public final fdjx c;
    public final eizx d;
    public final aipo e;
    public final bojh f;
    private final awfi h;
    private final aamg i;
    private final awci j;
    private final fcsu k;
    private final aapx l;
    private final fcsu m;
    private final fcsu n;
    private final ains o;
    private final fcsu p;
    private final fcsu q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aani(awfi awfiVar, aamg aamgVar, awci awciVar, fcsu fcsuVar, alrj alrjVar, aapx aapxVar, fcsu fcsuVar2, fcsu fcsuVar3, aweh awehVar, fdjx fdjxVar, eizx eizxVar, ains ainsVar, aipo aipoVar, fcsu fcsuVar4, fcsu fcsuVar5, bojh bojhVar) {
        this.h = awfiVar;
        this.i = aamgVar;
        this.j = awciVar;
        this.k = fcsuVar;
        this.a = alrjVar;
        this.l = aapxVar;
        this.m = fcsuVar2;
        this.n = fcsuVar3;
        this.b = awehVar;
        this.c = fdjxVar;
        this.d = eizxVar;
        this.o = ainsVar;
        this.e = aipoVar;
        this.p = fcsuVar4;
        this.q = fcsuVar5;
        this.f = bojhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean i(alqm alqmVar) {
        return alqmVar != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j(int i) {
        this.o.e("Bugle.Custodian.ForkedConversationReporterV2.Outcome", i - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d4, code lost:
    
        if (r0 != r3) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ed, code lost:
    
        if (r0 != r3) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0149 A[Catch: all -> 0x02cf, TryCatch #4 {all -> 0x02cf, blocks: (B:54:0x013c, B:56:0x0140, B:59:0x0149, B:60:0x014d, B:62:0x0153, B:64:0x0165), top: B:119:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0153 A[Catch: all -> 0x02cf, TryCatch #4 {all -> 0x02cf, blocks: (B:54:0x013c, B:56:0x0140, B:59:0x0149, B:60:0x014d, B:62:0x0153, B:64:0x0165), top: B:119:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x024d A[PHI: r0
      0x024d: PHI (r0v42 java.lang.Object) = (r0v41 java.lang.Object), (r0v1 java.lang.Object) binds: [B:86:0x024b, B:13:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        aamq aamqVar;
        alqm alqmVar;
        Optional optionalO;
        Set setH;
        eieu eieuVarH;
        Iterator it;
        Throwable th;
        boolean z;
        Throwable th2;
        eieu eieuVar;
        Set set;
        alqm alqmVar2;
        List listQ;
        Object obj;
        Object objD;
        Map map;
        Collection collection;
        Collection collection2;
        if (fcxyVar instanceof aamq) {
            aamqVar = (aamq) fcxyVar;
            int i = aamqVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aamqVar.e = i - Integer.MIN_VALUE;
            } else {
                aamqVar = new aamq(this, fcxyVar);
            }
        }
        Object objC = aamqVar.c;
        Object obj2 = fcyl.a;
        switch (aamqVar.e) {
            case 0:
                fctl.b(objC);
                eiju eijuVarB = ((DefaultConversation) ((ajvr) this.q.b()).L(new BugleConversationId(this.f.C()), false)).f.b();
                eijuVarB.getClass();
                aamqVar.e = 1;
                objC = fdxs.c(eijuVarB, aamqVar);
                if (objC != obj2) {
                    aoer aoerVarH = ((ajts) objC).h();
                    alqmVar = (aoerVarH != null || (optionalO = aoerVarH.o()) == null) ? null : (alqm) fdct.b(optionalO);
                    if (i(alqmVar)) {
                        aamqVar.a = alqmVar;
                        aamqVar.e = 3;
                        objC = c(aamqVar);
                        break;
                    } else {
                        if (alqmVar == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        aamqVar.a = alqmVar;
                        aamqVar.e = 2;
                        objC = c(aamqVar);
                        break;
                    }
                }
                return obj2;
            case 1:
                fctl.b(objC);
                aoer aoerVarH2 = ((ajts) objC).h();
                if (aoerVarH2 != null) {
                    if (i(alqmVar)) {
                    }
                    return obj2;
                }
                return fctx.a;
            case 2:
                alqmVar = (alqm) aamqVar.a;
                fctl.b(objC);
                setH = fcwm.h((Set) objC, alqmVar);
                ekrg ekrgVar = g;
                ekrw ekrwVarG = ekrgVar.g();
                ekrz ekrzVar = eksq.a;
                ekrwVarG.X(ekrzVar, "BugleTelephony");
                ekrd ekrdVar = (ekrd) ekrwVarG.h("com/google/android/apps/messaging/custodian/inspectors/forking/conversationstable/ForkedConversationReporterV2", "evaluateForkableConversation", 165, "ForkedConversationReporterV2.kt");
                bojh bojhVar = this.f;
                ekrdVar.B("Conversation %s has %d participants", bojhVar.C(), setH.size());
                if (i(alqmVar)) {
                    if (setH.isEmpty()) {
                        j(3);
                        return fctx.a;
                    }
                } else if (setH.size() == 1) {
                    j(3);
                    return fctx.a;
                }
                eieuVarH = eiiy.h("ForkedConversationReporterV2#isAnyRecipientNotAPhoneNumber");
                try {
                    if ((setH instanceof Collection) || !setH.isEmpty()) {
                        it = setH.iterator();
                        while (it.hasNext()) {
                            if (this.i.c(((alqm) it.next()).o(), bojhVar)) {
                                ekrw ekrwVarH = ekrgVar.h();
                                ekrwVarH.X(ekrzVar, "BugleTelephony");
                                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/custodian/inspectors/forking/conversationstable/ForkedConversationReporterV2", "isAnyRecipientNotAPhoneNumber", 307, "ForkedConversationReporterV2.kt")).q("Skipping due to non-phone number destination");
                                th = null;
                                z = true;
                                fczl.a(eieuVarH, th);
                                if (!z) {
                                    j(2);
                                    return fctx.a;
                                }
                                if (!eicg.b(aamqVar.u())) {
                                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                                }
                                eieu eieuVarH2 = eiiy.h("ForkedConversationReporterV2#findParticipantsForDestinations");
                                try {
                                    aipo aipoVar = this.e;
                                    aamr aamrVar = new aamr(this, setH, null);
                                    aamqVar.a = alqmVar;
                                    aamqVar.b = setH;
                                    aamqVar.f = eieuVarH2;
                                    aamqVar.e = 4;
                                    Object objA = aipq.a(aipoVar, "Bugle.Custodian.ForkedConversationReporterV2.FindParticipantsForDestinations.Duration", aamrVar, aamqVar);
                                    if (objA != obj2) {
                                        set = setH;
                                        objC = objA;
                                        alqmVar2 = alqmVar;
                                        eieuVar = eieuVarH2;
                                        Map map2 = (Map) objC;
                                        fczl.a(eieuVar, null);
                                        if (i(alqmVar2)) {
                                            listQ = fcva.q(map2.values());
                                        } else {
                                            map2.getClass();
                                            Map mapM = fcwa.m(fcwa.l(map2));
                                            mapM.remove(alqmVar2);
                                            listQ = fcva.q(fcwa.i(mapM).values());
                                        }
                                        ekrw ekrwVarG2 = g.g();
                                        ekrwVarG2.X(eksq.a, "BugleTelephony");
                                        ((ekrd) ekrwVarG2.h("com/google/android/apps/messaging/custodian/inspectors/forking/conversationstable/ForkedConversationReporterV2", "evaluateForkableConversation", 207, "ForkedConversationReporterV2.kt")).u("Found %d participants matching the %d destinations", listQ.size(), set.size());
                                        this.o.d("Bugle.Custodian.ForkedConversationReporterV2.FoundForkedParticipant", fcva.q(map2.values()).size() - set.size());
                                        aamqVar.a = alqmVar2;
                                        aamqVar.b = map2;
                                        obj = null;
                                        aamqVar.f = null;
                                        aamqVar.e = 5;
                                        objD = d(listQ, aamqVar);
                                        if (objD != obj2) {
                                            map = map2;
                                            objC = objD;
                                            map.getClass();
                                            aamqVar.a = obj;
                                            aamqVar.b = obj;
                                            aamqVar.e = 6;
                                            objC = b(map, (ekib) objC, alqmVar2, aamqVar);
                                            if (objC != obj2) {
                                                collection = (Collection) objC;
                                                if (collection.isEmpty()) {
                                                    j(5);
                                                    aamqVar.a = collection;
                                                    aamqVar.e = 7;
                                                    if (h(collection, aamqVar) != obj2) {
                                                        collection2 = collection;
                                                        ekrw ekrwVarJ = g.j();
                                                        ekrwVarJ.X(eksq.a, "BugleTelephony");
                                                        ekrd ekrdVar2 = (ekrd) ekrwVarJ;
                                                        ekrdVar2.Z(eksk.MEDIUM);
                                                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/custodian/inspectors/forking/conversationstable/ForkedConversationReporterV2", "evaluateForkableConversation", 242, "ForkedConversationReporterV2.kt")).D("Newly inserted conversation %s is a fork of existing conversation(s) %s.", this.f.C(), fcva.aF(collection2, ",", null, null, null, 62));
                                                    }
                                                } else {
                                                    ekrw ekrwVarH2 = g.h();
                                                    ekrwVarH2.X(eksq.a, "BugleTelephony");
                                                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/custodian/inspectors/forking/conversationstable/ForkedConversationReporterV2", "evaluateForkableConversation", 234, "ForkedConversationReporterV2.kt")).t("No duplicate conversations found for conversation %s", this.f.C());
                                                    j(4);
                                                }
                                            }
                                        }
                                    }
                                    return obj2;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    eieuVar = eieuVarH2;
                                    try {
                                        throw th2;
                                    } catch (Throwable th4) {
                                        fczl.a(eieuVar, th2);
                                        throw th4;
                                    }
                                }
                            }
                        }
                        th = null;
                        z = false;
                        fczl.a(eieuVarH, th);
                        if (!z) {
                        }
                    } else {
                        th = null;
                        z = false;
                        fczl.a(eieuVarH, th);
                        if (!z) {
                        }
                    }
                    return fctx.a;
                } finally {
                }
            case 3:
                alqmVar = (alqm) aamqVar.a;
                fctl.b(objC);
                setH = (Set) objC;
                ekrg ekrgVar2 = g;
                ekrw ekrwVarG3 = ekrgVar2.g();
                ekrz ekrzVar2 = eksq.a;
                ekrwVarG3.X(ekrzVar2, "BugleTelephony");
                ekrd ekrdVar3 = (ekrd) ekrwVarG3.h("com/google/android/apps/messaging/custodian/inspectors/forking/conversationstable/ForkedConversationReporterV2", "evaluateForkableConversation", 165, "ForkedConversationReporterV2.kt");
                bojh bojhVar2 = this.f;
                ekrdVar3.B("Conversation %s has %d participants", bojhVar2.C(), setH.size());
                if (i(alqmVar)) {
                }
                eieuVarH = eiiy.h("ForkedConversationReporterV2#isAnyRecipientNotAPhoneNumber");
                if (setH instanceof Collection) {
                    it = setH.iterator();
                    while (it.hasNext()) {
                    }
                    th = null;
                    z = false;
                    fczl.a(eieuVarH, th);
                    if (!z) {
                    }
                    break;
                }
                return fctx.a;
            case 4:
                eieuVar = aamqVar.f;
                Set set2 = (Set) aamqVar.b;
                alqm alqmVar3 = (alqm) aamqVar.a;
                try {
                    fctl.b(objC);
                    set = set2;
                    alqmVar2 = alqmVar3;
                    Map map22 = (Map) objC;
                    fczl.a(eieuVar, null);
                    if (i(alqmVar2)) {
                    }
                    ekrw ekrwVarG22 = g.g();
                    ekrwVarG22.X(eksq.a, "BugleTelephony");
                    ((ekrd) ekrwVarG22.h("com/google/android/apps/messaging/custodian/inspectors/forking/conversationstable/ForkedConversationReporterV2", "evaluateForkableConversation", 207, "ForkedConversationReporterV2.kt")).u("Found %d participants matching the %d destinations", listQ.size(), set.size());
                    this.o.d("Bugle.Custodian.ForkedConversationReporterV2.FoundForkedParticipant", fcva.q(map22.values()).size() - set.size());
                    aamqVar.a = alqmVar2;
                    aamqVar.b = map22;
                    obj = null;
                    aamqVar.f = null;
                    aamqVar.e = 5;
                    objD = d(listQ, aamqVar);
                    if (objD != obj2) {
                    }
                    return obj2;
                } catch (Throwable th5) {
                    th2 = th5;
                    throw th2;
                }
            case 5:
                map = (Map) aamqVar.b;
                alqmVar2 = (alqm) aamqVar.a;
                fctl.b(objC);
                obj = null;
                map.getClass();
                aamqVar.a = obj;
                aamqVar.b = obj;
                aamqVar.e = 6;
                objC = b(map, (ekib) objC, alqmVar2, aamqVar);
                if (objC != obj2) {
                }
                return obj2;
            case 6:
                fctl.b(objC);
                collection = (Collection) objC;
                if (collection.isEmpty()) {
                }
                break;
            case 7:
                Collection collection3 = (Collection) aamqVar.a;
                fctl.b(objC);
                collection2 = collection3;
                ekrw ekrwVarJ2 = g.j();
                ekrwVarJ2.X(eksq.a, "BugleTelephony");
                ekrd ekrdVar22 = (ekrd) ekrwVarJ2;
                ekrdVar22.Z(eksk.MEDIUM);
                ((ekrd) ekrdVar22.h("com/google/android/apps/messaging/custodian/inspectors/forking/conversationstable/ForkedConversationReporterV2", "evaluateForkableConversation", 242, "ForkedConversationReporterV2.kt")).D("Newly inserted conversation %s is a fork of existing conversation(s) %s.", this.f.C(), fcva.aF(collection2, ",", null, null, null, 62));
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r14v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r15v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0109, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0234, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x025e, code lost:
    
        r0 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0284, code lost:
    
        if (r5 == r3) goto L97;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:82:0x021b, B:81:0x0219], limit reached: 137 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0299 A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:13:0x0040, B:98:0x0287, B:68:0x01be, B:70:0x01c4, B:71:0x01e3, B:73:0x01e9, B:75:0x01fb, B:77:0x0209, B:79:0x0213, B:95:0x0264, B:82:0x021b, B:83:0x021f, B:85:0x0225, B:88:0x0236, B:89:0x023a, B:91:0x0240, B:101:0x0299, B:103:0x029f, B:100:0x0294, B:18:0x0064, B:56:0x0160, B:58:0x016a, B:32:0x00c9, B:34:0x00cf, B:36:0x00e9, B:53:0x013c, B:39:0x00f0, B:40:0x00f4, B:42:0x00fa, B:45:0x010b, B:46:0x010f, B:48:0x0115, B:61:0x0175, B:62:0x0188, B:64:0x018e, B:66:0x01aa, B:67:0x01ae, B:102:0x029d, B:25:0x0086, B:26:0x0096, B:28:0x009c, B:30:0x00b3, B:31:0x00b7), top: B:114:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:13:0x0040, B:98:0x0287, B:68:0x01be, B:70:0x01c4, B:71:0x01e3, B:73:0x01e9, B:75:0x01fb, B:77:0x0209, B:79:0x0213, B:95:0x0264, B:82:0x021b, B:83:0x021f, B:85:0x0225, B:88:0x0236, B:89:0x023a, B:91:0x0240, B:101:0x0299, B:103:0x029f, B:100:0x0294, B:18:0x0064, B:56:0x0160, B:58:0x016a, B:32:0x00c9, B:34:0x00cf, B:36:0x00e9, B:53:0x013c, B:39:0x00f0, B:40:0x00f4, B:42:0x00fa, B:45:0x010b, B:46:0x010f, B:48:0x0115, B:61:0x0175, B:62:0x0188, B:64:0x018e, B:66:0x01aa, B:67:0x01ae, B:102:0x029d, B:25:0x0086, B:26:0x0096, B:28:0x009c, B:30:0x00b3, B:31:0x00b7), top: B:114:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016a A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:13:0x0040, B:98:0x0287, B:68:0x01be, B:70:0x01c4, B:71:0x01e3, B:73:0x01e9, B:75:0x01fb, B:77:0x0209, B:79:0x0213, B:95:0x0264, B:82:0x021b, B:83:0x021f, B:85:0x0225, B:88:0x0236, B:89:0x023a, B:91:0x0240, B:101:0x0299, B:103:0x029f, B:100:0x0294, B:18:0x0064, B:56:0x0160, B:58:0x016a, B:32:0x00c9, B:34:0x00cf, B:36:0x00e9, B:53:0x013c, B:39:0x00f0, B:40:0x00f4, B:42:0x00fa, B:45:0x010b, B:46:0x010f, B:48:0x0115, B:61:0x0175, B:62:0x0188, B:64:0x018e, B:66:0x01aa, B:67:0x01ae, B:102:0x029d, B:25:0x0086, B:26:0x0096, B:28:0x009c, B:30:0x00b3, B:31:0x00b7), top: B:114:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c4 A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:13:0x0040, B:98:0x0287, B:68:0x01be, B:70:0x01c4, B:71:0x01e3, B:73:0x01e9, B:75:0x01fb, B:77:0x0209, B:79:0x0213, B:95:0x0264, B:82:0x021b, B:83:0x021f, B:85:0x0225, B:88:0x0236, B:89:0x023a, B:91:0x0240, B:101:0x0299, B:103:0x029f, B:100:0x0294, B:18:0x0064, B:56:0x0160, B:58:0x016a, B:32:0x00c9, B:34:0x00cf, B:36:0x00e9, B:53:0x013c, B:39:0x00f0, B:40:0x00f4, B:42:0x00fa, B:45:0x010b, B:46:0x010f, B:48:0x0115, B:61:0x0175, B:62:0x0188, B:64:0x018e, B:66:0x01aa, B:67:0x01ae, B:102:0x029d, B:25:0x0086, B:26:0x0096, B:28:0x009c, B:30:0x00b3, B:31:0x00b7), top: B:114:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x015c -> B:56:0x0160). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x0284 -> B:98:0x0287). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Map map, ekib ekibVar, alqm alqmVar, fcxy fcxyVar) throws Throwable {
        aams aamsVar;
        eieu eieuVarH;
        Object obj;
        ArrayList arrayList;
        Iterator it;
        Map map2;
        aams aamsVar2;
        Object obj2;
        Iterable iterable;
        Map map3;
        Object obj3;
        Iterator it2;
        ArrayList arrayList2;
        Object obj4;
        Collection collection;
        if (fcxyVar instanceof aams) {
            aamsVar = (aams) fcxyVar;
            int i = aamsVar.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                aamsVar.k = i - Integer.MIN_VALUE;
            } else {
                aamsVar = new aams(this, fcxyVar);
            }
        }
        Object obj5 = aamsVar.i;
        Object obj6 = fcyl.a;
        int i2 = aamsVar.k;
        int i3 = 1;
        try {
            if (i2 == 0) {
                fctl.b(obj5);
                if (!eicg.b(aamsVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieuVarH = eiiy.h("ForkedConversationReporterV2#findConversationsWithOneParticipantForEachDestination");
                ekhx ekhxVarX = ekibVar.x();
                ekhxVarX.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj7 : ekhxVarX) {
                    if (ekibVar.c((Long) obj7).size() == map.size()) {
                        arrayList3.add(obj7);
                    }
                }
                obj = ekibVar;
                arrayList = new ArrayList();
                it = arrayList3.iterator();
                map2 = map;
                aamsVar2 = aamsVar;
                obj2 = alqmVar;
                if (it.hasNext()) {
                }
            } else if (i2 == 1) {
                int i4 = aamsVar.h;
                Object obj8 = aamsVar.f;
                it = (Iterator) aamsVar.e;
                Object obj9 = aamsVar.d;
                eieuVarH = aamsVar.l;
                Object obj10 = aamsVar.c;
                Object obj11 = aamsVar.b;
                Object obj12 = aamsVar.a;
                fctl.b(obj5);
                aams aamsVar3 = aamsVar;
                obj2 = obj10;
                Object next = obj8;
                arrayList = obj9;
                obj = obj11;
                int i5 = 1;
                Map map4 = obj12;
                if ((((((Boolean) obj5).booleanValue() ? 1 : 0) ^ i5) & i4) != 0) {
                    arrayList.add(next);
                }
                aamsVar2 = aamsVar3;
                map2 = map4;
                i3 = 1;
                if (it.hasNext()) {
                    next = it.next();
                    Long l = (Long) next;
                    Set setAv = fcva.av(((ekib) obj).c(l));
                    Collection collectionValues = map2.values();
                    if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                        Iterator it3 = collectionValues.iterator();
                        loop3: while (it3.hasNext()) {
                            List list = (List) it3.next();
                            list.getClass();
                            if (!list.isEmpty()) {
                                Iterator it4 = list.iterator();
                                while (it4.hasNext()) {
                                    String strR = ((ParticipantsTable.BindData) it4.next()).R();
                                    strR.getClass();
                                    it3 = it3;
                                    if (setAv.contains(new Long(Long.parseLong(strR)))) {
                                        break;
                                    }
                                }
                                break loop3;
                            }
                            break;
                        }
                        i3 = 1;
                    }
                    l.getClass();
                    long jLongValue = l.longValue();
                    aamsVar2.a = map2;
                    aamsVar2.b = obj;
                    aamsVar2.c = obj2;
                    aamsVar2.l = eieuVarH;
                    aamsVar2.d = arrayList;
                    aamsVar2.e = it;
                    aamsVar2.f = next;
                    aamsVar2.h = i3;
                    i5 = 1;
                    aamsVar2.k = 1;
                    Object objG = g(jLongValue, aamsVar2);
                    if (objG != obj6) {
                        map4 = map2;
                        obj5 = objG;
                        aamsVar3 = aamsVar2;
                        i4 = i3;
                        if ((((((Boolean) obj5).booleanValue() ? 1 : 0) ^ i5) & i4) != 0) {
                        }
                        aamsVar2 = aamsVar3;
                        map2 = map4;
                        i3 = 1;
                        if (it.hasNext()) {
                            if (obj2 == null) {
                                iterable = fcvo.a;
                                List listAh = fcva.ah(arrayList, iterable);
                                fczl.a(eieuVarH, null);
                                return listAh;
                            }
                            ekhx ekhxVarX2 = ((ekhe) obj).x();
                            ekhxVarX2.getClass();
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj13 : ekhxVarX2) {
                                if (((ekib) obj).c((Long) obj13).size() + 1 == map2.size()) {
                                    arrayList4.add(obj13);
                                }
                            }
                            ArrayList arrayList5 = new ArrayList();
                            map3 = map2;
                            obj3 = obj2;
                            aamsVar = aamsVar2;
                            it2 = arrayList4.iterator();
                            arrayList2 = arrayList;
                            obj4 = obj;
                            collection = arrayList5;
                            if (it2.hasNext()) {
                            }
                        }
                    }
                    return obj6;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i6 = aamsVar.h;
                Object next2 = aamsVar.g;
                it2 = (Iterator) aamsVar.f;
                collection = (Collection) aamsVar.e;
                Object obj14 = aamsVar.d;
                eieuVarH = aamsVar.l;
                obj3 = aamsVar.c;
                obj4 = aamsVar.b;
                Object obj15 = aamsVar.a;
                fctl.b(obj5);
                Object objG2 = obj5;
                ArrayList arrayList6 = obj14;
                Map map5 = obj15;
                arrayList2 = arrayList6;
                map3 = map5;
                if ((i6 & (!((Boolean) objG2).booleanValue() ? 1 : 0)) != 0) {
                    collection.add(next2);
                    arrayList2 = arrayList6;
                    map3 = map5;
                }
                if (it2.hasNext()) {
                    iterable = (List) collection;
                    arrayList = arrayList2;
                    List listAh2 = fcva.ah(arrayList, iterable);
                    fczl.a(eieuVarH, null);
                    return listAh2;
                }
                next2 = it2.next();
                Long l2 = (Long) next2;
                Set setAv2 = fcva.av(((ekib) obj4).c(l2));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map3.entrySet()) {
                    Long l3 = l2;
                    if (!fdbq.f(entry.getKey(), obj3)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                    l2 = l3;
                }
                Long l4 = l2;
                Collection collectionValues2 = linkedHashMap.values();
                if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                    Iterator it5 = collectionValues2.iterator();
                    loop1: while (it5.hasNext()) {
                        List list2 = (List) it5.next();
                        list2.getClass();
                        if (!list2.isEmpty()) {
                            Iterator it6 = list2.iterator();
                            while (it6.hasNext()) {
                                String strR2 = ((ParticipantsTable.BindData) it6.next()).R();
                                strR2.getClass();
                                Iterator it7 = it5;
                                if (setAv2.contains(new Long(Long.parseLong(strR2)))) {
                                    break;
                                }
                                it5 = it7;
                            }
                            break loop1;
                        }
                        break;
                    }
                }
                i6 = 1;
                l4.getClass();
                long jLongValue2 = l4.longValue();
                aamsVar.a = map3;
                aamsVar.b = obj4;
                aamsVar.c = obj3;
                aamsVar.l = eieuVarH;
                aamsVar.d = arrayList2;
                aamsVar.e = collection;
                aamsVar.f = it2;
                aamsVar.g = next2;
                aamsVar.h = i6;
                aamsVar.k = 2;
                objG2 = g(jLongValue2, aamsVar);
                arrayList6 = arrayList2;
                map5 = map3;
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        aamt aamtVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof aamt) {
            aamtVar = (aamt) fcxyVar;
            int i = aamtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aamtVar.c = i - Integer.MIN_VALUE;
            } else {
                aamtVar = new aamt(this, fcxyVar);
            }
        }
        Object obj = aamtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aamtVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(aamtVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("ForkedConversationReporterV2#getConversationParticipantMessagingIdentities");
            try {
                aipo aipoVar = this.e;
                aamx aamxVar = new aamx(this, null);
                aamtVar.d = eieuVarH;
                aamtVar.c = 1;
                Object objA = aipq.a(aipoVar, "Bugle.Custodian.ForkedConversationReporterV2.GetConversationParticipants.Duration", aamxVar, aamtVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                eieuVar = eieuVarH;
                obj = objA;
            } catch (Throwable th2) {
                eieuVar = eieuVarH;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = aamtVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        Set set = (Set) obj;
        fczl.a(eieuVar, null);
        return set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(List list, fcxy fcxyVar) throws Throwable {
        aamy aamyVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof aamy) {
            aamyVar = (aamy) fcxyVar;
            int i = aamyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aamyVar.c = i - Integer.MIN_VALUE;
            } else {
                aamyVar = new aamy(this, fcxyVar);
            }
        }
        Object obj = aamyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aamyVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(aamyVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("ForkedConversationReporterV2#getConversationsContainingParticipants");
            try {
                aipo aipoVar = this.e;
                aand aandVar = new aand(list, this, null);
                aamyVar.d = eieuVarH;
                aamyVar.c = 1;
                Object objA = aipq.a(aipoVar, "Bugle.Custodian.ForkedConversationReporterV2.GetConversationsContainingParticipants.Duration", aandVar, aamyVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = objA;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = aamyVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        ekib ekibVar = (ekib) obj;
        fczl.a(eieuVar, null);
        ekibVar.getClass();
        return ekibVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009e, code lost:
    
        if (r9 != r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
    
        if (r9 != r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f1, code lost:
    
        if (r9 != r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00f1 -> B:43:0x00f3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        aane aaneVar;
        BugleConversationId bugleConversationId;
        anpj anpjVarF;
        eiju eijuVarB;
        ekqg ekqgVar;
        if (fcxyVar instanceof aane) {
            aaneVar = (aane) fcxyVar;
            int i = aaneVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aaneVar.d = i - Integer.MIN_VALUE;
            } else {
                aaneVar = new aane(this, fcxyVar);
            }
        }
        Object objC = aaneVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = aaneVar.d;
        boolean zA = false;
        if (i2 == 0) {
            fctl.b(objC);
            bugleConversationId = new BugleConversationId(this.f.C());
            eiju eijuVarB2 = ((DefaultConversation) ((ajvr) this.q.b()).L(bugleConversationId, false)).f.b();
            eijuVarB2.getClass();
            aaneVar.a = bugleConversationId;
            aaneVar.d = 1;
            objC = fdxs.c(eijuVarB2, aaneVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            bugleConversationId = (BugleConversationId) aaneVar.a;
            fctl.b(objC);
        } else if (i2 == 2) {
            bugleConversationId = (BugleConversationId) aaneVar.a;
            fctl.b(objC);
            aoio aoioVar = (aoio) objC;
            if (aoioVar != null) {
                zA = aoioVar.a();
            }
            if (zA) {
                return emvh.SELF_NOT_RCS_CAPABLE;
            }
            eiju eijuVarB3 = ((anty) this.p.b()).e(bugleConversationId).b();
            aaneVar.a = null;
            aaneVar.d = 3;
            objC = fdxs.c(eijuVarB3, aaneVar);
        } else if (i2 == 3) {
            fctl.b(objC);
            ekqh it = ((ekgb) objC).iterator();
            it.getClass();
            ekqgVar = it;
            if (ekqgVar.hasNext()) {
            }
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ekqgVar = (ekqg) aaneVar.a;
            fctl.b(objC);
            if (!((anyy) objC).r()) {
                return emvh.RECIPIENT_NOT_RCS_CAPABLE;
            }
            if (ekqgVar.hasNext()) {
                return emvh.OTHER_FORKING_REASON;
            }
            eiju eijuVarB4 = ((ResolvedRecipient) ekqgVar.next()).E(2).b();
            eijuVarB4.getClass();
            aaneVar.a = ekqgVar;
            aaneVar.d = 4;
            objC = fdxs.c(eijuVarB4, aaneVar);
        }
        aoer aoerVarH = ((ajts) objC).h();
        if (aoerVarH != null && (anpjVarF = aoerVarH.f()) != null && (eijuVarB = anpjVarF.b()) != null) {
            aaneVar.a = bugleConversationId;
            aaneVar.d = 2;
            objC = fdxs.c(eijuVarB, aaneVar);
        } else if (zA) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        aanf aanfVar;
        if (fcxyVar instanceof aanf) {
            aanfVar = (aanf) fcxyVar;
            int i = aanfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aanfVar.c = i - Integer.MIN_VALUE;
            } else {
                aanfVar = new aanf(this, fcxyVar);
            }
        }
        Object objC = aanfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aanfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (!bvdi.d(this.f.k())) {
                return false;
            }
            eiju eijuVarB = ((DefaultConversation) ((ajvr) this.q.b()).L(new BugleConversationId(conversationIdType), false)).f.b();
            eijuVarB.getClass();
            aanfVar.c = 1;
            objC = fdxs.c(eijuVarB, aanfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ajts ajtsVar = (ajts) objC;
        if (!bvdi.d(ajtsVar.A())) {
            return false;
        }
        String strM = ajtsVar.w() ? null : ajtsVar.m();
        bojh bojhVar = this.f;
        return Boolean.valueOf(fdbq.f(strM, bojhVar.H() != bvdp.NAME_IS_AUTOMATIC ? bojhVar.Y() : null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(long j, fcxy fcxyVar) throws Throwable {
        aang aangVar;
        if (fcxyVar instanceof aang) {
            aangVar = (aang) fcxyVar;
            int i = aangVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aangVar.c = i - Integer.MIN_VALUE;
            } else {
                aangVar = new aang(this, fcxyVar);
            }
        }
        Object objC = aangVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aangVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((DefaultConversation) ((ajvr) this.q.b()).L(new BugleConversationId(new ConversationIdType(j)), false)).f.b();
            eijuVarB.getClass();
            aangVar.c = 1;
            objC = fdxs.c(eijuVarB, aangVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ajts ajtsVar = (ajts) objC;
        return Boolean.valueOf(bvdi.d(ajtsVar.A()) & (ajtsVar.B() != 0));
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Type inference failed for r15v2. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v19. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v8. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v6. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r6v8. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r7v17. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r7v22. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r9v12. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x036d, code lost:
    
        if (r0 != r3) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0134: MOVE (r8 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:309), block:B:37:0x0133 */
    /* JADX WARN: Removed duplicated region for block: B:45:0x017c A[Catch: all -> 0x041d, TRY_LEAVE, TryCatch #6 {all -> 0x041d, blocks: (B:43:0x0176, B:45:0x017c, B:50:0x01b7, B:54:0x01ee, B:56:0x023a, B:58:0x023f, B:60:0x0251, B:62:0x0267, B:94:0x041c, B:93:0x0419, B:55:0x0227, B:90:0x0414), top: B:113:0x0176, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b7 A[Catch: all -> 0x041d, TRY_ENTER, TryCatch #6 {all -> 0x041d, blocks: (B:43:0x0176, B:45:0x017c, B:50:0x01b7, B:54:0x01ee, B:56:0x023a, B:58:0x023f, B:60:0x0251, B:62:0x0267, B:94:0x041c, B:93:0x0419, B:55:0x0227, B:90:0x0414), top: B:113:0x0176, inners: #1, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0337 A[Catch: all -> 0x0063, TryCatch #3 {all -> 0x0063, blocks: (B:16:0x005d, B:76:0x036f, B:78:0x0384, B:80:0x038a, B:82:0x03c6, B:83:0x03cc, B:72:0x0331, B:74:0x0337, B:84:0x03d5, B:71:0x0309, B:68:0x02ab, B:41:0x014a), top: B:107:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03d5 A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #3 {all -> 0x0063, blocks: (B:16:0x005d, B:76:0x036f, B:78:0x0384, B:80:0x038a, B:82:0x03c6, B:83:0x03cc, B:72:0x0331, B:74:0x0337, B:84:0x03d5, B:71:0x0309, B:68:0x02ab, B:41:0x014a), top: B:107:0x0027 }] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [aapx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x01a5 -> B:48:0x01ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x036d -> B:76:0x036f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Collection collection, fcxy fcxyVar) throws Throwable {
        aanh aanhVar;
        Throwable th;
        Closeable closeable;
        Closeable closeable2;
        Map linkedHashMap;
        Collection collection2;
        Iterator it;
        Closeable closeable3;
        awfh awfhVar;
        aani aaniVar;
        enno ennoVar;
        int i;
        Closeable closeable4;
        aapv aapvVar;
        enno ennoVar2;
        Map map;
        Object obj;
        enno ennoVar3;
        axcy axcyVarE;
        Map map2;
        Collection collection3;
        enno ennoVar4;
        entw entwVar;
        entw entwVar2;
        awfh awfhVar2;
        enno ennoVar5;
        enno ennoVar6;
        entw entwVar3;
        aapv aapvVar2;
        enno ennoVar7;
        entw entwVar4;
        entw entwVar5;
        enno ennoVar8;
        awfh awfhVar3;
        ?? r9;
        Map map3;
        Iterator it2;
        if (fcxyVar instanceof aanh) {
            aanhVar = (aanh) fcxyVar;
            int i2 = aanhVar.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aanhVar.o = i2 - Integer.MIN_VALUE;
            } else {
                aanhVar = new aanh(this, fcxyVar);
            }
        }
        Object objE = aanhVar.m;
        fcyl fcylVar = fcyl.a;
        int i3 = aanhVar.o;
        try {
            try {
                if (i3 == 0) {
                    fctl.b(objE);
                    if (!eicg.b(aanhVar.u())) {
                        throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                    }
                    eieu eieuVarH = eiiy.h("ForkedConversationReporterV2#reportForkedConversations");
                    awfh awfhVarA = this.h.a(this.j.a());
                    collection2 = collection;
                    linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(collection2, 10)), 16));
                    it = collection2.iterator();
                    closeable3 = eieuVarH;
                    awfhVar = awfhVarA;
                    aaniVar = this;
                    if (it.hasNext()) {
                    }
                    return fcylVar;
                }
                if (i3 == 1) {
                    linkedHashMap = (Map) aanhVar.h;
                    Object obj2 = aanhVar.g;
                    it = (Iterator) aanhVar.f;
                    Map map4 = (LinkedHashMap) aanhVar.e;
                    aaniVar = (aani) aanhVar.d;
                    awfhVar = (awfh) aanhVar.c;
                    Closeable closeable5 = (Closeable) aanhVar.b;
                    Collection collection4 = (Collection) aanhVar.a;
                    fctl.b(objE);
                    try {
                        Boolean bool = (Boolean) objE;
                        bool.booleanValue();
                        linkedHashMap.put(obj2, bool);
                        if (it.hasNext()) {
                            Object next = it.next();
                            ConversationIdType conversationIdType = new ConversationIdType(((Number) next).longValue());
                            aanhVar.a = collection2;
                            aanhVar.b = closeable3;
                            aanhVar.c = awfhVar;
                            aanhVar.d = aaniVar;
                            aanhVar.e = linkedHashMap;
                            aanhVar.f = it;
                            aanhVar.g = next;
                            aanhVar.h = linkedHashMap;
                            aanhVar.o = 1;
                            Object objF = aaniVar.f(conversationIdType, aanhVar);
                            if (objF != fcylVar) {
                                Closeable closeable6 = closeable3;
                                obj2 = next;
                                objE = objF;
                                closeable5 = closeable6;
                                collection4 = collection2;
                                map4 = linkedHashMap;
                                Boolean bool2 = (Boolean) objE;
                                bool2.booleanValue();
                                linkedHashMap.put(obj2, bool2);
                                linkedHashMap = map4;
                                closeable3 = closeable5;
                                collection2 = collection4;
                                if (it.hasNext()) {
                                    aapx aapxVar = this.l;
                                    aaps aapsVar = new aaps();
                                    aapsVar.d(emvl.CONVERSATION_FORKING);
                                    bojh bojhVar = this.f;
                                    aapsVar.c(bojhVar.C());
                                    emvf emvfVar = (emvf) emvi.a.createBuilder();
                                    emvfVar.getClass();
                                    ennoVar = new enno(emvfVar);
                                    boolean z = ((crny) this.n.b()).a() > 1;
                                    emvf emvfVar2 = ennoVar.a;
                                    emvfVar2.copyOnWrite();
                                    emvi emviVar = (emvi) emvfVar2.instance;
                                    i = 4;
                                    emviVar.b |= 8;
                                    emviVar.e = z;
                                    aanhVar.a = collection2;
                                    aanhVar.b = closeable3;
                                    aanhVar.c = awfhVar;
                                    aanhVar.d = ennoVar;
                                    aanhVar.e = ennoVar;
                                    aanhVar.f = ennoVar;
                                    aanhVar.g = linkedHashMap;
                                    aanhVar.h = aapsVar;
                                    aanhVar.i = aapxVar;
                                    aanhVar.o = 2;
                                    baxe baxeVar = (baxe) this.k.b();
                                    ConversationIdType conversationIdTypeC = bojhVar.C();
                                    eieu eieuVarK = eiiy.k("MessageDatabaseOperations#getEarliestMessageForConversation");
                                    try {
                                        String[] strArr = MessagesTable.a;
                                        brec brecVar = new brec();
                                        brecVar.m(conversationIdTypeC);
                                        MessageCoreData messageCoreDataG = baxeVar.g(new brdv(brecVar));
                                        eieuVarK.close();
                                        Boolean boolValueOf = Boolean.valueOf((messageCoreDataG == null || (axcyVarE = ((bbdl) this.m.b()).e(messageCoreDataG.v())) == null) ? false : ((crny) this.n.b()).h(axcyVarE.e()).B());
                                        if (boolValueOf != fcylVar) {
                                            closeable4 = closeable3;
                                            aapvVar = aapsVar;
                                            ennoVar2 = ennoVar;
                                            map = linkedHashMap;
                                            obj = aapxVar;
                                            objE = boolValueOf;
                                            ennoVar3 = ennoVar2;
                                            boolean zBooleanValue = ((Boolean) objE).booleanValue();
                                            emvf emvfVar3 = ennoVar.a;
                                            emvfVar3.copyOnWrite();
                                            emvi emviVar2 = (emvi) emvfVar3.instance;
                                            emvi emviVar3 = emvi.a;
                                            emviVar2.b |= 4;
                                            emviVar2.d = zBooleanValue;
                                            aanhVar.a = collection2;
                                            aanhVar.b = closeable4;
                                            aanhVar.c = awfhVar;
                                            aanhVar.d = ennoVar2;
                                            aanhVar.e = ennoVar3;
                                            aanhVar.f = ennoVar3;
                                            aanhVar.g = map;
                                            aanhVar.h = aapvVar;
                                            aanhVar.i = obj;
                                            aanhVar.o = 3;
                                            objE = e(aanhVar);
                                            if (objE != fcylVar) {
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                        return fcylVar;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable2 = closeable3;
                        throw th;
                    }
                    linkedHashMap = map4;
                    closeable3 = closeable5;
                    collection2 = collection4;
                } else {
                    if (i3 == 2) {
                        obj = (aapx) aanhVar.i;
                        aapvVar = (aapv) aanhVar.h;
                        Map map5 = (Map) aanhVar.g;
                        enno ennoVar9 = (enno) aanhVar.f;
                        enno ennoVar10 = (enno) aanhVar.e;
                        ennoVar2 = (enno) aanhVar.d;
                        awfhVar = (awfh) aanhVar.c;
                        closeable4 = (Closeable) aanhVar.b;
                        Collection collection5 = (Collection) aanhVar.a;
                        fctl.b(objE);
                        map = map5;
                        ennoVar3 = ennoVar10;
                        collection2 = collection5;
                        ennoVar = ennoVar9;
                        i = 4;
                        boolean zBooleanValue2 = ((Boolean) objE).booleanValue();
                        emvf emvfVar32 = ennoVar.a;
                        emvfVar32.copyOnWrite();
                        emvi emviVar22 = (emvi) emvfVar32.instance;
                        emvi emviVar32 = emvi.a;
                        emviVar22.b |= 4;
                        emviVar22.d = zBooleanValue2;
                        aanhVar.a = collection2;
                        aanhVar.b = closeable4;
                        aanhVar.c = awfhVar;
                        aanhVar.d = ennoVar2;
                        aanhVar.e = ennoVar3;
                        aanhVar.f = ennoVar3;
                        aanhVar.g = map;
                        aanhVar.h = aapvVar;
                        aanhVar.i = obj;
                        aanhVar.o = 3;
                        objE = e(aanhVar);
                        if (objE != fcylVar) {
                            map2 = map;
                            collection3 = collection2;
                            closeable2 = closeable4;
                            ennoVar4 = ennoVar3;
                            emvh emvhVar = (emvh) objE;
                            emvhVar.getClass();
                            emvf emvfVar4 = ennoVar3.a;
                            emvfVar4.copyOnWrite();
                            emvi emviVar4 = (emvi) emvfVar4.instance;
                            emvi emviVar5 = emvi.a;
                            emviVar4.f = emvhVar.e;
                            emviVar4.b |= 16;
                            emvn emvnVar = (emvn) emvo.a.createBuilder();
                            emvnVar.getClass();
                            entwVar = new entw(emvnVar);
                            eiju eijuVarB = awfhVar.b(this.f.C());
                            eijuVarB.getClass();
                            aanhVar.a = collection3;
                            aanhVar.b = closeable2;
                            aanhVar.c = awfhVar;
                            aanhVar.d = ennoVar2;
                            aanhVar.e = ennoVar4;
                            aanhVar.f = entwVar;
                            aanhVar.g = entwVar;
                            aanhVar.h = entwVar;
                            aanhVar.i = map2;
                            aanhVar.j = aapvVar;
                            aanhVar.k = obj;
                            aanhVar.o = i;
                            objE = fdxs.c(eijuVarB, aanhVar);
                            if (objE != fcylVar) {
                            }
                        }
                        return fcylVar;
                    }
                    if (i3 == 3) {
                        obj = (aapx) aanhVar.i;
                        aapvVar = (aapv) aanhVar.h;
                        map2 = (Map) aanhVar.g;
                        ennoVar3 = (enno) aanhVar.f;
                        enno ennoVar11 = (enno) aanhVar.e;
                        enno ennoVar12 = (enno) aanhVar.d;
                        awfh awfhVar4 = (awfh) aanhVar.c;
                        Closeable closeable7 = (Closeable) aanhVar.b;
                        Collection collection6 = (Collection) aanhVar.a;
                        try {
                            fctl.b(objE);
                            ennoVar4 = ennoVar11;
                            closeable2 = closeable7;
                            awfhVar = awfhVar4;
                            ennoVar2 = ennoVar12;
                            i = 4;
                            collection3 = collection6;
                            emvh emvhVar2 = (emvh) objE;
                            emvhVar2.getClass();
                            emvf emvfVar42 = ennoVar3.a;
                            emvfVar42.copyOnWrite();
                            emvi emviVar42 = (emvi) emvfVar42.instance;
                            emvi emviVar52 = emvi.a;
                            emviVar42.f = emvhVar2.e;
                            emviVar42.b |= 16;
                            emvn emvnVar2 = (emvn) emvo.a.createBuilder();
                            emvnVar2.getClass();
                            entwVar = new entw(emvnVar2);
                            eiju eijuVarB2 = awfhVar.b(this.f.C());
                            eijuVarB2.getClass();
                            aanhVar.a = collection3;
                            aanhVar.b = closeable2;
                            aanhVar.c = awfhVar;
                            aanhVar.d = ennoVar2;
                            aanhVar.e = ennoVar4;
                            aanhVar.f = entwVar;
                            aanhVar.g = entwVar;
                            aanhVar.h = entwVar;
                            aanhVar.i = map2;
                            aanhVar.j = aapvVar;
                            aanhVar.k = obj;
                            aanhVar.o = i;
                            objE = fdxs.c(eijuVarB2, aanhVar);
                            if (objE != fcylVar) {
                                entwVar2 = entwVar;
                                awfhVar2 = awfhVar;
                                ennoVar5 = ennoVar2;
                                ennoVar6 = ennoVar4;
                                entwVar3 = entwVar2;
                                objE.getClass();
                                emvn emvnVar3 = entwVar.a;
                                emvnVar3.copyOnWrite();
                                emvo emvoVar = (emvo) emvnVar3.instance;
                                emvo emvoVar2 = emvo.a;
                                emvoVar.c = (emuh) objE;
                                emvoVar.b |= 1;
                                Iterator it3 = collection3.iterator();
                                enno ennoVar13 = ennoVar5;
                                aapvVar2 = aapvVar;
                                ennoVar7 = ennoVar13;
                                entwVar4 = entwVar2;
                                entwVar5 = entwVar3;
                                ennoVar8 = ennoVar6;
                                awfhVar3 = awfhVar2;
                                r9 = obj;
                                map3 = map2;
                                it2 = it3;
                                if (!it2.hasNext()) {
                                }
                            }
                            return fcylVar;
                        } catch (Throwable th3) {
                            th = th3;
                            closeable2 = closeable7;
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                fczl.a(closeable2, th);
                                throw th4;
                            }
                        }
                    }
                    if (i3 == 4) {
                        obj = aanhVar.k;
                        aapvVar = (aapv) aanhVar.j;
                        map2 = (Map) aanhVar.i;
                        entwVar = (entw) aanhVar.h;
                        entw entwVar6 = (entw) aanhVar.g;
                        entw entwVar7 = (entw) aanhVar.f;
                        enno ennoVar14 = (enno) aanhVar.e;
                        enno ennoVar15 = (enno) aanhVar.d;
                        awfh awfhVar5 = (awfh) aanhVar.c;
                        Closeable closeable8 = (Closeable) aanhVar.b;
                        collection3 = (Collection) aanhVar.a;
                        fctl.b(objE);
                        entwVar2 = entwVar6;
                        closeable2 = closeable8;
                        awfhVar2 = awfhVar5;
                        ennoVar5 = ennoVar15;
                        ennoVar6 = ennoVar14;
                        entwVar3 = entwVar7;
                        objE.getClass();
                        emvn emvnVar32 = entwVar.a;
                        emvnVar32.copyOnWrite();
                        emvo emvoVar3 = (emvo) emvnVar32.instance;
                        emvo emvoVar22 = emvo.a;
                        emvoVar3.c = (emuh) objE;
                        emvoVar3.b |= 1;
                        Iterator it32 = collection3.iterator();
                        enno ennoVar132 = ennoVar5;
                        aapvVar2 = aapvVar;
                        ennoVar7 = ennoVar132;
                        entwVar4 = entwVar2;
                        entwVar5 = entwVar3;
                        ennoVar8 = ennoVar6;
                        awfhVar3 = awfhVar2;
                        r9 = obj;
                        map3 = map2;
                        it2 = it32;
                        if (!it2.hasNext()) {
                        }
                    } else {
                        if (i3 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        long jLongValue = aanhVar.l;
                        it2 = (Iterator) aanhVar.j;
                        aapx aapxVar2 = (aapx) aanhVar.i;
                        aapvVar2 = (aapv) aanhVar.h;
                        map3 = (Map) aanhVar.g;
                        entwVar4 = (entw) aanhVar.f;
                        entwVar5 = (entw) aanhVar.e;
                        ennoVar8 = (enno) aanhVar.d;
                        ennoVar7 = (enno) aanhVar.c;
                        awfhVar3 = (awfh) aanhVar.b;
                        closeable2 = (Closeable) aanhVar.a;
                        fctl.b(objE);
                        aapx aapxVar3 = aapxVar2;
                        emug emugVar = (emug) ((emuh) objE).toBuilder();
                        Boolean bool3 = (Boolean) map3.get(new Long(jLongValue));
                        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
                        emugVar.copyOnWrite();
                        emuh emuhVar = (emuh) emugVar.instance;
                        emuh emuhVar2 = emuh.a;
                        emuhVar.b |= 16;
                        emuhVar.i = zBooleanValue3;
                        emuh emuhVar3 = (emuh) emugVar.build();
                        emvn emvnVar4 = entwVar4.a;
                        DesugarCollections.unmodifiableList(((emvo) emvnVar4.instance).d).getClass();
                        emuhVar3.getClass();
                        emvnVar4.copyOnWrite();
                        emvo emvoVar4 = (emvo) emvnVar4.instance;
                        emvo emvoVar5 = emvo.a;
                        evtg evtgVar = emvoVar4.d;
                        if (!evtgVar.c()) {
                            emvoVar4.d = evsn.mutableCopy(evtgVar);
                        }
                        emvoVar4.d.add(emuhVar3);
                        r9 = aapxVar3;
                        if (!it2.hasNext()) {
                            evsn evsnVarBuild = entwVar5.a.build();
                            evsnVarBuild.getClass();
                            emvf emvfVar5 = ennoVar8.a;
                            emvfVar5.copyOnWrite();
                            emvi emviVar6 = (emvi) emvfVar5.instance;
                            emvi emviVar7 = emvi.a;
                            emviVar6.c = (emvo) evsnVarBuild;
                            emviVar6.b |= 1;
                            evsn evsnVarBuild2 = ennoVar7.a.build();
                            evsnVarBuild2.getClass();
                            aapvVar2.b((emvi) evsnVarBuild2);
                            r9.b(aapvVar2.e());
                            fczl.a(closeable2, null);
                            return fctx.a;
                        }
                        jLongValue = ((Number) it2.next()).longValue();
                        eiju eijuVarB3 = awfhVar3.b(new ConversationIdType(jLongValue));
                        eijuVarB3.getClass();
                        aanhVar.a = closeable2;
                        aanhVar.b = awfhVar3;
                        aanhVar.c = ennoVar7;
                        aanhVar.d = ennoVar8;
                        aanhVar.e = entwVar5;
                        aanhVar.f = entwVar4;
                        aanhVar.g = map3;
                        aanhVar.h = aapvVar2;
                        aanhVar.i = r9;
                        aanhVar.j = it2;
                        aanhVar.k = null;
                        aanhVar.l = jLongValue;
                        aanhVar.o = 5;
                        objE = fdxs.c(eijuVarB3, aanhVar);
                        aapxVar3 = r9;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                closeable2 = closeable;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }
}
