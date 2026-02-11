package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cllp {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/satelliteapi/outgoing/SatelliteApiSender");
    public final fdjx b;
    public final fcsu c;
    private final fcyh d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cllp(fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fdjxVar;
        this.d = fcyhVar;
        this.e = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(alqm alqmVar, MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        cllk cllkVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof cllk) {
            cllkVar = (cllk) fcxyVar;
            int i = cllkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cllkVar.c = i - Integer.MIN_VALUE;
            } else {
                cllkVar = new cllk(this, fcxyVar);
            }
        }
        Object obj = cllkVar.a;
        Object obj2 = fcyl.a;
        int i2 = cllkVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("SatelliteApiSender.sendDatagram");
            try {
                cllkVar.d = eieuVarH;
                cllkVar.c = 1;
                Object objB = b(alqmVar, messageCoreData, cllkVar);
                if (objB == obj2) {
                    return obj2;
                }
                obj = objB;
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
            eieuVar = cllkVar.d;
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
        chvf chvfVar = (chvf) obj;
        fczl.a(eieuVar, null);
        return chvfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v46, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r14v48, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(alqm alqmVar, MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        cllm cllmVar;
        Object objA;
        MessageCoreData messageCoreData2;
        MessageCoreData messageCoreData3;
        MessageCoreData messageCoreData4;
        Throwable thC;
        if (fcxyVar instanceof cllm) {
            cllmVar = (cllm) fcxyVar;
            int i = cllmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cllmVar.d = i - Integer.MIN_VALUE;
            } else {
                cllmVar = new cllm(this, fcxyVar);
            }
        }
        Object objD = cllmVar.b;
        Object obj = fcyl.a;
        int i2 = cllmVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.b, messageCoreData.C());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/SatelliteApiSender", "sendMessageNoTracing", 77, "SatelliteApiSender.kt")).q("Attempting to send satellite message");
            alqmVar.getClass();
            messageCoreData.getClass();
            try {
            } catch (IllegalArgumentException e) {
                objA = fctl.a(e);
            }
            if (!alqmVar.B()) {
                throw new IllegalArgumentException("Only satellite recipients supported");
            }
            if (!messageCoreData.da()) {
                throw new IllegalArgumentException("Only message with protocol satellite supported");
            }
            int i3 = 3;
            if (messageCoreData.cC()) {
                MessagePartCoreData messagePartCoreData = (MessagePartCoreData) fcva.Y(messageCoreData.M());
                if (messagePartCoreData == null) {
                    throw new IllegalArgumentException("Message should only have a single part");
                }
                String strAb = messagePartCoreData.ab();
                if (strAb == null) {
                    throw new IllegalArgumentException("Part content must not be null");
                }
                clof clofVar = (clof) clog.a.createBuilder();
                clofVar.getClass();
                clmu clmuVar = clhr.a(strAb).c;
                if (clmuVar == null) {
                    clmuVar = clmu.a;
                }
                clmuVar.getClass();
                clofVar.copyOnWrite();
                clog clogVar = (clog) clofVar.instance;
                clogVar.c = clmuVar;
                clogVar.b = 3;
                objA = cloh.a(clofVar);
            } else {
                if (messageCoreData.cl()) {
                    throw new IllegalArgumentException("Attachments cannot be sent over satellite link");
                }
                String strAs = messageCoreData.as();
                if (strAs == null || strAs.length() == 0) {
                    throw new IllegalArgumentException("Text missing in satellite message");
                }
                clof clofVar2 = (clof) clog.a.createBuilder();
                clofVar2.getClass();
                clml clmlVar = (clml) clmm.a.createBuilder();
                clmlVar.getClass();
                clmn.c(strAs, clmlVar);
                clnx clnxVar = (clnx) clnz.a.createBuilder();
                clnxVar.getClass();
                String strO = alqmVar.o();
                if (fdbq.f(strO, "EMERGENCY+SERVICE+PROVIDER")) {
                    i3 = 4;
                } else if (!fdbq.f(strO, "EMERGENCY+SERVICE+PROVIDER+DEMO")) {
                    throw new IllegalArgumentException("Unexpected recipient destination: ".concat(strO));
                }
                cloa.b(i3, clnxVar);
                clmn.b(cloa.a(clnxVar), clmlVar);
                clmm clmmVarA = clmn.a(clmlVar);
                clofVar2.copyOnWrite();
                clog clogVar2 = (clog) clofVar2.instance;
                clogVar2.c = clmmVarA;
                clogVar2.b = 2;
                objA = cloh.a(clofVar2);
            }
            if (fctk.d(objA)) {
                clhc clhcVar = (clhc) this.e.b();
                cllmVar.a = messageCoreData;
                cllmVar.d = 1;
                objD = clhcVar.d((clog) objA, cllmVar);
                if (objD != obj) {
                    messageCoreData3 = messageCoreData;
                }
                return obj;
            }
            messageCoreData2 = messageCoreData;
            if (fctk.d(objA)) {
                cllmVar.a = messageCoreData2;
                cllmVar.d = 2;
                objD = c(messageCoreData2, (cloj) objA, cllmVar);
                if (objD != obj) {
                    messageCoreData4 = messageCoreData2;
                    messageCoreData2 = messageCoreData4;
                    objA = (chvf) objD;
                }
                return obj;
            }
            thC = fctk.c(objA);
            if (thC != null) {
            }
            chvf chvfVar = (chvf) objA;
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2;
            ekrdVar2.X(cqnc.b, messageCoreData2.C());
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/SatelliteApiSender", "sendMessageNoTracing", 89, "SatelliteApiSender.kt")).r("Call to transport layer for sending satellite message completed {status: %s}", chvfVar.c());
            return chvfVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = cllmVar.a;
            fctl.b(objD);
            messageCoreData4 = obj2;
            messageCoreData2 = messageCoreData4;
            objA = (chvf) objD;
            thC = fctk.c(objA);
            if (thC != null) {
                messageCoreData2.getClass();
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSatellite");
                ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ).g(thC);
                ekrdVar3.X(cqnc.b, messageCoreData2.C());
                ekrdVar3.X(cqnc.ac, messageCoreData2.B());
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/SatelliteApiSender$Companion", "toMessageStatusPlusUri", 161, "SatelliteApiSender.kt")).q("Failed to send satellite message");
                objA = chvf.j(5, 0).a();
            }
            chvf chvfVar2 = (chvf) objA;
            ekrw ekrwVarH22 = a.h();
            ekrwVarH22.X(eksq.a, "BugleSatellite");
            ekrd ekrdVar22 = (ekrd) ekrwVarH22;
            ekrdVar22.X(cqnc.b, messageCoreData2.C());
            ((ekrd) ekrdVar22.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/SatelliteApiSender", "sendMessageNoTracing", 89, "SatelliteApiSender.kt")).r("Call to transport layer for sending satellite message completed {status: %s}", chvfVar2.c());
            return chvfVar2;
        }
        Object obj3 = cllmVar.a;
        fctl.b(objD);
        messageCoreData3 = obj3;
        messageCoreData2 = messageCoreData3;
        objA = (cloj) objD;
        if (fctk.d(objA)) {
        }
        thC = fctk.c(objA);
        if (thC != null) {
        }
        chvf chvfVar22 = (chvf) objA;
        ekrw ekrwVarH222 = a.h();
        ekrwVarH222.X(eksq.a, "BugleSatellite");
        ekrd ekrdVar222 = (ekrd) ekrwVarH222;
        ekrdVar222.X(cqnc.b, messageCoreData2.C());
        ((ekrd) ekrdVar222.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/SatelliteApiSender", "sendMessageNoTracing", 89, "SatelliteApiSender.kt")).r("Call to transport layer for sending satellite message completed {status: %s}", chvfVar22.c());
        return chvfVar22;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageCoreData messageCoreData, cloj clojVar, fcxy fcxyVar) throws Throwable {
        clln cllnVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof clln) {
            cllnVar = (clln) fcxyVar;
            int i = cllnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cllnVar.c = i - Integer.MIN_VALUE;
            } else {
                cllnVar = new clln(this, fcxyVar);
            }
        }
        Object obj = cllnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cllnVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            clmj clmjVar = clojVar.d;
            if (clmjVar == null) {
                clmjVar = clmj.a;
            }
            baro baroVar = new baro(clmjVar.c);
            cloq cloqVar = clojVar.c;
            if (cloqVar == null) {
                cloqVar = cloq.a;
            }
            clop clopVarB = clop.b(cloqVar.c);
            if (clopVarB == null) {
                clopVarB = clop.UNRECOGNIZED;
            }
            if (clopVarB != clop.SUCCESS) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSatellite");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.b, messageCoreData.C());
                ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/SatelliteApiSender", "updateDatagramId", 106, "SatelliteApiSender.kt");
                cloq cloqVar2 = clojVar.c;
                if (cloqVar2 == null) {
                    cloqVar2 = cloq.a;
                }
                clop clopVarB2 = clop.b(cloqVar2.c);
                if (clopVarB2 == null) {
                    clopVarB2 = clop.UNRECOGNIZED;
                }
                ekrdVar2.t("Failure returned by outgoing satellite API: %s", clopVarB2.name());
                return chvf.j(5, 0).a();
            }
            clmj clmjVar2 = clojVar.d;
            if (clmjVar2 == null) {
                clmjVar2 = clmj.a;
            }
            String str = clmjVar2.c;
            if (str == null || str.length() == 0) {
                ekrw ekrwVarJ2 = a.j();
                ekrwVarJ2.X(eksq.a, "BugleSatellite");
                ekrd ekrdVar3 = (ekrd) ekrwVarJ2;
                ekrdVar3.X(cqnc.b, messageCoreData.C());
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/satelliteapi/outgoing/SatelliteApiSender", "updateDatagramId", 120, "SatelliteApiSender.kt")).q("Unexpected empty datagram id in the send datagram response");
                return chvf.j(5, 0).a();
            }
            eieu eieuVarH = eiiy.h("SatelliteApiSender.updateDatagramId");
            try {
                fcyh fcyhVarA = eicg.a(this.d);
                cllo clloVar = new cllo(null, this, messageCoreData, baroVar);
                cllnVar.d = eieuVarH;
                cllnVar.c = 1;
                Object objA = fdin.a(fcyhVarA, clloVar, cllnVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                eieuVar = eieuVarH;
                obj = objA;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                th = th;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cllnVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        chvf chvfVar = (chvf) obj;
        fczl.a(eieuVar, null);
        chvfVar.getClass();
        return chvfVar;
    }
}
