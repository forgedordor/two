package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.android.rcs.client.messaging.data.FileInformation;
import com.google.android.rcs.client.messaging.data.FileTransferInformation;
import j$.time.Duration;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwkv implements atnb {
    private final arac a;
    private final efob b;
    private final bwdz c;
    private final atam d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwkv(arac aracVar, efob efobVar, bwdz bwdzVar) {
        aracVar.getClass();
        efobVar.getClass();
        this.a = aracVar;
        this.b = efobVar;
        this.c = bwdzVar;
        this.d = new atam();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atnb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, aucl auclVar, asrg asrgVar, fcxy fcxyVar) throws Throwable {
        bwks bwksVar;
        efoe efoeVar;
        if (fcxyVar instanceof bwks) {
            bwksVar = (bwks) fcxyVar;
            int i = bwksVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwksVar.d = i - Integer.MIN_VALUE;
            } else {
                bwksVar = new bwks(this, fcxyVar);
            }
        }
        Object obj = bwksVar.b;
        Object obj2 = fcyl.a;
        int i2 = bwksVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            if (!messageCoreData.cB() || (messageCoreData.Q() != null && !fdbq.f(messageCoreData.Q(), cbqz.a) && !messageCoreData.Q().f())) {
                throw new IllegalStateException("Encryption protocol is not Scytale.");
            }
            if (asrgVar == null) {
                throw new IllegalStateException("Required value was null.");
            }
            efoe efoeVarB = this.b.b(FileTransferInformation.class);
            bwksVar.a = efoeVarB;
            bwksVar.d = 1;
            Object objB = b(messageCoreData, auclVar, asrgVar, bwksVar);
            if (objB == obj2) {
                return obj2;
            }
            obj = objB;
            efoeVar = efoeVarB;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = bwksVar.a;
            fctl.b(obj);
            efoeVar = obj3;
        }
        return efoeVar.b((eflb) obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageCoreData messageCoreData, aucl auclVar, asrg asrgVar, fcxy fcxyVar) throws Throwable {
        bwkt bwktVar;
        FileInformation fileInformationI;
        efho efhoVar;
        efho efhoVar2;
        if (fcxyVar instanceof bwkt) {
            bwktVar = (bwkt) fcxyVar;
            int i = bwktVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwktVar.c = i - Integer.MIN_VALUE;
            } else {
                bwktVar = new bwkt(this, fcxyVar);
            }
        }
        Object obj = bwktVar.a;
        Object obj2 = fcyl.a;
        int i2 = bwktVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            efho efhoVar3 = new efho();
            atam atamVar = this.d;
            aucj aucjVar = auclVar.c;
            if (aucjVar == null) {
                aucjVar = aucj.a;
            }
            Object objFM = atamVar.fM(aucjVar);
            objFM.getClass();
            efir efirVarC = ((FileInformation) objFM).c();
            arac aracVar = this.a;
            if (aracVar.a()) {
                aucj aucjVar2 = auclVar.c;
                if (aucjVar2 == null) {
                    aucjVar2 = aucj.a;
                }
                if (!fdbq.f(aucjVar2.c, "encrypted_file")) {
                    aucj aucjVar3 = auclVar.c;
                    if (aucjVar3 == null) {
                        aucjVar3 = aucj.a;
                    }
                    throw new IllegalStateException("Unexpected file name while serializing. Expected: encrypted_file, actual: " + aucjVar3.c + ".");
                }
                aucj aucjVar4 = auclVar.c;
                if (aucjVar4 == null) {
                    aucjVar4 = aucj.a;
                }
                aubx aubxVar = aucjVar4.e;
                if (aubxVar == null) {
                    aubxVar = aubx.a;
                }
                aubxVar.getClass();
                ContentType contentTypeD = auby.d(aubxVar);
                ContentType contentType = bvug.a;
                if (!contentTypeD.equals(contentType)) {
                    aucj aucjVar5 = auclVar.c;
                    if (aucjVar5 == null) {
                        aucjVar5 = aucj.a;
                    }
                    aubx aubxVar2 = aucjVar5.e;
                    if (aubxVar2 == null) {
                        aubxVar2 = aubx.a;
                    }
                    aubxVar2.getClass();
                    throw new IllegalStateException("Unexpected content type while serializing. Expected: " + contentType + ", actual: " + auby.j(aubxVar2) + ".");
                }
            } else {
                efirVarC.e("encrypted_file");
                efirVarC.c(bvug.a);
            }
            MessagePartCoreData messagePartCoreDataH = messageCoreData.H();
            messagePartCoreDataH.getClass();
            if (messagePartCoreDataH.aY()) {
                MessagePartCoreData messagePartCoreDataH2 = messageCoreData.H();
                messagePartCoreDataH2.getClass();
                efirVarC.b(Duration.ofMillis(messagePartCoreDataH2.k()));
            }
            efhoVar3.c(efirVarC.i());
            if ((auclVar.b & 2) != 0) {
                aucj aucjVar6 = auclVar.d;
                if (aucjVar6 == null) {
                    aucjVar6 = aucj.a;
                }
                Object objFM2 = atamVar.fM(aucjVar6);
                objFM2.getClass();
                efir efirVarC2 = ((FileInformation) objFM2).c();
                if (aracVar.a()) {
                    aucj aucjVar7 = auclVar.d;
                    if (aucjVar7 == null) {
                        aucjVar7 = aucj.a;
                    }
                    aubx aubxVar3 = aucjVar7.e;
                    if (aubxVar3 == null) {
                        aubxVar3 = aubx.a;
                    }
                    aubxVar3.getClass();
                    ContentType contentTypeD2 = auby.d(aubxVar3);
                    ContentType contentType2 = bvug.a;
                    if (!contentTypeD2.equals(contentType2)) {
                        aucj aucjVar8 = auclVar.d;
                        if (aucjVar8 == null) {
                            aucjVar8 = aucj.a;
                        }
                        aubx aubxVar4 = aucjVar8.e;
                        if (aubxVar4 == null) {
                            aubxVar4 = aubx.a;
                        }
                        aubxVar4.getClass();
                        throw new IllegalStateException("Unexpected content type while serializing. Expected: " + contentType2 + ", actual: " + auby.j(aubxVar4) + ".");
                    }
                } else {
                    efirVarC2.c(bvug.a);
                }
                fileInformationI = efirVarC2.i();
            } else {
                fileInformationI = null;
            }
            if (fileInformationI != null) {
                efhoVar3.e(fileInformationI);
            }
            bwktVar.d = efhoVar3;
            bwktVar.e = efhoVar3;
            bwktVar.c = 1;
            Object objC = c(messageCoreData, auclVar, asrgVar, bwktVar);
            if (objC == obj2) {
                return obj2;
            }
            efhoVar = efhoVar3;
            obj = objC;
            efhoVar2 = efhoVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            efhoVar2 = bwktVar.e;
            efhoVar = bwktVar.d;
            fctl.b(obj);
        }
        efhoVar2.b(((eyfr) obj).toByteString());
        return efhoVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageCoreData messageCoreData, aucl auclVar, asrg asrgVar, fcxy fcxyVar) throws Throwable {
        bwku bwkuVar;
        if (fcxyVar instanceof bwku) {
            bwkuVar = (bwku) fcxyVar;
            int i = bwkuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwkuVar.c = i - Integer.MIN_VALUE;
            } else {
                bwkuVar = new bwku(this, fcxyVar);
            }
        }
        Object objC = bwkuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwkuVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.c.a(auclVar, messageCoreData, asrgVar, Optional.empty(), Optional.empty());
            eijuVarA.getClass();
            bwkuVar.c = 1;
            objC = fdxs.c(eijuVarA, bwkuVar);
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
}
