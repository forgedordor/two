package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cska extends fcyz implements fdat {
    Object a;
    Object b;
    boolean c;
    int d;
    final /* synthetic */ MessageIdType e;
    final /* synthetic */ List f;
    final /* synthetic */ cskc g;
    final /* synthetic */ ConversationIdType h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cska(MessageIdType messageIdType, List list, cskc cskcVar, ConversationIdType conversationIdType, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = messageIdType;
        this.f = list;
        this.g = cskcVar;
        this.h = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cska) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x034e, code lost:
    
        if (r1.a(r0, r2, r31) == r10) goto L149;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x030f A[PHI: r0 r2 r15
      0x030f: PHI (r0v75 java.lang.Object) = (r0v61 java.lang.Object), (r0v90 java.lang.Object) binds: [B:130:0x030d, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x030f: PHI (r2v25 java.lang.Object) = (r2v24 java.lang.Object), (r2v28 java.lang.Object) binds: [B:130:0x030d, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x030f: PHI (r15v12 java.lang.String) = (r15v11 java.lang.String), (r15v14 java.lang.String) binds: [B:130:0x030d, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0351  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object next;
        Object objB;
        Object obj2;
        MessageIdType messageIdTypeC;
        String str;
        Object objB2;
        boolean z;
        Object obj3;
        Object obj4;
        Object objB3;
        ezea ezeaVar;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            MessageIdType messageIdType = this.e;
            if (messageIdType.c()) {
                ekrw ekrwVarJ = cskc.b.j();
                ekrwVarJ.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement$enforceResult$1", "invokeSuspend", 59, "PenpalSpamEnforcement.kt")).q("Null or empty messageId, skipping Penpal enforcement");
                return fctx.a;
            }
            List list = this.f;
            if (list == null || list.isEmpty()) {
                ekrw ekrwVarE = cskc.b.e();
                ekrwVarE.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement$enforceResult$1", "invokeSuspend", 64, "PenpalSpamEnforcement.kt")).q("No classification found, skipping Penpal enforcement");
                return fctx.a;
            }
            cskc cskcVar = this.g;
            ArrayList arrayList = new ArrayList();
            for (Object obj5 : list) {
                ezgd ezgdVar = (ezgd) obj5;
                ezah ezahVarB = ezah.b(ezgdVar.d);
                if (ezahVarB == null) {
                    ezahVarB = ezah.UNRECOGNIZED;
                }
                if (ezahVarB == ezah.MOBILE_BERT_CLASSIFICATION) {
                    ezea ezeaVar2 = ezgdVar.b == 5 ? (ezea) ezgdVar.c : ezea.a;
                    ezeaVar2.getClass();
                    if (cskc.c(ezeaVar2)) {
                        arrayList.add(obj5);
                    }
                }
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    ezgd ezgdVar2 = (ezgd) next;
                    float f = (ezgdVar2.b == 5 ? (ezea) ezgdVar2.c : ezea.a).c;
                    do {
                        Object next2 = it.next();
                        ezgd ezgdVar3 = (ezgd) next2;
                        float f2 = (ezgdVar3.b == 5 ? (ezea) ezgdVar3.c : ezea.a).c;
                        int iCompare = Float.compare(f, f2);
                        if (iCompare < 0) {
                            f = f2;
                        }
                        if (iCompare < 0) {
                            next = next2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            ezgd ezgdVar4 = (ezgd) next;
            if (ezgdVar4 == null) {
                ekrw ekrwVarE2 = cskc.b.e();
                ekrwVarE2.X(eksq.a, "BugleSpam");
                ekrd ekrdVar = (ekrd) ekrwVarE2;
                ekrdVar.X(cqnc.b, messageIdType);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement$enforceResult$1", "invokeSuspend", 79, "PenpalSpamEnforcement.kt")).q("No Penpal classification met the threshold, skipping Penpal enforcement");
                return fctx.a;
            }
            ezea ezeaVar3 = ezgdVar4.b == 5 ? (ezea) ezgdVar4.c : ezea.a;
            ezeaVar3.getClass();
            this.a = ezgdVar4;
            this.d = 1;
            if (cskc.b(ezeaVar3)) {
                fcsu fcsuVar = cskcVar.g;
                MessageCoreData messageCoreDataA = ((baxe) fcsuVar.b()).A(messageIdType);
                if (messageCoreDataA == null) {
                    ekrw ekrwVarJ2 = cskc.b.j();
                    ekrwVarJ2.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement", "getSpamCheckParams", 156, "PenpalSpamEnforcement.kt")).q("Null message, skipping Penpal enforcement");
                } else {
                    if (messageCoreDataA.cS()) {
                        ConversationIdType conversationIdTypeA = messageCoreDataA.A();
                        baxe baxeVar = (baxe) fcsuVar.b();
                        eieu eieuVarK = eiiy.k("MessageDatabaseOperations#getLatestVisibleIncomingMessagesForConversation");
                        try {
                            String[] strArr = MessagesTable.a;
                            brec brecVar = new brec();
                            brecVar.m(conversationIdTypeA);
                            brecVar.aj(100, 117);
                            brecVar.A(false);
                            ekgb ekgbVarI = baxeVar.I(new brdv(brecVar), 1);
                            eieuVarK.close();
                            ekgbVarI.getClass();
                            MessageCoreData messageCoreData = (MessageCoreData) fcva.P(ekgbVarI);
                            messageIdTypeC = messageCoreData != null ? messageCoreData.C() : null;
                        } finally {
                        }
                    } else {
                        messageIdTypeC = messageCoreDataA.C();
                    }
                    if (messageIdTypeC == null) {
                        ekrw ekrwVarJ3 = cskc.b.j();
                        ekrwVarJ3.X(eksq.a, "BugleSpam");
                        ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement", "getSpamCheckParams", 174, "PenpalSpamEnforcement.kt")).q("Null messageIdToCheck, skipping Penpal enforcement");
                    } else {
                        objB = ((cscs) cskcVar.d.b()).b(messageIdTypeC, this);
                    }
                }
                objB = null;
            } else {
                objB = ((cscs) cskcVar.d.b()).b(messageIdType, this);
            }
            if (objB != fcylVar) {
                obj2 = ezgdVar4;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    fctl.b(obj);
                    return fctx.a;
                }
                Object obj6 = this.a;
                fctl.b(obj);
                obj3 = obj6;
                str = "PenpalSpamEnforcement.kt";
                objB3 = obj;
                cskc cskcVar2 = this.g;
                csew csewVar = (csew) objB3;
                ezgd ezgdVar5 = (ezgd) obj3;
                ezeaVar = ezgdVar5.b != 5 ? (ezea) ezgdVar5.c : ezea.a;
                ezeaVar.getClass();
                if (cskc.b(ezeaVar)) {
                    eykc eykcVar = csewVar.a;
                    if (eykcVar == eykc.SHOW_WARNING || eykcVar == eykc.MOVE_TO_SPAM_FOLDER) {
                        ConversationIdType conversationIdType = this.h;
                        if (((Optional) cskcVar2.f.b()).isPresent()) {
                            this.a = null;
                            this.d = 4;
                        } else {
                            ekrw ekrwVarE3 = cskc.b.e();
                            ekrwVarE3.X(eksq.a, "BugleSpam");
                            ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement$enforceResult$1", "invokeSuspend", 142, str)).q("Invalid enforcement result, skipping saving Penpal classification");
                        }
                    }
                }
                return fctx.a;
            }
            boolean z2 = this.c;
            Object obj7 = this.b;
            obj3 = this.a;
            fctl.b(obj);
            z = z2;
            str = "PenpalSpamEnforcement.kt";
            objB2 = obj;
            obj4 = obj7;
            if (!((Boolean) objB2).booleanValue()) {
                ekrw ekrwVarE4 = cskc.b.e();
                ekrwVarE4.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement$enforceResult$1", "invokeSuspend", 103, str)).q("Rejected, skipping Penpal enforcement");
                return fctx.a;
            }
            cczi ccziVar = crtr.a;
            if (crtr.h().booleanValue()) {
                ezgd ezgdVar6 = (ezgd) obj3;
                ezea ezeaVar4 = ezgdVar6.b == 5 ? (ezea) ezgdVar6.c : ezea.a;
                ezeaVar4.getClass();
                if (cskc.b(ezeaVar4)) {
                    ezea ezeaVar5 = ezgdVar6.b == 5 ? (ezea) ezgdVar6.c : ezea.a;
                    ezeaVar5.getClass();
                    String str2 = cskc.c(ezeaVar5) ? "multi_turn_scam" : null;
                    csev csevVar = new csev((csch) obj4, new csdd(eoff.SPAM, new csdo((((ezgd) obj3).b != 5 ? (ezea) r3.c : ezea.a).c), str2, null, null, 24), csdl.k, eoeo.MESSAGE_RECEIPT, null, z, 16);
                    cseu cseuVar = (cseu) this.g.c.b();
                    this.a = obj3;
                    this.b = null;
                    this.d = 3;
                    objB3 = cseuVar.b(csevVar, this);
                    if (objB3 != fcylVar) {
                        cskc cskcVar22 = this.g;
                        csew csewVar2 = (csew) objB3;
                        ezgd ezgdVar52 = (ezgd) obj3;
                        if (ezgdVar52.b != 5) {
                        }
                        ezeaVar.getClass();
                        if (cskc.b(ezeaVar)) {
                        }
                        return fctx.a;
                    }
                    return fcylVar;
                }
            }
            csev csevVar2 = new csev((csch) obj4, new csdd(eoff.SPAM, new csdo((((ezgd) obj3).b != 5 ? (ezea) r3.c : ezea.a).c), str2, null, null, 24), csdl.k, eoeo.MESSAGE_RECEIPT, null, z, 16);
            cseu cseuVar2 = (cseu) this.g.c.b();
            this.a = obj3;
            this.b = null;
            this.d = 3;
            objB3 = cseuVar2.b(csevVar2, this);
            if (objB3 != fcylVar) {
            }
            return fcylVar;
        }
        Object obj8 = this.a;
        fctl.b(obj);
        obj2 = obj8;
        objB = obj;
        csch cschVar = (csch) objB;
        if (cschVar == null) {
            ekrw ekrwVarJ4 = cskc.b.j();
            ekrwVarJ4.X(eksq.a, "BugleSpam");
            ((ekrd) ekrwVarJ4.h("com/google/android/apps/messaging/shared/util/spam/penpal/PenpalSpamEnforcement$enforceResult$1", "invokeSuspend", 86, "PenpalSpamEnforcement.kt")).q("Null incomingParams, skipping Penpal enforcement");
            return fctx.a;
        }
        cskc cskcVar3 = this.g;
        ezgd ezgdVar7 = (ezgd) obj2;
        ezea ezeaVar6 = ezgdVar7.b == 5 ? (ezea) ezgdVar7.c : ezea.a;
        ezeaVar6.getClass();
        fcsu fcsuVar2 = cskcVar3.e;
        boolean zB = cskc.b(ezeaVar6);
        csek csekVar = (csek) fcsuVar2.b();
        this.a = obj2;
        this.b = cschVar;
        this.c = zB;
        this.d = 2;
        str = "PenpalSpamEnforcement.kt";
        objB2 = csek.b(csekVar, cschVar, null, null, null, zB, null, null, this, 174);
        if (objB2 != fcylVar) {
            z = zB;
            obj3 = obj2;
            obj4 = cschVar;
            if (!((Boolean) objB2).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cska(this.e, this.f, this.g, this.h, fcxyVar);
    }
}
