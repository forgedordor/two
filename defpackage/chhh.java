package defpackage;

import android.os.Bundle;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.rcs.client.messaging.data.ContentType;
import j$.time.Instant;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chhh implements chgn {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportPipeline");
    public final fcsu a;
    public final fcsu b;
    private final cgxw d;
    private final auau e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final aryr k;
    private final fcyh l;
    private final atal m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chhh(cgxw cgxwVar, asrh asrhVar, auau auauVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, aryr aryrVar, fcyh fcyhVar) {
        cgxwVar.getClass();
        asrhVar.getClass();
        auauVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcyhVar.getClass();
        this.d = cgxwVar;
        this.e = auauVar;
        this.a = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.b = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
        this.k = aryrVar;
        this.l = fcyhVar;
        this.m = new atal();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chgn
    public final aubt a(Bundle bundle) {
        String string = bundle.getString("chat.extra.customDeliveryReceiptContentType");
        byte[] byteArray = bundle.getByteArray("chat.extra.customDeliveryReceipt");
        if (string == null && byteArray == null) {
            return null;
        }
        if (string == null || byteArray == null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Object objFM = this.m.fH().fM(ContentType.e(string));
        objFM.getClass();
        ekrw ekrwVarE = c.e();
        ekrwVarE.X(eksq.a, "BugleSending");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportPipeline", "getPreSerializedContentFromBundle", 258, "SendRcsReportPipeline.kt")).q("SendRcsReportPipeline: extracted custom delivery receipt from additional message details");
        aubs aubsVar = (aubs) aubt.a.createBuilder();
        aubsVar.getClass();
        aubu.c((aubx) objFM, aubsVar);
        aubu.b(evqs.x(byteArray), aubsVar);
        return aubu.a(aubsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0214 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // defpackage.chgn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageCoreData messageCoreData, aubq aubqVar, auhk auhkVar, elny elnyVar, audu auduVar, Bundle bundle, fcxy fcxyVar) throws Throwable {
        chhf chhfVar;
        aubt aubtVarA;
        eyga eygaVarAc;
        MessageCoreData messageCoreData2;
        eyga eygaVar;
        Bundle bundle2;
        aubq aubqVar2;
        audu auduVar2;
        aubt aubtVar;
        elny elnyVar2;
        auhk auhkVar2;
        cbqz cbqzVarQ;
        Bundle bundle3;
        axcm axcmVar;
        elny elnyVar3;
        auhk auhkVar3;
        aubq aubqVar3;
        MessageCoreData messageCoreData3;
        auib auibVar;
        Instant instant;
        eyga eygaVar2;
        cbqz cbqzVar;
        fcyl fcylVar;
        chhh chhhVar;
        if (fcxyVar instanceof chhf) {
            chhfVar = (chhf) fcxyVar;
            int i = chhfVar.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                chhfVar.k = i - Integer.MIN_VALUE;
            } else {
                chhfVar = new chhf(this, fcxyVar);
            }
        }
        Object obj = chhfVar.i;
        fcyl fcylVar2 = fcyl.a;
        int i2 = chhfVar.k;
        if (i2 == 0) {
            fctl.b(obj);
            if (messageCoreData.dm() == null || auhkVar != auhk.DELIVERY) {
                aubtVarA = null;
            } else {
                aubs aubsVar = (aubs) aubt.a.createBuilder();
                aubsVar.getClass();
                ejvj ejvjVarFH = this.m.fH();
                String strAn = messageCoreData.an();
                strAn.getClass();
                Object objFM = ejvjVarFH.fM(ContentType.e(strAn));
                objFM.getClass();
                aubu.c((aubx) objFM, aubsVar);
                aubu.b(evqs.x(messageCoreData.dm()), aubsVar);
                aubtVarA = aubu.a(aubsVar);
            }
            if (((eoth) ((aryg) this.k).a.b()).a("bugle.stop_adding_incoming_message_headers_to_reports")) {
                eygaVarAc = eyga.a;
                eygaVarAc.getClass();
            } else if (aubtVarA == null) {
                eygaVarAc = messageCoreData.ac();
                if (eygaVarAc == null) {
                    eygaVarAc = eyga.a;
                    eygaVarAc.getClass();
                }
            } else {
                eygaVarAc = eyga.a;
                eygaVarAc.getClass();
            }
            chhfVar.a = messageCoreData;
            chhfVar.b = aubqVar;
            chhfVar.c = auhkVar;
            chhfVar.d = elnyVar;
            chhfVar.e = auduVar;
            chhfVar.f = bundle;
            chhfVar.g = aubtVarA;
            chhfVar.h = eygaVarAc;
            chhfVar.k = 1;
            Object objD = d(messageCoreData, chhfVar);
            if (objD != fcylVar2) {
                messageCoreData2 = messageCoreData;
                eygaVar = eygaVarAc;
                bundle2 = bundle;
                aubqVar2 = aubqVar;
                auduVar2 = auduVar;
                aubtVar = aubtVarA;
                obj = objD;
                elnyVar2 = elnyVar;
                auhkVar2 = auhkVar;
            }
            return fcylVar2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return obj;
            }
            Instant instant2 = chhfVar.o;
            axcm axcmVar2 = chhfVar.n;
            aubq aubqVar4 = chhfVar.m;
            auib auibVar2 = chhfVar.l;
            chhh chhhVar2 = (chhh) chhfVar.h;
            cbqz cbqzVar2 = (cbqz) chhfVar.g;
            eyga eygaVar3 = (eyga) chhfVar.f;
            aubtVar = (aubt) chhfVar.e;
            Bundle bundle4 = (Bundle) chhfVar.d;
            elny elnyVar4 = (elny) chhfVar.c;
            auhk auhkVar4 = (auhk) chhfVar.b;
            Object obj2 = chhfVar.a;
            fctl.b(obj);
            fcylVar = fcylVar2;
            auhkVar3 = auhkVar4;
            chhhVar = chhhVar2;
            bundle3 = bundle4;
            elnyVar3 = elnyVar4;
            instant = instant2;
            aubqVar3 = aubqVar4;
            auibVar = auibVar2;
            cbqzVar = cbqzVar2;
            eygaVar2 = eygaVar3;
            axcmVar = axcmVar2;
            messageCoreData3 = obj2;
            aubt aubtVar2 = aubtVar;
            basd basdVarF = messageCoreData3.F();
            basdVarF.getClass();
            boolean zCB = messageCoreData3.cB();
            chhfVar.a = null;
            chhfVar.b = null;
            chhfVar.c = null;
            chhfVar.d = null;
            chhfVar.e = null;
            chhfVar.f = null;
            chhfVar.g = null;
            chhfVar.h = null;
            chhfVar.l = null;
            chhfVar.m = null;
            chhfVar.n = null;
            chhfVar.o = null;
            chhfVar.k = 3;
            Object objC = chhhVar.c(auibVar, aubqVar3, axcmVar, instant, (chbs) obj, eygaVar2, basdVarF, zCB, cbqzVar, aubtVar2, auhkVar3, elnyVar3, bundle3, chhfVar);
            return objC != fcylVar ? fcylVar : objC;
        }
        eygaVar = (eyga) chhfVar.h;
        aubt aubtVar3 = (aubt) chhfVar.g;
        bundle2 = (Bundle) chhfVar.f;
        auduVar2 = (audu) chhfVar.e;
        elnyVar2 = (elny) chhfVar.d;
        auhkVar2 = (auhk) chhfVar.c;
        aubqVar2 = (aubq) chhfVar.b;
        Object obj3 = chhfVar.a;
        fctl.b(obj);
        aubtVar = aubtVar3;
        messageCoreData2 = obj3;
        aubq aubqVar5 = (aubq) obj;
        asrg asrgVar = auduVar2 == null ? new asrg(aubqVar5) : asrh.e(auduVar2, aubqVar5);
        if (!((aryq) this.i.b()).a() || fdbq.f(messageCoreData2.Q(), cbqz.a)) {
            cbqzVarQ = messageCoreData2.cB() ? cbqz.b : cbqz.a;
        } else {
            cbqzVarQ = messageCoreData2.Q();
            cbqzVarQ.getClass();
        }
        axcm axcmVarX = ((aryo) this.j.b()).a() ? messageCoreData2.x() : null;
        auib auibVar3 = (auib) ((atau) this.f.b()).fM(messageCoreData2.aJ());
        Instant instantOfEpochMilli = Instant.ofEpochMilli(messageCoreData2.r());
        instantOfEpochMilli.getClass();
        asrp asrpVar = (asrp) this.h.b();
        chhfVar.a = messageCoreData2;
        chhfVar.b = auhkVar2;
        chhfVar.c = elnyVar2;
        chhfVar.d = bundle2;
        chhfVar.e = aubtVar;
        chhfVar.f = eygaVar;
        chhfVar.g = cbqzVarQ;
        chhfVar.h = this;
        chhfVar.l = auibVar3;
        chhfVar.m = aubqVar2;
        chhfVar.n = axcmVarX;
        chhfVar.o = instantOfEpochMilli;
        chhfVar.k = 2;
        Object objA = asrpVar.a(asrgVar, chhfVar);
        if (objA != fcylVar2) {
            bundle3 = bundle2;
            axcmVar = axcmVarX;
            elnyVar3 = elnyVar2;
            auhkVar3 = auhkVar2;
            aubqVar3 = aubqVar2;
            messageCoreData3 = messageCoreData2;
            auibVar = auibVar3;
            instant = instantOfEpochMilli;
            eygaVar2 = eygaVar;
            cbqzVar = cbqzVarQ;
            obj = objA;
            fcylVar = fcylVar2;
            chhhVar = this;
            aubt aubtVar22 = aubtVar;
            basd basdVarF2 = messageCoreData3.F();
            basdVarF2.getClass();
            boolean zCB2 = messageCoreData3.cB();
            chhfVar.a = null;
            chhfVar.b = null;
            chhfVar.c = null;
            chhfVar.d = null;
            chhfVar.e = null;
            chhfVar.f = null;
            chhfVar.g = null;
            chhfVar.h = null;
            chhfVar.l = null;
            chhfVar.m = null;
            chhfVar.n = null;
            chhfVar.o = null;
            chhfVar.k = 3;
            Object objC2 = chhhVar.c(auibVar, aubqVar3, axcmVar, instant, (chbs) obj, eygaVar2, basdVarF2, zCB2, cbqzVar, aubtVar22, auhkVar3, elnyVar3, bundle3, chhfVar);
            if (objC2 != fcylVar) {
            }
        }
        return fcylVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chgn
    public final Object c(auib auibVar, aubq aubqVar, axcm axcmVar, Instant instant, chbs chbsVar, eyga eygaVar, basd basdVar, boolean z, cbqz cbqzVar, aubt aubtVar, auhk auhkVar, elny elnyVar, Bundle bundle, fcxy fcxyVar) {
        auib auibVar2;
        String str = auibVar != null ? auibVar.c : null;
        if (str == null || str.length() == 0) {
            Object objB = this.f.b();
            objB.getClass();
            fhaz fhazVarA = cqdr.a();
            fhazVarA.getClass();
            auibVar2 = (auib) ejvk.a((ejvj) objB, fhazVarA);
        } else {
            auibVar2 = auibVar;
        }
        if (((aryo) this.j.b()).a()) {
            if (axcmVar == null) {
                throw new IllegalStateException("Required value was null.");
            }
        } else if (aubqVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return e(new chgt(auibVar2, aubqVar, axcmVar, instant, chbsVar, eygaVar, basdVar, auhkVar, this.e.a(), z, cbqzVar, aubtVar, elnyVar, bundle, null, null), auibVar, basdVar, auhkVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        chhd chhdVar;
        Optional optionalE;
        if (fcxyVar instanceof chhd) {
            chhdVar = (chhd) fcxyVar;
            int i = chhdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chhdVar.c = i - Integer.MIN_VALUE;
            } else {
                chhdVar = new chhd(this, fcxyVar);
            }
        }
        Object objA = chhdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chhdVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            alqm alqmVar = (alqm) fdct.b(messageCoreData.ah());
            if (alqmVar != null && (optionalE = alqmVar.e()) != null && optionalE.isPresent()) {
                return alqmVar.e().get();
            }
            String strAB = messageCoreData.aB();
            fcyh fcyhVar = this.l;
            chhe chheVar = new chhe(this, strAB, null);
            chhdVar.c = 1;
            objA = eicj.a(fcyhVar, chheVar, chhdVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(chgt chgtVar, auib auibVar, basd basdVar, auhk auhkVar, fcxy fcxyVar) throws Throwable {
        chhg chhgVar;
        if (fcxyVar instanceof chhg) {
            chhgVar = (chhg) fcxyVar;
            int i = chhgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chhgVar.c = i - Integer.MIN_VALUE;
            } else {
                chhgVar = new chhg(this, fcxyVar);
            }
        }
        Object objC = chhgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chhgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ekrw ekrwVarH = c.h();
            ekrwVarH.X(eksq.a, "BugleSending");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.f, basdVar);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportPipeline", "sendReport", 205, "SendRcsReportPipeline.kt")).D("Generated new RCS Message ID %s for outgoing %s report", chgtVar.i.f(), auhkVar.name());
            chgz chgzVar = new chgz(chgtVar);
            cgxw cgxwVar = this.d;
            cgxy cgxyVar = cgxy.d;
            chhgVar.d = auibVar;
            chhgVar.e = basdVar;
            chhgVar.f = auhkVar;
            chhgVar.c = 1;
            objC = cgxwVar.c(cgxyVar, chgzVar, chhgVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            auhkVar = chhgVar.f;
            basdVar = chhgVar.e;
            auibVar = chhgVar.d;
            fctl.b(objC);
        }
        chhb chhbVar = (chhb) objC;
        ekrg ekrgVar = c;
        ekrw ekrwVarG = ekrgVar.g();
        ekrz ekrzVar = eksq.a;
        ekrwVarG.X(ekrzVar, "BugleSending");
        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportPipeline", "sendReport", 212, "SendRcsReportPipeline.kt")).t("SendRcsReportPipeline returned %s", chhbVar);
        if (chhbVar instanceof chgz) {
            chgt chgtVar2 = ((chgz) chhbVar).a;
            chwo chwoVar = chgtVar2.o;
            if (chwoVar != null) {
                return chwoVar;
            }
            throw new IllegalStateException("SendRcsReportPipeline of " + auhkVar + " IMDN did not return resultAndDiagnostics. result was " + chgtVar2.n);
        }
        if (!(chhbVar instanceof chha)) {
            throw new fctg();
        }
        chha chhaVar = (chha) chhbVar;
        chgt chgtVar3 = chhaVar.a;
        chwo chwoVar2 = chgtVar3.o;
        if (chwoVar2 == null) {
            throw new IllegalStateException("SendRcsReportPipeline of " + auhkVar + " IMDN did not return resultAndDiagnostics. result was " + chgtVar3.n);
        }
        ekrw ekrwVarJ = ekrgVar.j();
        ekrwVarJ.X(ekrzVar, "BugleSending");
        ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ).g(chhaVar.b);
        ekrdVar2.X(cqnc.f, basdVar);
        ekrdVar2.X(cqnc.j, ((atau) this.f.b()).fH().fM(auibVar));
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportPipeline", "sendReport", 229, "SendRcsReportPipeline.kt")).D("Failed to send %s IMDN. Result=%s", auhkVar, chgtVar3.n);
        return chwoVar2;
    }
}
