package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccsc implements cmpi {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender");
    public final cmsm b;
    public final cmss c;
    private final fdjx d;
    private final ccap e;
    private final ccpm f;
    private final cmnp g;
    private final ccrt h;
    private final ccer i;
    private final cmpi j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccsc(fdjx fdjxVar, cbqj cbqjVar, ccap ccapVar, ccpm ccpmVar, cmnp cmnpVar, ccrt ccrtVar, cmsm cmsmVar, cmss cmssVar, ccer ccerVar, cmpi cmpiVar) {
        fdjxVar.getClass();
        cbqjVar.getClass();
        ccapVar.getClass();
        ccpmVar.getClass();
        cmnpVar.getClass();
        ccerVar.getClass();
        this.d = fdjxVar;
        this.e = ccapVar;
        this.f = ccpmVar;
        this.g = cmnpVar;
        this.h = ccrtVar;
        this.b = cmsmVar;
        this.c = cmssVar;
        this.i = ccerVar;
        this.j = cmpiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmpi
    public final eiju a(MessageCoreData messageCoreData, asrg asrgVar, Optional optional) {
        messageCoreData.getClass();
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleE2eeMls");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender", "sendChatMessage", 58, "MlsRcsChatMessageSender.kt")).t("SendChatMessage %s", messageCoreData.F());
        return messageCoreData.cY() ? this.j.a(messageCoreData, asrgVar, optional) : auvw.c(this.d, fcyi.a, fdjz.a, new ccsb(this, messageCoreData, asrgVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:84:? */
    /* JADX DEBUG: Multi-variable search result rejected for r12v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v17, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v20, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v19, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r3v22, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r3v26, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r3v27, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r3v28, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: java.lang.String */
    /* JADX WARN: Can't wrap try/catch for region: R(22:0|2|(2:4|(1:6)(1:7))(0)|8|(1:90)|(3:(2:85|(1:(7:13|14|15|49|50|51|52)(2:16|17))(6:18|19|20|83|45|(1:47)(2:57|(2:59|60)(2:61|(2:63|64)(2:65|66)))))(4:23|88|24|25)|79|80)(5:28|91|29|(1:32)|67)|95|33|34|86|35|36|93|37|(1:39)|40|41|81|42|(4:44|83|45|(0)(0))|67|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(22:0|2|(2:4|(1:6)(1:7))(0)|8|90|(3:(2:85|(1:(7:13|14|15|49|50|51|52)(2:16|17))(6:18|19|20|83|45|(1:47)(2:57|(2:59|60)(2:61|(2:63|64)(2:65|66)))))(4:23|88|24|25)|79|80)(5:28|91|29|(1:32)|67)|95|33|34|86|35|36|93|37|(1:39)|40|41|81|42|(4:44|83|45|(0)(0))|67|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0125, code lost:
    
        if (r0 != r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x019e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x019f, code lost:
    
        r7 = r19;
        r2 = r2;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01a2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a3, code lost:
    
        r21 = r2;
        r3 = "com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender";
        r2 = "BugleE2eeMls";
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01aa, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01ab, code lost:
    
        r21 = r2;
        r2 = "BugleE2eeMls";
        r3 = "com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender";
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01b2, code lost:
    
        r21 = r2;
        r3 = "com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender";
        r2 = "BugleE2eeMls";
        r7 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010c A[Catch: Exception -> 0x014d, TryCatch #1 {Exception -> 0x014d, blocks: (B:49:0x0127, B:45:0x0106, B:47:0x010c), top: B:83:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0152 A[Catch: Exception -> 0x014a, TryCatch #5 {Exception -> 0x014a, blocks: (B:51:0x0138, B:57:0x0152, B:59:0x0159, B:61:0x0163, B:63:0x0167, B:65:0x0197, B:66:0x019c), top: B:90:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageCoreData messageCoreData, asrg asrgVar, aubx aubxVar, fdae fdaeVar, fcxy fcxyVar) throws Throwable {
        ccrz ccrzVar;
        MessageCoreData messageCoreData2;
        String str;
        Object obj;
        Object obj2;
        String str2;
        asrg asrgVar2;
        ccep ccepVar;
        Object obj3;
        boolean z;
        aubx aubxVar2;
        String str3;
        MessageCoreData messageCoreData3;
        String str4;
        Object obj4;
        Object objA;
        Object obj5;
        int i;
        ccad ccadVar;
        MessageCoreData messageCoreData4;
        MessageCoreData messageCoreData5 = messageCoreData;
        if (fcxyVar instanceof ccrz) {
            ccrzVar = (ccrz) fcxyVar;
            int i2 = ccrzVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ccrzVar.e = i2 - Integer.MIN_VALUE;
            } else {
                ccrzVar = new ccrz(this, fcxyVar);
            }
        }
        ccrz ccrzVar2 = ccrzVar;
        Object obj6 = ccrzVar2.c;
        fcyl fcylVar = fcyl.a;
        int i3 = ccrzVar2.e;
        String str5 = 1;
        try {
        } catch (Exception e) {
            e = e;
            obj = messageCoreData5;
            str = obj6;
            messageCoreData2 = i3;
        }
        if (i3 == 0) {
            fctl.b(obj6);
            try {
                ccer ccerVar = this.i;
                ConversationIdType conversationIdTypeA = messageCoreData5.A();
                conversationIdTypeA.getClass();
                ccep ccepVarA = ccerVar.a(conversationIdTypeA, asrgVar);
                ccpm ccpmVar = this.f;
                ccrzVar2.a = messageCoreData5;
                ccrzVar2.f = asrgVar;
                ccrzVar2.g = aubxVar;
                obj2 = fdaeVar;
                ccrzVar2.b = obj2;
                ccrzVar2.h = ccepVarA;
                ccrzVar2.e = 1;
                Object objE = ccpmVar.e(messageCoreData5);
                if (objE != fcylVar) {
                    str2 = "MlsRcsChatMessageSender.kt";
                    asrgVar2 = asrgVar;
                    ccepVar = ccepVarA;
                    obj3 = objE;
                    z = 3;
                    aubxVar2 = aubxVar;
                    messageCoreData4 = messageCoreData5;
                }
                return fcylVar;
            } catch (Exception e2) {
                e = e2;
                String str6 = "com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender";
                Object obj7 = "BugleE2eeMls";
                String str7 = "MlsRcsChatMessageSender.kt";
                messageCoreData2 = messageCoreData;
                obj = obj7;
                str = str6;
                str5 = str7;
                ekrw ekrwVarI = a.i();
                ekrwVarI.X(eksq.a, obj);
                ((ekrd) ((ekrd) ekrwVarI).g(e).h(str, "encryptAndSendViaChatApi", 164, str5)).q("Failed to encrypt and send MLS message via Chat API.");
                return cmnp.k(e, messageCoreData2.F(), 9);
            }
        }
        if (i3 != 1) {
            try {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj8 = ccrzVar2.a;
                    fctl.b(obj6);
                    messageCoreData3 = obj8;
                    objA = obj6;
                    str4 = "com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender";
                    obj4 = "BugleE2eeMls";
                    str3 = "MlsRcsChatMessageSender.kt";
                    augz augzVar = (augz) objA;
                    ekrw ekrwVarE = a.e();
                    ekrwVarE.X(eksq.a, obj4);
                    ((ekrd) ekrwVarE.h(str4, "encryptAndSendViaChatApi", 145, str3)).t("sendMlsMessage response %s", augzVar);
                    return this.g.b(augzVar);
                }
                Object obj9 = ccrzVar2.a;
                fctl.b(obj6);
                messageCoreData3 = obj9;
                obj5 = obj6;
                str4 = "com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender";
                obj4 = "BugleE2eeMls";
                i = 3;
                str3 = "MlsRcsChatMessageSender.kt";
                try {
                    ccadVar = (ccad) obj5;
                    if (ccadVar instanceof ccab) {
                        String str8 = str3;
                        if (ccadVar instanceof ccac) {
                            return chvf.j(-1, 0).a();
                        }
                        if (!(ccadVar instanceof ccaa)) {
                            throw new fctg();
                        }
                        ekrw ekrwVarH = a.h();
                        ekrwVarH.X(eksq.a, obj4);
                        ekrd ekrdVar = (ekrd) ekrwVarH;
                        ekrdVar.X(cqnc.e, messageCoreData3.F().f());
                        ((ekrd) ekrdVar.h(str4, "encryptAndSendViaChatApi", 158, str8)).q("NO_RETRY for the message encryption during sending.");
                        return chvf.j(i, 0).a();
                    }
                    ccrt ccrtVar = this.h;
                    ccar ccarVar = ((ccab) ccadVar).a;
                    evvp evvpVarC = evxc.c(messageCoreData3.r());
                    evvpVarC.getClass();
                    ccrzVar2.a = messageCoreData3;
                    ccrzVar2.e = i;
                    objA = ccrtVar.a(ccarVar, evvpVarC, ccrzVar2);
                    obj4 = obj4;
                    str4 = str4;
                    messageCoreData3 = messageCoreData3;
                } catch (Exception e3) {
                    e = e3;
                    str5 = str3;
                    obj = obj4;
                    str = str4;
                    messageCoreData2 = messageCoreData3;
                }
            } catch (Exception e4) {
                e = e4;
                messageCoreData2 = messageCoreData5;
                str = "com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender";
                obj = "BugleE2eeMls";
                str5 = "MlsRcsChatMessageSender.kt";
            }
        } else {
            ccepVar = ccrzVar2.h;
            Object obj10 = ccrzVar2.b;
            aubx aubxVar3 = ccrzVar2.g;
            asrg asrgVar3 = ccrzVar2.f;
            Object obj11 = ccrzVar2.a;
            try {
                fctl.b(obj6);
                aubxVar2 = aubxVar3;
                z = 3;
                asrgVar2 = asrgVar3;
                str2 = "MlsRcsChatMessageSender.kt";
                obj2 = obj10;
                messageCoreData4 = obj11;
                obj3 = obj6;
            } catch (Exception e5) {
                e = e5;
                str = "com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender";
                obj = "BugleE2eeMls";
                str5 = "MlsRcsChatMessageSender.kt";
                messageCoreData2 = obj11;
            }
        }
        ekrw ekrwVarI2 = a.i();
        ekrwVarI2.X(eksq.a, obj);
        ((ekrd) ((ekrd) ekrwVarI2).g(e).h(str, "encryptAndSendViaChatApi", 164, str5)).q("Failed to encrypt and send MLS message via Chat API.");
        return cmnp.k(e, messageCoreData2.F(), 9);
        ccpl ccplVar = (ccpl) obj3;
        ccap ccapVar = this.e;
        basd basdVarF = messageCoreData4.F();
        basdVarF.getClass();
        basd basdVarE = messageCoreData4.E();
        basdVarE.getClass();
        eyga eygaVarAc = messageCoreData4.ac();
        if (eygaVarAc == null) {
            eyfy eyfyVar = (eyfy) eyga.a.createBuilder();
            eyfyVar.getClass();
            eygaVarAc = eygb.b(eyfyVar);
        }
        ccsa ccsaVar = new ccsa(obj2);
        ccrzVar2.a = messageCoreData4;
        ccrzVar2.f = null;
        ccrzVar2.g = null;
        ccrzVar2.b = null;
        ccrzVar2.h = null;
        ccrzVar2.e = 2;
        ccep ccepVar2 = ccepVar;
        messageCoreData = messageCoreData4;
        str3 = str2;
        Object obj12 = "BugleE2eeMls";
        i = 3;
        String str9 = "com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsChatMessageSender";
        Object objA2 = ccapVar.a(ccepVar2, ccplVar, basdVarF, basdVarE, aubxVar2, asrgVar2, eygaVarAc, null, ccsaVar, ccrzVar2);
        if (objA2 != fcylVar) {
            obj5 = objA2;
            messageCoreData3 = messageCoreData;
            obj4 = obj12;
            str4 = str9;
            ccadVar = (ccad) obj5;
            if (ccadVar instanceof ccab) {
            }
        }
        return fcylVar;
    }
}
