package defpackage;

import com.google.android.rcs.client.messaging.data.AutoValue_MessageReceipt;
import com.google.android.rcs.client.messaging.data.MessageReceipt;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccqc extends fcyz implements fdat {
    int a;
    final /* synthetic */ cbum b;
    final /* synthetic */ evqs c;
    final /* synthetic */ eprw d;
    final /* synthetic */ Integer e;
    final /* synthetic */ String f;
    final /* synthetic */ ccqf g;
    final /* synthetic */ MessageReceipt h;
    final /* synthetic */ atys i;
    private /* synthetic */ Object j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccqc(fcxy fcxyVar, cbum cbumVar, evqs evqsVar, eprw eprwVar, Integer num, String str, ccqf ccqfVar, MessageReceipt messageReceipt, atys atysVar) {
        super(2, fcxyVar);
        this.b = cbumVar;
        this.c = evqsVar;
        this.d = eprwVar;
        this.e = num;
        this.f = str;
        this.g = ccqfVar;
        this.h = messageReceipt;
        this.i = atysVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ccqc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0116, code lost:
    
        if (r0.b.b(r4, r23) == r7) goto L44;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objR;
        int iC;
        int i;
        fcyl fcylVar = fcyl.a;
        int i2 = this.a;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                cbum cbumVar = this.b;
                cbwc cbwcVar = (cbwc) cbwd.a.createBuilder();
                cbwcVar.getClass();
                aufh aufhVar = ((atuy) this.i).a;
                String str = aufhVar.j;
                str.getClass();
                cbwf.e(str, cbwcVar);
                cbwf.c(aufhVar, cbwcVar);
                cbwd cbwdVarA = cbwf.a(cbwcVar);
                cchc cchcVar = new cchc(this.c);
                eprw eprwVar = this.d;
                int iIntValue = this.e.intValue();
                enba enbaVar = enba.SENDING_MESSAGE;
                this.a = 1;
                objR = cbumVar.r(cbwdVarA, cchcVar, eprwVar, iIntValue, enbaVar, this);
                if (objR == fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                fctl.b(obj);
                ccqf ccqfVar = this.g;
                if (ccqfVar.e.a()) {
                    ccrj ccrjVar = ccqfVar.d;
                    String str2 = this.f;
                    AutoValue_MessageReceipt autoValue_MessageReceipt = (AutoValue_MessageReceipt) this.h;
                    ccrj.c(ccrjVar, str2, autoValue_MessageReceipt.a, atav.SUCCESS, autoValue_MessageReceipt.b, 2, this.d, 0, 0, 192);
                }
                return atav.SUCCESS;
            }
            fctl.b(obj);
            objR = obj;
            epun epunVar = (epun) objR;
            if (epunVar.c == 7) {
                ekrw ekrwVarJ = ccqf.a.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrz ekrzVar = cqnc.e;
                String str3 = this.f;
                ekrdVar.X(ekrzVar, str3);
                ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor$processImdnPostiveDeliveryMessage$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 186, "MlsIncomingImdnProcessor.kt");
                epsn epsnVar = epunVar.c == 7 ? (epsn) epunVar.d : epsn.a;
                if (epsnVar.b == 5) {
                    iC = epvd.c(((Integer) epsnVar.c).intValue());
                    if (iC == 0) {
                        iC = 1;
                    }
                } else {
                    iC = 2;
                }
                ekrdVar2.t("Received an incoming MLS delivery IMDN with a failed message. Drops it. Failure reason: %s", epvd.a(iC));
                ccqf ccqfVar2 = this.g;
                if (ccqfVar2.e.a()) {
                    ccrj ccrjVar2 = ccqfVar2.d;
                    MessageReceipt messageReceipt = this.h;
                    efkk efkkVar = ((AutoValue_MessageReceipt) messageReceipt).a;
                    atav atavVar = atav.FAIL_NO_RETRY;
                    String str4 = ((AutoValue_MessageReceipt) messageReceipt).b;
                    eprw eprwVar2 = this.d;
                    epsn epsnVar2 = epunVar.c == 7 ? (epsn) epunVar.d : epsn.a;
                    if (epsnVar2.b == 5) {
                        int iC2 = epvd.c(((Integer) epsnVar2.c).intValue());
                        i = iC2 == 0 ? 1 : iC2;
                    } else {
                        i = 2;
                    }
                    ccrjVar2.b(str3, efkkVar, atavVar, str4, 2, eprwVar2, i, 5);
                }
                return atav.FAIL_NO_RETRY;
            }
            ccqf ccqfVar3 = this.g;
            ccqe ccqeVar = new ccqe(this.h, this.i, null);
            this.a = 2;
        } catch (eqbs e) {
            ekrw ekrwVarJ2 = ccqf.a.j();
            ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
            String str5 = this.f;
            ekrdVar3.X(cqnc.e, str5);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor$processImdnPostiveDeliveryMessage$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 209, "MlsIncomingImdnProcessor.kt")).q("Failed to validate an incoming MLS delivery IMDN. Drops it.");
            ccqf ccqfVar4 = this.g;
            if (ccqfVar4.e.a()) {
                ccrj ccrjVar3 = ccqfVar4.d;
                AutoValue_MessageReceipt autoValue_MessageReceipt2 = (AutoValue_MessageReceipt) this.h;
                ccrj.c(ccrjVar3, str5, autoValue_MessageReceipt2.a, atav.FAIL_NO_RETRY, autoValue_MessageReceipt2.b, 2, this.d, 0, 6, 64);
            }
            return atav.FAIL_NO_RETRY;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ccqc ccqcVar = new ccqc(fcxyVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
        ccqcVar.j = obj;
        return ccqcVar;
    }
}
