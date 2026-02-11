package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.rcs.client.messaging.data.FileInformation;
import com.google.android.rcs.client.messaging.data.FileTransferInformation;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccto implements atnb {
    public final cctj a;
    private final ccer b;
    private final ccpm c;
    private final ccap d;
    private final efob e;
    private final arac f;
    private final atam g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccto(cctj cctjVar, ccer ccerVar, ccpm ccpmVar, ccap ccapVar, efob efobVar, arac aracVar) {
        cctjVar.getClass();
        ccerVar.getClass();
        ccpmVar.getClass();
        ccapVar.getClass();
        efobVar.getClass();
        aracVar.getClass();
        this.a = cctjVar;
        this.b = ccerVar;
        this.c = ccpmVar;
        this.d = ccapVar;
        this.e = efobVar;
        this.f = aracVar;
        this.g = new atam();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atnb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, aucl auclVar, asrg asrgVar, fcxy fcxyVar) throws Throwable {
        cctk cctkVar;
        if (fcxyVar instanceof cctk) {
            cctkVar = (cctk) fcxyVar;
            int i = cctkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cctkVar.c = i - Integer.MIN_VALUE;
            } else {
                cctkVar = new cctk(this, fcxyVar);
            }
        }
        Object objB = cctkVar.a;
        Object obj = fcyl.a;
        int i2 = cctkVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            cctkVar.c = 1;
            objB = b(messageCoreData, auclVar, asrgVar, cctkVar);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        return ((fcti) objB).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageCoreData messageCoreData, aucl auclVar, asrg asrgVar, fcxy fcxyVar) {
        cctl cctlVar;
        aucl auclVar2;
        Object objC;
        ccad ccadVar;
        FileInformation fileInformationI;
        efoe efoeVar;
        MessageCoreData messageCoreData2 = messageCoreData;
        if (fcxyVar instanceof cctl) {
            cctlVar = (cctl) fcxyVar;
            int i = cctlVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cctlVar.e = i - Integer.MIN_VALUE;
            } else {
                cctlVar = new cctl(this, fcxyVar);
            }
        }
        Object objA = cctlVar.c;
        Object obj = fcyl.a;
        int i2 = cctlVar.e;
        if (i2 == 0) {
            fctl.b(objA);
            if (!messageCoreData2.cB() || messageCoreData2.Q() == null || !messageCoreData2.Q().e()) {
                throw new IllegalStateException("Encryption protocol is not MLS.");
            }
            if (asrgVar == null) {
                throw new IllegalStateException("Required value was null.");
            }
            cctlVar.a = messageCoreData2;
            auclVar2 = auclVar;
            cctlVar.b = auclVar2;
            cctlVar.e = 1;
            objC = c(messageCoreData2, asrgVar, cctlVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            efoeVar = (efoe) cctlVar.b;
            ccadVar = (ccad) cctlVar.a;
            fctl.b(objA);
            return new fcti(ccadVar, efoeVar.b((eflb) objA));
        }
        aucl auclVar3 = (aucl) cctlVar.b;
        MessageCoreData messageCoreData3 = (MessageCoreData) cctlVar.a;
        fctl.b(objA);
        auclVar2 = auclVar3;
        messageCoreData2 = messageCoreData3;
        objC = objA;
        ccadVar = (ccad) objC;
        efoe efoeVarB = this.e.b(FileTransferInformation.class);
        cctlVar.a = ccadVar;
        cctlVar.b = efoeVarB;
        cctlVar.e = 2;
        efho efhoVar = new efho();
        atam atamVar = this.g;
        aucj aucjVar = auclVar2.c;
        if (aucjVar == null) {
            aucjVar = aucj.a;
        }
        Object objFM = atamVar.fM(aucjVar);
        objFM.getClass();
        efir efirVarC = ((FileInformation) objFM).c();
        arac aracVar = this.f;
        if (aracVar.a()) {
            aucj aucjVar2 = auclVar2.c;
            if (aucjVar2 == null) {
                aucjVar2 = aucj.a;
            }
            aubx aubxVar = aucjVar2.e;
            if (aubxVar == null) {
                aubxVar = aubx.a;
            }
            aubx aubxVar2 = cche.b;
            if (!aubxVar.equals(aubxVar2)) {
                aucj aucjVar3 = auclVar2.c;
                if (aucjVar3 == null) {
                    aucjVar3 = aucj.a;
                }
                aubx aubxVar3 = aucjVar3.e;
                if (aubxVar3 == null) {
                    aubxVar3 = aubx.a;
                }
                aubxVar3.getClass();
                throw new IllegalStateException("Unexpected content type while serializing. Expected: " + aubxVar2 + ", actual: " + auby.j(aubxVar3) + ".");
            }
        } else {
            String string = UUID.randomUUID().toString();
            string.getClass();
            String strSubstring = string.substring(0, 8);
            strSubstring.getClass();
            efirVarC.e(strSubstring);
            efirVarC.c(auby.d(cche.b));
        }
        efhoVar.c(efirVarC.i());
        if ((auclVar2.b & 2) != 0) {
            aucj aucjVar4 = auclVar2.d;
            if (aucjVar4 == null) {
                aucjVar4 = aucj.a;
            }
            Object objFM2 = atamVar.fM(aucjVar4);
            objFM2.getClass();
            efir efirVarC2 = ((FileInformation) objFM2).c();
            if (aracVar.a()) {
                aucj aucjVar5 = auclVar2.d;
                if (aucjVar5 == null) {
                    aucjVar5 = aucj.a;
                }
                aubx aubxVar4 = aucjVar5.e;
                if (aubxVar4 == null) {
                    aubxVar4 = aubx.a;
                }
                aubx aubxVar5 = cche.b;
                if (!aubxVar4.equals(aubxVar5)) {
                    aucj aucjVar6 = auclVar2.d;
                    if (aucjVar6 == null) {
                        aucjVar6 = aucj.a;
                    }
                    aubx aubxVar6 = aucjVar6.e;
                    if (aubxVar6 == null) {
                        aubxVar6 = aubx.a;
                    }
                    aubxVar6.getClass();
                    throw new IllegalStateException("Unexpected content type while serializing. Expected: " + aubxVar5 + ", actual: " + auby.j(aubxVar6) + ".");
                }
            } else {
                efirVarC2.c(auby.d(cche.b));
            }
            fileInformationI = efirVarC2.i();
        } else {
            fileInformationI = null;
        }
        if (fileInformationI != null) {
            efhoVar.e(fileInformationI);
        }
        if (ccadVar instanceof ccab) {
            ccar ccarVar = ((ccab) ccadVar).a;
            messageCoreData2.bs(ccarVar.f);
            efhoVar.d(ccarVar.c.d);
        }
        objA = efhoVar.a();
        if (objA != obj) {
            efoeVar = efoeVarB;
            return new fcti(ccadVar, efoeVar.b((eflb) objA));
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageCoreData messageCoreData, asrg asrgVar, fcxy fcxyVar) throws Throwable {
        cctm cctmVar;
        MessageCoreData messageCoreData2;
        ccep ccepVar;
        ccap ccapVar;
        asrg asrgVar2;
        if (fcxyVar instanceof cctm) {
            cctmVar = (cctm) fcxyVar;
            int i = cctmVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cctmVar.e = i - Integer.MIN_VALUE;
            } else {
                cctmVar = new cctm(this, fcxyVar);
            }
        }
        cctm cctmVar2 = cctmVar;
        Object obj = cctmVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cctmVar2.e;
        if (i2 == 0) {
            fctl.b(obj);
            ccap ccapVar2 = this.d;
            ccer ccerVar = this.b;
            ConversationIdType conversationIdTypeA = messageCoreData.A();
            conversationIdTypeA.getClass();
            ccep ccepVarA = ccerVar.a(conversationIdTypeA, asrgVar);
            ccpm ccpmVar = this.c;
            cctmVar2.a = messageCoreData;
            cctmVar2.f = asrgVar;
            cctmVar2.b = ccapVar2;
            cctmVar2.g = ccepVarA;
            cctmVar2.e = 1;
            Object objE = ccpmVar.e(messageCoreData);
            if (objE != fcylVar) {
                messageCoreData2 = messageCoreData;
                ccepVar = ccepVarA;
                ccapVar = ccapVar2;
                obj = objE;
                asrgVar2 = asrgVar;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        ccepVar = cctmVar2.g;
        Object obj2 = cctmVar2.b;
        asrg asrgVar3 = cctmVar2.f;
        Object obj3 = cctmVar2.a;
        fctl.b(obj);
        asrgVar2 = asrgVar3;
        ccapVar = obj2;
        messageCoreData2 = obj3;
        basd basdVarF = messageCoreData2.F();
        basdVarF.getClass();
        basd basdVarE = messageCoreData2.E();
        basdVarE.getClass();
        aubx aubxVar = cche.c;
        eyga eygaVarAc = messageCoreData2.ac();
        MessagePartCoreData messagePartCoreDataH = messageCoreData2.H();
        messagePartCoreDataH.getClass();
        athh athhVarZ = messagePartCoreDataH.z();
        cctn cctnVar = new cctn(this, messageCoreData2, null);
        cctmVar2.a = null;
        cctmVar2.f = null;
        cctmVar2.b = null;
        cctmVar2.g = null;
        cctmVar2.e = 2;
        Object objA = ccapVar.a(ccepVar, (ccpl) obj, basdVarF, basdVarE, aubxVar, asrgVar2, eygaVarAc, athhVarZ, cctnVar, cctmVar2);
        return objA == fcylVar ? fcylVar : objA;
    }
}
