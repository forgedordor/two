package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccqp implements cbtz {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsSinglePartIncomingChatMessageProcessor");
    private final fcyh b;
    private final ccpm c;
    private final ccaq d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccqp(fcyh fcyhVar, ccpm ccpmVar, ccaq ccaqVar, apwn apwnVar) {
        fcyhVar.getClass();
        ccpmVar.getClass();
        apwnVar.getClass();
        this.b = fcyhVar;
        this.c = ccpmVar;
        this.d = ccaqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbtz
    public final Object a(atys atysVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.b), new ccqn(null, this, atysVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbtz
    public final boolean b() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(atys atysVar, String str, fcxy fcxyVar) {
        ccqo ccqoVar;
        String str2;
        if (fcxyVar instanceof ccqo) {
            ccqoVar = (ccqo) fcxyVar;
            int i = ccqoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccqoVar.d = i - Integer.MIN_VALUE;
            } else {
                ccqoVar = new ccqo(this, fcxyVar);
            }
        }
        Object objC = ccqoVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ccqoVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            ccqoVar.a = atysVar;
            ccqoVar.e = str;
            ccqoVar.d = 1;
            aubq aubqVar = ((atuy) atysVar).a.h;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            aubqVar.getClass();
            objC = this.c.c(aubqVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) ccqoVar.a;
            fctl.b(objC);
            atav atavVarA = ccqq.a.a((ccan) objC);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.e, str2);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsSinglePartIncomingChatMessageProcessor", "processMlsMessage", 89, "MlsSinglePartIncomingChatMessageProcessor.kt")).t("The message has been processed with result: %s", atavVarA);
            return atavVarA;
        }
        str = ccqoVar.e;
        atysVar = (atys) ccqoVar.a;
        fctl.b(objC);
        ccaq ccaqVar = this.d;
        ccpl ccplVar = (ccpl) objC;
        cbwc cbwcVar = (cbwc) cbwd.a.createBuilder();
        cbwcVar.getClass();
        String str3 = atysVar.b().j;
        str3.getClass();
        cbwf.e(str3, cbwcVar);
        cbwf.c(atysVar.b(), cbwcVar);
        cbwd cbwdVarA = cbwf.a(cbwcVar);
        aubt aubtVarE = atysVar.e();
        aubtVarE.getClass();
        ccqoVar.a = str;
        ccqoVar.e = null;
        ccqoVar.d = 2;
        ekrw ekrwVarH2 = ccbk.a.h();
        ekrwVarH2.X(eksq.a, "BugleE2eeMls");
        ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "process", 62, "ZinniaMlsRcsMessageProcessor.kt");
        String str4 = cbwdVarA.e;
        aubx aubxVar = aubtVarE.c;
        if (aubxVar == null) {
            aubxVar = aubx.a;
        }
        aubxVar.getClass();
        ekrdVar2.D("Processing MLS message for contextId: %s, content type %s", str4, auby.j(aubxVar));
        ccbk ccbkVar = (ccbk) ccaqVar;
        objC = fdin.a(eicg.a(ccbkVar.b), new ccbf(null, ccbkVar, ccplVar, cbwdVarA, aubtVarE), ccqoVar);
        if (objC != fcylVar) {
            str2 = str;
            atav atavVarA2 = ccqq.a.a((ccan) objC);
            ekrw ekrwVarH3 = a.h();
            ekrwVarH3.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar3 = (ekrd) ekrwVarH3;
            ekrdVar3.X(cqnc.e, str2);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsSinglePartIncomingChatMessageProcessor", "processMlsMessage", 89, "MlsSinglePartIncomingChatMessageProcessor.kt")).t("The message has been processed with result: %s", atavVarA2);
            return atavVarA2;
        }
        return fcylVar;
    }
}
