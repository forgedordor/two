package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akjl extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ BugleConversation e;
    final /* synthetic */ akjm f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akjl(BugleConversation bugleConversation, akjm akjmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = bugleConversation;
        this.f = akjmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akjl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v38, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v40, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x021a, code lost:
    
        if (r4.e(r5, r2, r3, r20) != r1) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01cd A[PHI: r2 r3 r17 r18 r19
      0x01cd: PHI (r2v34 ajts) = (r2v41 ajts), (r2v42 ajts) binds: [B:54:0x01cb, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x01cd: PHI (r3v6 java.lang.Object) = (r3v5 java.lang.Object), (r3v15 java.lang.Object) binds: [B:54:0x01cb, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x01cd: PHI (r17v2 boolean) = (r17v1 boolean), (r17v5 boolean) binds: [B:54:0x01cb, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x01cd: PHI (r18v2 java.lang.String) = (r18v1 java.lang.String), (r18v4 java.lang.String) binds: [B:54:0x01cb, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]
      0x01cd: PHI (r19v2 java.lang.String) = (r19v1 java.lang.String), (r19v4 java.lang.String) binds: [B:54:0x01cb, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01dd  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object obj2;
        Object objC2;
        Optional optionalE;
        ajts ajtsVar;
        ekgb ekgbVar;
        ArrayList arrayList;
        Iterator<E> it;
        akjm akjmVar;
        boolean z;
        ConversationIdType conversationIdType;
        String str;
        String str2;
        cins cinsVar;
        Object obj3;
        ajts ajtsVar2;
        Object objC3;
        ajts ajtsVar3;
        aubl aublVar;
        aubk aubkVarB;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = ((DefaultConversation) this.e).f.b();
            eijuVarB.getClass();
            this.d = 1;
            objC = fdxs.c(eijuVarB, this);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
            objC = obj;
        } else {
            if (i == 2) {
                obj2 = this.b;
                Object obj4 = this.a;
                fctl.b(obj);
                objC2 = obj;
                ajtsVar = obj4;
                ekgbVar = (ekgb) objC2;
                ekgbVar.getClass();
                if (!ekgbVar.isEmpty()) {
                    Iterator<E> it2 = ekgbVar.iterator();
                    while (it2.hasNext()) {
                        if (((ResolvedRecipient) it2.next()).g().e().isEmpty()) {
                            ekrw ekrwVarJ = akjm.a.j();
                            ekrwVarJ.X(eksq.a, "BugleGroupManagement");
                            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate$upgradeConversation$1", "invokeSuspend", 146, "DefaultMmsGroupUpgradeDelegate.kt")).q("Some recipients have no rcs identifier.");
                            return false;
                        }
                    }
                }
                arrayList = new ArrayList();
                it = ekgbVar.iterator();
                while (it.hasNext()) {
                    Optional optionalE2 = ((ResolvedRecipient) it.next()).g().e();
                    optionalE2.getClass();
                    aubq aubqVar = (aubq) fdct.b(optionalE2);
                    if (aubqVar != null) {
                        arrayList.add(aubqVar);
                    }
                }
                akjmVar = this.f;
                BugleConversation bugleConversation = this.e;
                z = true;
                enbz enbzVar = (enbz) encn.b.createBuilder();
                enbzVar.getClass();
                ciok ciokVar = akjmVar.c;
                aika aikaVar = (aika) ciokVar.a.b();
                conversationIdType = ((DefaultConversation) bugleConversation).a.a;
                str = "invokeSuspend";
                str2 = "com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate$upgradeConversation$1";
                enuu.b(aikaVar.b(conversationIdType), enbzVar);
                enuu.c(3, enbzVar);
                enuu.d(2, enbzVar);
                ciokVar.a(enuu.a(enbzVar));
                cinsVar = cins.f;
                this.a = ajtsVar;
                this.b = obj2;
                this.c = arrayList;
                this.d = 3;
                if (akjmVar.f(conversationIdType, cinsVar, this) != fcylVar) {
                    obj3 = obj2;
                    ajtsVar2 = ajtsVar;
                    akjm akjmVar2 = this.f;
                    String strB = ebmh.b();
                    strB.getClass();
                    this.a = ajtsVar2;
                    this.b = null;
                    this.c = null;
                    this.d = 4;
                    objC3 = akjmVar2.c(strB, (aubq) obj3, arrayList, this);
                    ajtsVar3 = ajtsVar2;
                    if (objC3 != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 3) {
                Object obj5 = this.c;
                obj3 = this.b;
                Object obj6 = this.a;
                fctl.b(obj);
                arrayList = obj5;
                ajtsVar2 = obj6;
                z = true;
                str = "invokeSuspend";
                str2 = "com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate$upgradeConversation$1";
                akjm akjmVar22 = this.f;
                String strB2 = ebmh.b();
                strB2.getClass();
                this.a = ajtsVar2;
                this.b = null;
                this.c = null;
                this.d = 4;
                objC3 = akjmVar22.c(strB2, (aubq) obj3, arrayList, this);
                ajtsVar3 = ajtsVar2;
                if (objC3 != fcylVar) {
                    aublVar = ((auch) objC3).c;
                    if (aublVar == null) {
                    }
                    aubkVarB = aubk.b(aublVar.c);
                    if (aubkVarB == null) {
                    }
                    aubkVarB.getClass();
                    ekrw ekrwVarH = akjm.a.h();
                    ekrwVarH.X(eksq.a, "BugleGroupManagement");
                    ekrd ekrdVar = (ekrd) ekrwVarH;
                    BugleConversation bugleConversation2 = this.e;
                    ekrz ekrzVar = cqnc.t;
                    BugleConversationId bugleConversationId = ((DefaultConversation) bugleConversation2).a;
                    ekrdVar.X(ekrzVar, bugleConversationId);
                    ((ekrd) ekrdVar.h(str2, str, 168, "DefaultMmsGroupUpgradeDelegate.kt")).t("Upgraded group conversation, status=%s", aubkVarB);
                    akjm akjmVar3 = this.f;
                    ajtsVar3.getClass();
                    this.a = null;
                    this.d = 5;
                }
                return fcylVar;
            }
            if (i != 4) {
                fctl.b(obj);
                z = true;
                return Boolean.valueOf(z);
            }
            Object obj7 = this.a;
            fctl.b(obj);
            objC3 = obj;
            z = true;
            str = "invokeSuspend";
            str2 = "com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate$upgradeConversation$1";
            ajtsVar3 = obj7;
            aublVar = ((auch) objC3).c;
            if (aublVar == null) {
                aublVar = aubl.a;
            }
            aubkVarB = aubk.b(aublVar.c);
            if (aubkVarB == null) {
                aubkVarB = aubk.UNKNOWN_STATUS;
            }
            aubkVarB.getClass();
            ekrw ekrwVarH2 = akjm.a.h();
            ekrwVarH2.X(eksq.a, "BugleGroupManagement");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2;
            BugleConversation bugleConversation22 = this.e;
            ekrz ekrzVar2 = cqnc.t;
            BugleConversationId bugleConversationId2 = ((DefaultConversation) bugleConversation22).a;
            ekrdVar2.X(ekrzVar2, bugleConversationId2);
            ((ekrd) ekrdVar2.h(str2, str, 168, "DefaultMmsGroupUpgradeDelegate.kt")).t("Upgraded group conversation, status=%s", aubkVarB);
            akjm akjmVar32 = this.f;
            ajtsVar3.getClass();
            this.a = null;
            this.d = 5;
        }
        ajts ajtsVar4 = (ajts) objC;
        ekrg ekrgVar = akjm.a;
        ajtsVar4.getClass();
        if (ajtsVar4.c() != ajlj.GROUP || ajtsVar4.S()) {
            ekrw ekrwVarJ2 = akjm.a.j();
            ekrwVarJ2.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate$upgradeConversation$1", "invokeSuspend", 128, "DefaultMmsGroupUpgradeDelegate.kt")).q("Conversation is not a MMS group.");
            return false;
        }
        aoer aoerVarH = ajtsVar4.h();
        if (aoerVarH == null) {
            ekrw ekrwVarJ3 = akjm.a.j();
            ekrwVarJ3.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate$upgradeConversation$1", "invokeSuspend", 134, "DefaultMmsGroupUpgradeDelegate.kt")).q("No active self identity.");
            return false;
        }
        alqm alqmVar = (alqm) fdct.b(aoerVarH.o());
        obj2 = (alqmVar == null || (optionalE = alqmVar.e()) == null) ? null : (aubq) fdct.b(optionalE);
        if (obj2 == null) {
            ekrw ekrwVarJ4 = akjm.a.j();
            ekrwVarJ4.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarJ4.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate$upgradeConversation$1", "invokeSuspend", 140, "DefaultMmsGroupUpgradeDelegate.kt")).q("self identity has no rcs identifier.");
            return false;
        }
        eiju eijuVarB2 = ((DefaultConversation) this.e).d.b();
        eijuVarB2.getClass();
        this.a = ajtsVar4;
        this.b = obj2;
        this.d = 2;
        objC2 = fdxs.c(eijuVarB2, this);
        ajtsVar = ajtsVar4;
        if (objC2 != fcylVar) {
            ekgbVar = (ekgb) objC2;
            ekgbVar.getClass();
            if (!ekgbVar.isEmpty()) {
            }
            arrayList = new ArrayList();
            it = ekgbVar.iterator();
            while (it.hasNext()) {
            }
            akjmVar = this.f;
            BugleConversation bugleConversation3 = this.e;
            z = true;
            enbz enbzVar2 = (enbz) encn.b.createBuilder();
            enbzVar2.getClass();
            ciok ciokVar2 = akjmVar.c;
            aika aikaVar2 = (aika) ciokVar2.a.b();
            conversationIdType = ((DefaultConversation) bugleConversation3).a.a;
            str = "invokeSuspend";
            str2 = "com/google/android/apps/messaging/shared/api/messaging/conversation/mmsgroupupgrade/DefaultMmsGroupUpgradeDelegate$upgradeConversation$1";
            enuu.b(aikaVar2.b(conversationIdType), enbzVar2);
            enuu.c(3, enbzVar2);
            enuu.d(2, enbzVar2);
            ciokVar2.a(enuu.a(enbzVar2));
            cinsVar = cins.f;
            this.a = ajtsVar;
            this.b = obj2;
            this.c = arrayList;
            this.d = 3;
            if (akjmVar.f(conversationIdType, cinsVar, this) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akjl(this.e, this.f, fcxyVar);
    }
}
