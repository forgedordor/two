package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbzh {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsUpgrader");
    private final cbqj b;
    private final fcsu c;
    private final awxo d;
    private final awnf e;
    private final aoew f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbzh(cbqj cbqjVar, fcsu fcsuVar, awxo awxoVar, awnf awnfVar, aoew aoewVar) {
        cbqjVar.getClass();
        fcsuVar.getClass();
        awxoVar.getClass();
        awnfVar.getClass();
        aoewVar.getClass();
        this.b = cbqjVar;
        this.c = fcsuVar;
        this.d = awxoVar;
        this.e = awnfVar;
        this.f = aoewVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a8, code lost:
    
        if (r2 != r4) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aufh aufhVar, ccep ccepVar, fcxy fcxyVar) throws Throwable {
        cbzf cbzfVar;
        ccep ccepVar2;
        axcm axcmVarA;
        awky awkyVar;
        Object objB;
        aufh aufhVar2;
        axcm axcmVar;
        ConversationIdType conversationIdType;
        ConversationIdType conversationIdType2;
        aufh aufhVar3;
        ccep ccepVar3;
        awky awkyVar2;
        aubq aubqVar;
        aufh aufhVar4 = aufhVar;
        if (fcxyVar instanceof cbzf) {
            cbzfVar = (cbzf) fcxyVar;
            int i = cbzfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbzfVar.d = i - Integer.MIN_VALUE;
            } else {
                cbzfVar = new cbzf(this, fcxyVar);
            }
        }
        Object objE = cbzfVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cbzfVar.d;
        if (i2 == 0) {
            fctl.b(objE);
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsUpgrader", "upgrade1on1Conversation", 96, "ConversationMlsUpgrader.kt")).q("Trying to find or create the conversation via the sender/receiver pair.");
            axfx axfxVar = aufhVar4.i;
            if (axfxVar == null) {
                axfxVar = axfx.a;
            }
            String str = axfxVar.b;
            str.getClass();
            if (!fdgn.H(str)) {
                ccepVar2 = ccepVar;
                axfx axfxVar2 = aufhVar4.i;
                if (axfxVar2 == null) {
                    axfxVar2 = axfx.a;
                }
                axfxVar2.getClass();
                axcmVarA = awzn.a(axfxVar2);
                atzy atzyVar = (atzy) this.c.b();
                awkyVar = aufhVar4.e;
                if (awkyVar == null) {
                    awkyVar = awky.a;
                }
                awkyVar.getClass();
                awjl awjlVarA = awjj.a(awkyVar);
                ajsm ajsmVar = ajsm.b;
                cbzfVar.e = aufhVar4;
                cbzfVar.f = ccepVar2;
                cbzfVar.a = axcmVarA;
                cbzfVar.d = 2;
                objB = atzyVar.b(awjlVarA, axcmVarA, ajsmVar, cbzfVar);
                if (objB != fcylVar) {
                    aufhVar2 = aufhVar4;
                    axcmVar = axcmVarA;
                    objE = objB;
                    conversationIdType = (ConversationIdType) objE;
                    if (!conversationIdType.b()) {
                    }
                }
                return fcylVar;
            }
            awxo awxoVar = this.d;
            aubq aubqVar2 = aufhVar4.h;
            if (aubqVar2 == null) {
                aubqVar2 = aubq.a;
            }
            aubqVar2.getClass();
            cbzfVar.e = aufhVar4;
            ccepVar2 = ccepVar;
            cbzfVar.f = ccepVar2;
            cbzfVar.d = 1;
            objE = awxoVar.e(aubqVar2, cbzfVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ConversationIdType conversationIdType3 = (ConversationIdType) cbzfVar.a;
                    ccepVar3 = cbzfVar.f;
                    aufhVar3 = cbzfVar.e;
                    fctl.b(objE);
                    conversationIdType2 = conversationIdType3;
                    cbqj cbqjVar = this.b;
                    SelfIdentityId selfIdentityId = (SelfIdentityId) objE;
                    awkyVar2 = aufhVar3.e;
                    if (awkyVar2 == null) {
                        awkyVar2 = awky.a;
                    }
                    awkyVar2.getClass();
                    awjl awjlVarA2 = awjj.a(awkyVar2);
                    aubqVar = aufhVar3.h;
                    if (aubqVar == null) {
                        aubqVar = aubq.a;
                    }
                    aubq aubqVar3 = aubqVar;
                    aubqVar3.getClass();
                    boolean zF = cbqjVar.f(conversationIdType2, awjlVarA2, aubqVar3, cbqz.c, selfIdentityId, cbqw.a(ccepVar3.a));
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar = (ekrd) ekrwVarH;
                    ekrdVar.X(cqnc.s, conversationIdType2);
                    ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsUpgrader", "upgrade1on1Conversation", 137, "ConversationMlsUpgrader.kt");
                    Boolean boolValueOf = Boolean.valueOf(zF);
                    ekrdVar2.t("New MLS update to conversation? %b.", boolValueOf);
                    return boolValueOf;
                }
                axcmVar = (axcm) cbzfVar.a;
                ccep ccepVar4 = cbzfVar.f;
                aufhVar2 = cbzfVar.e;
                fctl.b(objE);
                ccepVar2 = ccepVar4;
                conversationIdType = (ConversationIdType) objE;
                if (!conversationIdType.b()) {
                    throw new IllegalArgumentException("The RCS conversation does not exist for the incoming message.");
                }
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar3 = (ekrd) ekrwVarE2;
                ekrdVar3.X(cqnc.s, conversationIdType);
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsUpgrader", "upgrade1on1Conversation", 121, "ConversationMlsUpgrader.kt")).t("Found matching conversation for messageId: %s", aufhVar2.j);
                aoew aoewVar = this.f;
                axcmVar.getClass();
                cbzfVar.e = aufhVar2;
                cbzfVar.f = ccepVar2;
                cbzfVar.a = conversationIdType;
                cbzfVar.d = 3;
                Object objA = aoewVar.a(axcmVar, cbzfVar);
                if (objA != fcylVar) {
                    conversationIdType2 = conversationIdType;
                    aufhVar3 = aufhVar2;
                    ccepVar3 = ccepVar2;
                    objE = objA;
                    cbqj cbqjVar2 = this.b;
                    SelfIdentityId selfIdentityId2 = (SelfIdentityId) objE;
                    awkyVar2 = aufhVar3.e;
                    if (awkyVar2 == null) {
                    }
                    awkyVar2.getClass();
                    awjl awjlVarA22 = awjj.a(awkyVar2);
                    aubqVar = aufhVar3.h;
                    if (aubqVar == null) {
                    }
                    aubq aubqVar32 = aubqVar;
                    aubqVar32.getClass();
                    boolean zF2 = cbqjVar2.f(conversationIdType2, awjlVarA22, aubqVar32, cbqz.c, selfIdentityId2, cbqw.a(ccepVar3.a));
                    ekrw ekrwVarH2 = a.h();
                    ekrwVarH2.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar4 = (ekrd) ekrwVarH2;
                    ekrdVar4.X(cqnc.s, conversationIdType2);
                    ekrd ekrdVar22 = (ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsUpgrader", "upgrade1on1Conversation", 137, "ConversationMlsUpgrader.kt");
                    Boolean boolValueOf2 = Boolean.valueOf(zF2);
                    ekrdVar22.t("New MLS update to conversation? %b.", boolValueOf2);
                    return boolValueOf2;
                }
                return fcylVar;
            }
            ccep ccepVar5 = cbzfVar.f;
            aufh aufhVar5 = cbzfVar.e;
            fctl.b(objE);
            ccepVar2 = ccepVar5;
            aufhVar4 = aufhVar5;
        }
        axcmVarA = ((awxn) objE).b();
        atzy atzyVar2 = (atzy) this.c.b();
        awkyVar = aufhVar4.e;
        if (awkyVar == null) {
        }
        awkyVar.getClass();
        awjl awjlVarA3 = awjj.a(awkyVar);
        ajsm ajsmVar2 = ajsm.b;
        cbzfVar.e = aufhVar4;
        cbzfVar.f = ccepVar2;
        cbzfVar.a = axcmVarA;
        cbzfVar.d = 2;
        objB = atzyVar2.b(awjlVarA3, axcmVarA, ajsmVar2, cbzfVar);
        if (objB != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(aufh aufhVar, ccep ccepVar, awso awsoVar, fcxy fcxyVar) throws Throwable {
        cbzg cbzgVar;
        ccep ccepVar2;
        awjl awjlVar;
        aufh aufhVar2;
        if (fcxyVar instanceof cbzg) {
            cbzgVar = (cbzg) fcxyVar;
            int i = cbzgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbzgVar.c = i - Integer.MIN_VALUE;
            } else {
                cbzgVar = new cbzg(this, fcxyVar);
            }
        }
        Object obj = cbzgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbzgVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsUpgrader", "upgradeGroupConversation", 59, "ConversationMlsUpgrader.kt")).q("Trying to find the conversation via the group token.");
            awjl awjlVarA = this.e.a(awou.a(awsoVar));
            atzy atzyVar = (atzy) this.c.b();
            cbzgVar.d = aufhVar;
            ccepVar2 = ccepVar;
            cbzgVar.e = ccepVar2;
            cbzgVar.f = awjlVarA;
            cbzgVar.c = 1;
            Object objA = atzyVar.a(awjlVarA, cbzgVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            awjlVar = awjlVarA;
            obj = objA;
            aufhVar2 = aufhVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            awjl awjlVar2 = cbzgVar.f;
            ccep ccepVar3 = cbzgVar.e;
            aufhVar2 = cbzgVar.d;
            fctl.b(obj);
            awjlVar = awjlVar2;
            ccepVar2 = ccepVar3;
        }
        ConversationIdType conversationIdType = (ConversationIdType) obj;
        if (conversationIdType.b()) {
            throw new IllegalArgumentException("The RCS group conversation does not exist for the incoming message.");
        }
        ekrg ekrgVar = a;
        ekrw ekrwVarE2 = ekrgVar.e();
        ekrz ekrzVar = eksq.a;
        ekrwVarE2.X(ekrzVar, "BugleE2eeMls");
        ekrd ekrdVar = (ekrd) ekrwVarE2;
        ekrz ekrzVar2 = cqnc.s;
        ekrdVar.X(ekrzVar2, conversationIdType);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsUpgrader", "upgradeGroupConversation", 69, "ConversationMlsUpgrader.kt")).t("Found matching group conversation for messageId: %s", aufhVar2.j);
        cbqj cbqjVar = this.b;
        aubq aubqVar = aufhVar2.h;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        aubq aubqVar2 = aubqVar;
        aubqVar2.getClass();
        boolean zF = cbqjVar.f(conversationIdType, awjlVar, aubqVar2, cbqz.c, null, cbqw.a(ccepVar2.a));
        ekrw ekrwVarH = ekrgVar.h();
        ekrwVarH.X(ekrzVar, "BugleE2eeMls");
        ekrd ekrdVar2 = (ekrd) ekrwVarH;
        ekrdVar2.X(ekrzVar2, conversationIdType);
        ekrd ekrdVar3 = (ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/ConversationMlsUpgrader", "upgradeGroupConversation", 88, "ConversationMlsUpgrader.kt");
        Boolean boolValueOf = Boolean.valueOf(zF);
        ekrdVar3.t("New MLS update to conversation? %b.", boolValueOf);
        return boolValueOf;
    }
}
