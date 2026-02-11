package defpackage;

import com.google.android.rcs.client.messaging.data.AutoValue_MessageReceipt;
import com.google.android.rcs.client.messaging.data.MessageReceipt;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccpx extends fcyz implements fdat {
    int a;
    final /* synthetic */ cbum b;
    final /* synthetic */ evqs c;
    final /* synthetic */ Integer d;
    final /* synthetic */ String e;
    final /* synthetic */ ccqf f;
    final /* synthetic */ MessageReceipt g;
    final /* synthetic */ atys h;
    private /* synthetic */ Object i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccpx(fcxy fcxyVar, cbum cbumVar, evqs evqsVar, Integer num, String str, ccqf ccqfVar, MessageReceipt messageReceipt, atys atysVar) {
        super(2, fcxyVar);
        this.b = cbumVar;
        this.c = evqsVar;
        this.d = num;
        this.e = str;
        this.f = ccqfVar;
        this.g = messageReceipt;
        this.h = atysVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ccpx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0136, code lost:
    
        if (r0.b.b(r4, r23) == r7) goto L44;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objN;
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
                aufh aufhVar = ((atuy) this.h).a;
                String str = aufhVar.j;
                str.getClass();
                cbwf.e(str, cbwcVar);
                cbwf.c(aufhVar, cbwcVar);
                cbwd cbwdVarA = cbwf.a(cbwcVar);
                cchc cchcVar = new cchc(this.c);
                epsa epsaVar = (epsa) epsb.a.createBuilder();
                epsaVar.getClass();
                epsc.d(epsaVar);
                epsc.c(epsaVar);
                epsc.b(evqs.A(((AutoValue_MessageReceipt) this.g).b), epsaVar);
                epsb epsbVarA = epsc.a(epsaVar);
                int iIntValue = this.d.intValue();
                enba enbaVar = enba.SENDING_MESSAGE;
                this.a = 1;
                objN = cbumVar.n(cbwdVarA, cchcVar, epsbVarA, iIntValue, enbaVar, this);
                if (objN == fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                fctl.b(obj);
                ccqf ccqfVar = this.f;
                if (ccqfVar.e.a()) {
                    ccrj ccrjVar = ccqfVar.d;
                    String str2 = this.e;
                    AutoValue_MessageReceipt autoValue_MessageReceipt = (AutoValue_MessageReceipt) this.g;
                    ccrj.c(ccrjVar, str2, autoValue_MessageReceipt.a, atav.SUCCESS, autoValue_MessageReceipt.b, 2, null, 0, 0, 224);
                }
                return atav.SUCCESS;
            }
            fctl.b(obj);
            objN = obj;
            epun epunVar = (epun) objN;
            if (epunVar.c == 7) {
                ekrw ekrwVarJ = ccqf.a.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrz ekrzVar = cqnc.e;
                String str3 = this.e;
                ekrdVar.X(ekrzVar, str3);
                ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor$processImdnDisplayMessage$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 454, "MlsIncomingImdnProcessor.kt");
                epsn epsnVar = epunVar.c == 7 ? (epsn) epunVar.d : epsn.a;
                if (epsnVar.b == 5) {
                    iC = epvd.c(((Integer) epsnVar.c).intValue());
                    if (iC == 0) {
                        iC = 1;
                    }
                } else {
                    iC = 2;
                }
                ekrdVar2.t("Received an incoming MLS display IMDN with a failed message. Drops it. Failure reason: %s", epvd.a(iC));
                ccqf ccqfVar2 = this.f;
                if (ccqfVar2.e.a()) {
                    ccrj ccrjVar2 = ccqfVar2.d;
                    MessageReceipt messageReceipt = this.g;
                    efkk efkkVar = ((AutoValue_MessageReceipt) messageReceipt).a;
                    atav atavVar = atav.FAIL_NO_RETRY;
                    String str4 = ((AutoValue_MessageReceipt) messageReceipt).b;
                    epsn epsnVar2 = epunVar.c == 7 ? (epsn) epunVar.d : epsn.a;
                    if (epsnVar2.b == 5) {
                        int iC2 = epvd.c(((Integer) epsnVar2.c).intValue());
                        i = iC2 == 0 ? 1 : iC2;
                    } else {
                        i = 2;
                    }
                    ccrj.c(ccrjVar2, str3, efkkVar, atavVar, str4, 2, null, i, 5, 32);
                }
                return atav.FAIL_NO_RETRY;
            }
            ccqf ccqfVar3 = this.f;
            ccpz ccpzVar = new ccpz(this.g, this.h, null);
            this.a = 2;
        } catch (eqbs e) {
            ekrw ekrwVarJ2 = ccqf.a.j();
            ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
            String str5 = this.e;
            ekrdVar3.X(cqnc.e, str5);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor$processImdnDisplayMessage$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 476, "MlsIncomingImdnProcessor.kt")).q("Failed to validate an incoming MLS display IMDN. Drops it.");
            ccqf ccqfVar4 = this.f;
            if (ccqfVar4.e.a()) {
                ccrj ccrjVar3 = ccqfVar4.d;
                AutoValue_MessageReceipt autoValue_MessageReceipt2 = (AutoValue_MessageReceipt) this.g;
                ccrj.c(ccrjVar3, str5, autoValue_MessageReceipt2.a, atav.FAIL_NO_RETRY, autoValue_MessageReceipt2.b, 2, null, 0, 6, 96);
            }
            return atav.FAIL_NO_RETRY;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ccpx ccpxVar = new ccpx(fcxyVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        ccpxVar.i = obj;
        return ccpxVar;
    }
}
