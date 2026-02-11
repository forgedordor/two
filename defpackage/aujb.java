package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aujb {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler");
    public final fcyh b;
    public final fcsu c;
    public final fcsu d;
    public final efnn e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final asrp j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aujb(fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, auau auauVar, fcsu fcsuVar5, cqdr cqdrVar, fcsu fcsuVar6, asrp asrpVar, efnn efnnVar) {
        fcyhVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        auauVar.getClass();
        fcsuVar5.getClass();
        cqdrVar.getClass();
        fcsuVar6.getClass();
        asrpVar.getClass();
        this.b = fcyhVar;
        this.c = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.d = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = asrpVar;
        this.e = efnnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final asrg a(ajts ajtsVar, ekgb ekgbVar) {
        ajtsVar.getClass();
        if (ajtsVar.c() == ajlj.ONE_ON_ONE) {
            E e = ekgbVar.get(0);
            e.getClass();
            alqm alqmVar = (alqm) e;
            if (!alqmVar.e().isPresent()) {
                return ((asrh) this.d.b()).b(alqmVar.p(true));
            }
            return new asrg((aubq) alqmVar.e().get());
        }
        String strN = ajtsVar.N();
        if (strN == null || strN.length() <= 0) {
            throw new IllegalArgumentException("RCS group id is missing.");
        }
        String strM = ajtsVar.M();
        if (strM == null || strM.length() <= 0) {
            throw new IllegalArgumentException("RCS conference uri is missing.");
        }
        if (ekgbVar.isEmpty()) {
            throw new IllegalArgumentException("No group participants provided.");
        }
        asrh asrhVar = (asrh) this.d.b();
        String strN2 = ajtsVar.N();
        strN2.getClass();
        String strM2 = ajtsVar.M();
        strM2.getClass();
        return asrhVar.d(strN2, strM2, ekgbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cbcw b(chvf chvfVar, cayy cayyVar) {
        chvfVar.getClass();
        if (chvfVar.c() == 0) {
            ((ekrd) a.e().h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler", "handleSendMessageResult", 352, "RcsProtoMessageSenderHandler.kt")).q("RCS proto message send successful.");
            return cbcw.i();
        }
        if (chvfVar.c() == -1) {
            ((ekrd) a.e().h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler", "handleSendMessageResult", 356, "RcsProtoMessageSenderHandler.kt")).q("RCS proto message send pending.");
            return cbcw.i();
        }
        ((ekrd) a.j().h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler", "handleSendMessageResult", 360, "RcsProtoMessageSenderHandler.kt")).q("RCS proto message send failed.");
        return (cayyVar == null || !cayyVar.c()) ? cbcw.k() : cbcw.m();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(BugleConversationId bugleConversationId, fcxy fcxyVar) {
        eiju eijuVarB = ((DefaultConversation) ((ajvr) this.g.b()).L(bugleConversationId, false)).f.b();
        eijuVarB.getClass();
        return fdxs.c(eijuVarB, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(BugleConversationId bugleConversationId, fcxy fcxyVar) throws Throwable {
        auiy auiyVar;
        if (fcxyVar instanceof auiy) {
            auiyVar = (auiy) fcxyVar;
            int i = auiyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                auiyVar.c = i - Integer.MIN_VALUE;
            } else {
                auiyVar = new auiy(this, fcxyVar);
            }
        }
        Object objC = auiyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = auiyVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((DefaultConversation) ((ajvr) this.g.b()).L(bugleConversationId, false)).f.b();
            eijuVarB.getClass();
            auiyVar.c = 1;
            objC = fdxs.c(eijuVarB, auiyVar);
            if (objC != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return objC;
        }
        fctl.b(objC);
        aoer aoerVarH = ((ajts) objC).h();
        chtk chtkVar = (chtk) this.f.b();
        auiyVar.c = 2;
        Object objI = chtkVar.i(aoerVarH, auiyVar);
        return objI == fcylVar ? fcylVar : objI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e(chfd chfdVar, aubq aubqVar, awjl awjlVar, aufx aufxVar, boolean z, fcxy fcxyVar) {
        return f(chfdVar, awjlVar, null, aubqVar, aufxVar, z, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(chfd chfdVar, awjl awjlVar, awpx awpxVar, aubq aubqVar, aufx aufxVar, boolean z, fcxy fcxyVar) throws Throwable {
        auiz auizVar;
        awjl awjlVar2;
        awpx awpxVar2;
        boolean z2;
        chfd chfdVar2;
        aufx aufxVar2;
        IllegalArgumentException e;
        aubq aubqVar2 = aubqVar;
        if (fcxyVar instanceof auiz) {
            auizVar = (auiz) fcxyVar;
            int i = auizVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                auizVar.d = i - Integer.MIN_VALUE;
            } else {
                auizVar = new auiz(this, fcxyVar);
            }
        }
        auiz auizVar2 = auizVar;
        Object objE = auizVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = auizVar2.d;
        if (i2 == 0) {
            fctl.b(objE);
            try {
                awxo awxoVar = (awxo) this.i.b();
                auizVar2.e = chfdVar;
                awjlVar2 = awjlVar;
                auizVar2.f = awjlVar2;
                awpxVar2 = awpxVar;
                auizVar2.g = awpxVar2;
                auizVar2.h = aubqVar2;
                auizVar2.i = aufxVar;
                z2 = z;
                auizVar2.a = z2;
                auizVar2.d = 1;
                objE = awxoVar.e(aubqVar2, auizVar2);
                if (objE != fcylVar) {
                    chfdVar2 = chfdVar;
                    aufxVar2 = aufxVar;
                }
            } catch (IllegalArgumentException e2) {
                e = e2;
                ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler", "sendWithCoreMessageSenderInner", 313, "RcsProtoMessageSenderHandler.kt")).t("RCS proto message send failed; No MyIdentity found for the chat endpoint: %s", cqcv.b(aubqVar2.d));
                return chvf.j(3, 0).a();
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objE);
                return objE;
            }
            boolean z3 = auizVar2.a;
            aufxVar2 = auizVar2.i;
            aubq aubqVar3 = auizVar2.h;
            awpx awpxVar3 = auizVar2.g;
            awjl awjlVar3 = auizVar2.f;
            chfdVar2 = auizVar2.e;
            try {
                fctl.b(objE);
                awpxVar2 = awpxVar3;
                awjlVar2 = awjlVar3;
                z2 = z3;
                aubqVar2 = aubqVar3;
            } catch (IllegalArgumentException e3) {
                e = e3;
                aubqVar2 = aubqVar3;
                ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/apps/messaging/shared/chatapi/protomessage/workhandler/RcsProtoMessageSenderHandler", "sendWithCoreMessageSenderInner", 313, "RcsProtoMessageSenderHandler.kt")).t("RCS proto message send failed; No MyIdentity found for the chat endpoint: %s", cqcv.b(aubqVar2.d));
                return chvf.j(3, 0).a();
            }
        }
        axcm axcmVarB = ((awxn) objE).b();
        cheq cheqVar = (cheq) this.h.b();
        String string = UUID.randomUUID().toString();
        string.getClass();
        chfi chfiVar = new chfi(string);
        chfo chfoVar = new chfo(z2 ? cbqz.b : cbqz.a, aufxVar2);
        fhaz fhazVarA = cqdr.a();
        fhazVarA.getClass();
        auizVar2.e = null;
        auizVar2.f = null;
        auizVar2.g = null;
        auizVar2.h = null;
        auizVar2.i = null;
        auizVar2.d = 2;
        basd basdVarA = cheqVar.a().a();
        eyfy eyfyVar = (eyfy) eyga.a.createBuilder();
        eyfyVar.getClass();
        Object objC = cheqVar.c(chfiVar, axcmVarB, awjlVar2, awpxVar2, chfdVar2, chfoVar, fhazVarA, basdVarA, eygb.b(eyfyVar), auizVar2);
        return objC == fcylVar ? fcylVar : objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(chfd chfdVar, asrg asrgVar, aubq aubqVar, aufx aufxVar, boolean z, fcxy fcxyVar) throws Throwable {
        auja aujaVar;
        if (fcxyVar instanceof auja) {
            aujaVar = (auja) fcxyVar;
            int i = aujaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aujaVar.d = i - Integer.MIN_VALUE;
            } else {
                aujaVar = new auja(this, fcxyVar);
            }
        }
        auja aujaVar2 = aujaVar;
        Object objA = aujaVar2.b;
        Object obj = fcyl.a;
        int i2 = aujaVar2.d;
        if (i2 == 0) {
            fctl.b(objA);
            asrp asrpVar = this.j;
            aujaVar2.e = chfdVar;
            aujaVar2.f = aubqVar;
            aujaVar2.g = aufxVar;
            aujaVar2.a = z;
            aujaVar2.d = 1;
            objA = asrpVar.a(asrgVar, aujaVar2);
            if (objA != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return objA;
        }
        z = aujaVar2.a;
        aufxVar = aujaVar2.g;
        aubqVar = aujaVar2.f;
        chfdVar = aujaVar2.e;
        fctl.b(objA);
        chbs chbsVar = (chbs) objA;
        awjl awjlVar = chbsVar.a;
        awpx awpxVar = chbsVar.b;
        aujaVar2.e = null;
        aujaVar2.f = null;
        aujaVar2.g = null;
        aujaVar2.d = 2;
        Object objF = f(chfdVar, awjlVar, awpxVar, aubqVar, aufxVar, z, aujaVar2);
        return objF == obj ? obj : objF;
    }
}
