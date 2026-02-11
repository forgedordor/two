package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbzz implements cbtp {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/conversation/groupoperations/update/MlsGroupMetadataProcessor");
    private final atyq b;
    private final arob c;
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbzz(atyq atyqVar, awjh awjhVar, apwn apwnVar, arob arobVar, fdjx fdjxVar) {
        awjhVar.getClass();
        apwnVar.getClass();
        arobVar.getClass();
        fdjxVar.getClass();
        this.b = atyqVar;
        this.c = arobVar;
        this.d = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbtp
    public final eiju a(atrj atrjVar, aufo aufoVar) {
        aufoVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new cbzy(this, atrjVar, aufoVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        cbzx cbzxVar;
        if (fcxyVar instanceof cbzx) {
            cbzxVar = (cbzx) fcxyVar;
            int i = cbzxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbzxVar.c = i - Integer.MIN_VALUE;
            } else {
                cbzxVar = new cbzx(this, fcxyVar);
            }
        }
        Object objC = cbzxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbzxVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            this.c.a();
            return atav.SUCCESS;
        }
        if (i2 == 1) {
            fctl.b(objC);
            aufh aufhVar = (aufh) objC;
            if (aufhVar == null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.e, null);
                ekrdVar.X(cqnc.S, "MlsGroupMetadataProcessor");
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/conversation/groupoperations/update/MlsGroupMetadataProcessor", "process", 117, "MlsGroupMetadataProcessor.kt")).q("Failed to create a request for GroupEvent's opaque data.");
                return atav.FAIL_NO_RETRY;
            }
            atyq atyqVar = this.b;
            atyr atyrVarC = atys.c();
            atyrVarC.c(aufhVar);
            eiju eijuVarA = atyqVar.a(atyrVarC.d());
            cbzxVar.c = 2;
            objC = fdxs.c(eijuVarA, cbzxVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
