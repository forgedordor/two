package defpackage;

import android.os.Bundle;
import com.google.android.ims.rcsservice.chatsession.message.ChatMessage;
import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.android.rcs.client.messaging.data.MessageReceipt;
import j$.time.Instant;
import java.util.Objects;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccsz {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsReportSender");
    private static final elny c = elny.INCOMING_RCS_MESSAGE_PROCESSOR;
    public final fcsu a;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final arph m;
    private final fctc n;
    private final atal o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccsz(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, arph arphVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        arphVar.getClass();
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
        this.k = fcsuVar8;
        this.l = fcsuVar9;
        this.a = fcsuVar10;
        this.m = arphVar;
        this.n = fctd.a(new fdae() { // from class: ccsw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return new efnk((dflp) this.a.a.b());
            }
        });
        this.o = new atal();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aufh aufhVar, ChatMessage chatMessage, eyga eygaVar, fcxy fcxyVar) throws Throwable {
        ccsx ccsxVar;
        asrg asrgVar;
        eyga eygaVar2;
        Object objE;
        Object obj;
        axcm axcmVarA;
        axcm axcmVar;
        eyga eygaVar3;
        aubq aubqVar;
        evvp evvpVar;
        aufh aufhVar2 = aufhVar;
        if (fcxyVar instanceof ccsx) {
            ccsxVar = (ccsx) fcxyVar;
            int i = ccsxVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccsxVar.e = i - Integer.MIN_VALUE;
            } else {
                ccsxVar = new ccsx(this, fcxyVar);
            }
        }
        Object objA = ccsxVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = ccsxVar.e;
        if (i2 == 0) {
            fctl.b(objA);
            aubq aubqVar2 = aufhVar2.f;
            if (aubqVar2 == null) {
                aubqVar2 = aubq.a;
            }
            aubp aubpVarB = aubp.b(aubqVar2.c);
            if (aubpVarB == null) {
                aubpVarB = aubp.UNKNOWN_TYPE;
            }
            aubp aubpVar = aubp.GROUP;
            aubq aubqVar3 = aufhVar2.d;
            if (aubqVar3 == null) {
                aubqVar3 = aubq.a;
            }
            aubqVar3.getClass();
            if (aubpVarB == aubpVar) {
                String str = aufhVar2.k;
                str.getClass();
                aubq aubqVar4 = aufhVar2.f;
                if (aubqVar4 == null) {
                    aubqVar4 = aubq.a;
                }
                String str2 = aubqVar4.d;
                str2.getClass();
                audu auduVarA = ((asra) this.i.b()).a(str, str2);
                asrgVar = asrh.e(auduVarA, aubqVar3);
            } else {
                asrgVar = new asrg(aubqVar3);
            }
            if (!this.m.a()) {
                awxo awxoVar = (awxo) this.l.b();
                aubq aubqVar5 = aufhVar2.h;
                if (aubqVar5 == null) {
                    aubqVar5 = aubq.a;
                }
                aubqVar5.getClass();
                ccsxVar.f = aufhVar2;
                ccsxVar.a = chatMessage;
                eygaVar2 = eygaVar;
                ccsxVar.g = eygaVar2;
                ccsxVar.b = asrgVar;
                ccsxVar.e = 1;
                objE = awxoVar.e(aubqVar5, ccsxVar);
                if (objE != fcylVar) {
                    obj = chatMessage;
                }
                return fcylVar;
            }
            axfx axfxVar = aufhVar2.i;
            if (axfxVar == null) {
                axfxVar = axfx.a;
            }
            axfxVar.getClass();
            axcmVarA = awzn.a(axfxVar);
            obj = chatMessage;
            eygaVar2 = eygaVar;
            asrp asrpVar = (asrp) this.g.b();
            ccsxVar.f = aufhVar2;
            ccsxVar.a = obj;
            ccsxVar.g = eygaVar2;
            ccsxVar.b = axcmVarA;
            ccsxVar.e = 2;
            objA = asrpVar.a(asrgVar, ccsxVar);
            if (objA != fcylVar) {
                axcmVar = axcmVarA;
                eygaVar3 = eygaVar2;
                chbs chbsVar = (chbs) objA;
                chgo chgoVar = (chgo) this.d.b();
                Object objB = this.f.b();
                objB.getClass();
                fhaz fhazVarA = cqdr.a();
                fhazVarA.getClass();
                auib auibVar = (auib) ejvk.a((ejvj) objB, fhazVarA);
                aubqVar = aufhVar2.h;
                if (aubqVar == null) {
                }
                evvpVar = aufhVar2.n;
                if (evvpVar == null) {
                }
                Instant instantOfEpochMilli = Instant.ofEpochMilli(evxc.a(evvpVar));
                instantOfEpochMilli.getClass();
                basd basdVarA = basd.a(aufhVar2.j);
                cbqz cbqzVar = cbqz.c;
                aubs aubsVar = (aubs) aubt.a.createBuilder();
                aubsVar.getClass();
                Object objFM = this.o.fH().fM(ContentType.e(auby.j(cche.e)));
                objFM.getClass();
                aubu.c((aubx) objFM, aubsVar);
                aubu.b(evqs.x(((ChatMessage) obj).getContent()), aubsVar);
                aubt aubtVarA = aubu.a(aubsVar);
                auhk auhkVar = auhk.DELIVERY_FAILED;
                elny elnyVar = elny.INCOMING;
                Bundle bundle = new Bundle();
                ccsxVar.f = null;
                ccsxVar.a = null;
                ccsxVar.g = null;
                ccsxVar.b = null;
                ccsxVar.e = 3;
                Object objC = chgoVar.c(auibVar, aubqVar, axcmVar, instantOfEpochMilli, chbsVar, eygaVar3, basdVarA, true, cbqzVar, aubtVarA, auhkVar, elnyVar, bundle, ccsxVar);
                if (objC != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return objA;
            }
            axcm axcmVar2 = (axcm) ccsxVar.b;
            eyga eygaVar4 = ccsxVar.g;
            Object obj2 = ccsxVar.a;
            aufh aufhVar3 = ccsxVar.f;
            fctl.b(objA);
            axcmVar = axcmVar2;
            aufhVar2 = aufhVar3;
            obj = obj2;
            eygaVar3 = eygaVar4;
            chbs chbsVar2 = (chbs) objA;
            chgo chgoVar2 = (chgo) this.d.b();
            Object objB2 = this.f.b();
            objB2.getClass();
            fhaz fhazVarA2 = cqdr.a();
            fhazVarA2.getClass();
            auib auibVar2 = (auib) ejvk.a((ejvj) objB2, fhazVarA2);
            aubqVar = aufhVar2.h;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            evvpVar = aufhVar2.n;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            Instant instantOfEpochMilli2 = Instant.ofEpochMilli(evxc.a(evvpVar));
            instantOfEpochMilli2.getClass();
            basd basdVarA2 = basd.a(aufhVar2.j);
            cbqz cbqzVar2 = cbqz.c;
            aubs aubsVar2 = (aubs) aubt.a.createBuilder();
            aubsVar2.getClass();
            Object objFM2 = this.o.fH().fM(ContentType.e(auby.j(cche.e)));
            objFM2.getClass();
            aubu.c((aubx) objFM2, aubsVar2);
            aubu.b(evqs.x(((ChatMessage) obj).getContent()), aubsVar2);
            aubt aubtVarA2 = aubu.a(aubsVar2);
            auhk auhkVar2 = auhk.DELIVERY_FAILED;
            elny elnyVar2 = elny.INCOMING;
            Bundle bundle2 = new Bundle();
            ccsxVar.f = null;
            ccsxVar.a = null;
            ccsxVar.g = null;
            ccsxVar.b = null;
            ccsxVar.e = 3;
            Object objC2 = chgoVar2.c(auibVar2, aubqVar, axcmVar, instantOfEpochMilli2, chbsVar2, eygaVar3, basdVarA2, true, cbqzVar2, aubtVarA2, auhkVar2, elnyVar2, bundle2, ccsxVar);
            return objC2 != fcylVar ? fcylVar : objC2;
        }
        asrg asrgVar2 = (asrg) ccsxVar.b;
        eyga eygaVar5 = ccsxVar.g;
        obj = ccsxVar.a;
        aufh aufhVar4 = ccsxVar.f;
        fctl.b(objA);
        eygaVar2 = eygaVar5;
        objE = objA;
        asrgVar = asrgVar2;
        aufhVar2 = aufhVar4;
        axcmVarA = ((awxn) objE).b();
        asrp asrpVar2 = (asrp) this.g.b();
        ccsxVar.f = aufhVar2;
        ccsxVar.a = obj;
        ccsxVar.g = eygaVar2;
        ccsxVar.b = axcmVarA;
        ccsxVar.e = 2;
        objA = asrpVar2.a(asrgVar, ccsxVar);
        if (objA != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02db A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0103 A[Catch: efoc -> 0x02dc, TryCatch #0 {efoc -> 0x02dc, blocks: (B:19:0x0078, B:21:0x0090, B:22:0x0092, B:26:0x00b6, B:52:0x0103, B:64:0x0144, B:65:0x0147, B:55:0x012c, B:31:0x00c0, B:34:0x00c8, B:44:0x00da, B:49:0x00e8, B:45:0x00dd, B:46:0x00e0, B:47:0x00e3, B:48:0x00e6, B:50:0x00ec, B:51:0x0102), top: B:117:0x0078 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cbwd cbwdVar, epua epuaVar, int i, fcxy fcxyVar) throws Throwable {
        ccsy ccsyVar;
        int i2;
        Object objA;
        basd basdVar;
        String str;
        cbwd cbwdVar2 = cbwdVar;
        if (fcxyVar instanceof ccsy) {
            ccsyVar = (ccsy) fcxyVar;
            int i3 = ccsyVar.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ccsyVar.c = i3 - Integer.MIN_VALUE;
            } else {
                ccsyVar = new ccsy(this, fcxyVar);
            }
        }
        Object obj = ccsyVar.a;
        Object obj2 = fcyl.a;
        int i4 = ccsyVar.c;
        if (i4 == 0) {
            fctl.b(obj);
            ekrg ekrgVar = b;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "BugleE2eeMls");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsReportSender", "sentOutFtd", 85, "MlsRcsReportSender.kt")).t("A negative delivery receipt needs to be sent: %s", cbwdVar2.e);
            aufh aufhVar = cbwdVar2.c == 2 ? (aufh) cbwdVar2.d : aufh.b;
            aufhVar.getClass();
            basd basdVarA = basd.a(aufhVar.j);
            try {
                efia efiaVar = new efia();
                efiaVar.i(aufhVar.j);
                efiaVar.l(efkk.DELIVERY);
                efiaVar.j("failed");
                evvp evvpVar = aufhVar.n;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                evvpVar.getClass();
                efiaVar.k(Instant.ofEpochMilli(evxd.d(evvpVar).toEpochMilli()));
                efiaVar.a = new dflp() { // from class: ccsv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dflp
                    public final boolean a() {
                        return true;
                    }
                };
                int i5 = epuaVar.c;
                int iB = eptr.b(i5);
                if (iB != 0 && iB == 2) {
                    ekrw ekrwVarJ = ekrgVar.j();
                    ekrwVarJ.X(ekrzVar, "BugleE2eeMls");
                    ekrd ekrdVar = (ekrd) ekrwVarJ;
                    ekrdVar.X(cqnc.f, basd.a(aufhVar.j));
                    ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsReportSender", "createNegativeDeliveryReceipt", 141, "MlsRcsReportSender.kt");
                    int iB2 = eptr.b(epuaVar.c);
                    if (iB2 != 0) {
                        switch (iB2) {
                            case 2:
                                str = "CLIENT_FAILURE_UNSET";
                                break;
                            case 3:
                                str = "CLIENT_FAILURE_MESSAGE_FROM_NON_MEMBER";
                                break;
                            case 4:
                                str = "CLIENT_FAILURE_INVALID_CREDENTIAL";
                                break;
                            case 5:
                                str = "CLIENT_FAILURE_INVALID_COMMIT";
                                break;
                            case 6:
                                str = "CLIENT_FAILURE_FAILURE_TO_DECRYPT";
                                break;
                            case 7:
                                str = "CLIENT_FAILURE_COMMIT_IN_PRIVATE_MESSAGE";
                                break;
                        }
                        ekrdVar2.t("Received a FTD with an invalid client failure reason: %s", str);
                        MessageReceipt messageReceiptM = efiaVar.m();
                        String string = UUID.randomUUID().toString();
                        string.getClass();
                        ChatMessage chatMessage = new ChatMessage(ChatMessage.Type.MESSAGE_RECEIPT, ((efmy) ((efnk) this.n.a()).b(messageReceiptM)).a.I(), string);
                        evqs evqsVar = epuaVar.b;
                        evqsVar.getClass();
                        String strA = cccu.a(evqsVar);
                        civc civcVarA = civc.a();
                        civa civaVar = civa.MLS_NAMESPACE;
                        civcVarA.e(civaVar, "MLS-Derived-Content-Signature", strA);
                        civcVarA.e(civaVar, "Era-ID", String.valueOf(i));
                        eyga eygaVarC = civcVarA.c();
                        eygaVarC.getClass();
                        ((ajhd) this.j.b()).u(basdVarA, null, 3, ((asrf) this.k.b()).a(), c);
                        ccsyVar.d = cbwdVar2;
                        ccsyVar.e = basdVarA;
                        i2 = 1;
                        ccsyVar.c = 1;
                        objA = a(aufhVar, chatMessage, eygaVarC, ccsyVar);
                        if (objA == obj2) {
                            return obj2;
                        }
                        basdVar = basdVarA;
                        obj = objA;
                    }
                    str = "UNRECOGNIZED";
                    ekrdVar2.t("Received a FTD with an invalid client failure reason: %s", str);
                    MessageReceipt messageReceiptM2 = efiaVar.m();
                    String string2 = UUID.randomUUID().toString();
                    string2.getClass();
                    ChatMessage chatMessage2 = new ChatMessage(ChatMessage.Type.MESSAGE_RECEIPT, ((efmy) ((efnk) this.n.a()).b(messageReceiptM2)).a.I(), string2);
                    evqs evqsVar2 = epuaVar.b;
                    evqsVar2.getClass();
                    String strA2 = cccu.a(evqsVar2);
                    civc civcVarA2 = civc.a();
                    civa civaVar2 = civa.MLS_NAMESPACE;
                    civcVarA2.e(civaVar2, "MLS-Derived-Content-Signature", strA2);
                    civcVarA2.e(civaVar2, "Era-ID", String.valueOf(i));
                    eyga eygaVarC2 = civcVarA2.c();
                    eygaVarC2.getClass();
                    ((ajhd) this.j.b()).u(basdVarA, null, 3, ((asrf) this.k.b()).a(), c);
                    ccsyVar.d = cbwdVar2;
                    ccsyVar.e = basdVarA;
                    i2 = 1;
                    ccsyVar.c = 1;
                    objA = a(aufhVar, chatMessage2, eygaVarC2, ccsyVar);
                    if (objA == obj2) {
                    }
                } else {
                    int iB3 = eptr.b(i5);
                    if (iB3 != 0 && iB3 != 1) {
                        int iB4 = eptr.b(i5);
                        if (iB4 == 0) {
                            iB4 = 1;
                        }
                        int i6 = iB4 - 2;
                        if (i6 == -1 || i6 == 0) {
                            Objects.toString(eptr.c(iB4));
                            throw new IllegalArgumentException("Unsupported MLS client failure reason: ".concat(eptr.c(iB4)));
                        }
                        efiaVar.e(i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? efki.COMMIT_IN_PRIVATEMESSAGE : efki.FAILED_TO_DECRYPT : efki.INVALID_COMMIT : efki.INVALID_CREDENTIAL : efki.MESSAGE_FROM_NON_MEMBER);
                    }
                    MessageReceipt messageReceiptM22 = efiaVar.m();
                    String string22 = UUID.randomUUID().toString();
                    string22.getClass();
                    ChatMessage chatMessage22 = new ChatMessage(ChatMessage.Type.MESSAGE_RECEIPT, ((efmy) ((efnk) this.n.a()).b(messageReceiptM22)).a.I(), string22);
                    evqs evqsVar22 = epuaVar.b;
                    evqsVar22.getClass();
                    String strA22 = cccu.a(evqsVar22);
                    civc civcVarA22 = civc.a();
                    civa civaVar22 = civa.MLS_NAMESPACE;
                    civcVarA22.e(civaVar22, "MLS-Derived-Content-Signature", strA22);
                    civcVarA22.e(civaVar22, "Era-ID", String.valueOf(i));
                    eyga eygaVarC22 = civcVarA22.c();
                    eygaVarC22.getClass();
                    ((ajhd) this.j.b()).u(basdVarA, null, 3, ((asrf) this.k.b()).a(), c);
                    ccsyVar.d = cbwdVar2;
                    ccsyVar.e = basdVarA;
                    i2 = 1;
                    ccsyVar.c = 1;
                    objA = a(aufhVar, chatMessage22, eygaVarC22, ccsyVar);
                    if (objA == obj2) {
                    }
                }
            } catch (efoc e) {
                ekrw ekrwVarJ2 = b.j();
                ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar3 = (ekrd) ekrwVarJ2;
                ekrdVar3.X(cqnc.f, basdVarA);
                ((ekrd) ekrdVar3.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsReportSender", "sentOutFtd", 97, "MlsRcsReportSender.kt")).q("Failed to serialize a negative delivery receipt.");
                return new ccag(cbwdVar2, ccam.e);
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            basd basdVar2 = ccsyVar.e;
            cbwdVar2 = ccsyVar.d;
            fctl.b(obj);
            basdVar = basdVar2;
            i2 = 1;
        }
        chwo chwoVar = (chwo) obj;
        basdVar.getClass();
        if (chwoVar.a) {
            ekrw ekrwVarH2 = b.h();
            ekrwVarH2.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsReportSender", "logSendRcsReportApiResult", 256, "MlsRcsReportSender.kt")).t("A negative delivery receipt has been sent: %s", cbwdVar2.e);
            return new ccag(cbwdVar2, ccam.c);
        }
        ((ajhd) this.j.b()).w(basdVar, null, 3, chwoVar.b, chwoVar.c);
        if (chwoVar.b != null) {
            ekrw ekrwVarJ3 = b.j();
            ekrwVarJ3.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar4 = (ekrd) ekrwVarJ3;
            ekrdVar4.X(cqnc.f, basdVar);
            ekrd ekrdVar5 = (ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsReportSender", "logSendRcsReportApiResult", 272, "MlsRcsReportSender.kt");
            enxw enxwVar = chwoVar.b.c;
            if (enxwVar == null) {
                enxwVar = enxw.a;
            }
            Integer numValueOf = Integer.valueOf(enxwVar.c);
            enxw enxwVar2 = chwoVar.b.c;
            if (enxwVar2 == null) {
                enxwVar2 = enxw.a;
            }
            int iA = enxo.a(enxwVar2.d);
            if (iA == 0) {
                iA = i2;
            }
            Integer numValueOf2 = Integer.valueOf(iA - 1);
            enxw enxwVar3 = chwoVar.b.c;
            if (enxwVar3 == null) {
                enxwVar3 = enxw.a;
            }
            int iA2 = enxq.a(enxwVar3.e);
            if (iA2 == 0) {
                iA2 = i2;
            }
            Integer numValueOf3 = Integer.valueOf(iA2 - 1);
            enxw enxwVar4 = chwoVar.b.c;
            if (enxwVar4 == null) {
                enxwVar4 = enxw.a;
            }
            enxi enxiVarB = enxi.b(enxwVar4.f);
            if (enxiVarB == null) {
                enxiVarB = enxi.CHAT_API_ERROR_CAUSE_UNKNOWN;
            }
            Integer numValueOf4 = Integer.valueOf(enxiVarB.D);
            enxw enxwVar5 = chwoVar.b.c;
            if (enxwVar5 == null) {
                enxwVar5 = enxw.a;
            }
            enxk enxkVarB = enxk.b(enxwVar5.g);
            if (enxkVarB == null) {
                enxkVarB = enxk.CHAT_API_UNKNOWN;
            }
            Integer numValueOf5 = Integer.valueOf(enxkVarB.f);
            enxw enxwVar6 = chwoVar.b.c;
            if (enxwVar6 == null) {
                enxwVar6 = enxw.a;
            }
            ekrdVar5.L("Failed to send report: [JibeServiceResultCode:%s, ExceptionType:%s, PointOfFailure:%s, ChatApiSenderError:%s, ChatApiStatus:%s, ChatApiReceiverError:%s]", numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, Integer.valueOf((enxg.a(enxwVar6.h) == 0 ? i2 : r0) - 1));
        } else {
            ekrw ekrwVarJ4 = b.j();
            ekrwVarJ4.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar6 = (ekrd) ekrwVarJ4;
            ekrdVar6.X(cqnc.f, basdVar);
            ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsReportSender", "logSendRcsReportApiResult", 287, "MlsRcsReportSender.kt")).q("Failed to send report: and no diagnostics");
        }
        return new ccag(cbwdVar2, ccam.e);
    }
}
