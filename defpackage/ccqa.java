package defpackage;

import com.google.android.rcs.client.messaging.data.AutoValue_MessageReceipt;
import com.google.android.rcs.client.messaging.data.MessageReceipt;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccqa extends fcyz implements fdat {
    int a;
    final /* synthetic */ evqs b;
    final /* synthetic */ String c;
    final /* synthetic */ ccqf d;
    final /* synthetic */ atys e;
    final /* synthetic */ cbum f;
    final /* synthetic */ cbwd g;
    final /* synthetic */ eprw h;
    final /* synthetic */ int i;
    final /* synthetic */ ccpl j;
    final /* synthetic */ MessageReceipt k;
    private /* synthetic */ Object l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccqa(fcxy fcxyVar, evqs evqsVar, String str, ccqf ccqfVar, atys atysVar, cbum cbumVar, cbwd cbwdVar, eprw eprwVar, int i, ccpl ccplVar, MessageReceipt messageReceipt) {
        super(2, fcxyVar);
        this.b = evqsVar;
        this.c = str;
        this.d = ccqfVar;
        this.e = atysVar;
        this.f = cbumVar;
        this.g = cbwdVar;
        this.h = eprwVar;
        this.i = i;
        this.j = ccplVar;
        this.k = messageReceipt;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ccqa) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0131, code lost:
    
        if (r0 != r8) goto L43;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objQ;
        Object objQ2;
        epun epunVar;
        ccqq ccqqVar;
        Object objA;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        int i2 = 1;
        try {
            if (i == 0) {
                fctl.b(obj);
                if (this.b == null) {
                    ekrw ekrwVarJ = ccqf.a.j();
                    ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar = (ekrd) ekrwVarJ;
                    ekrdVar.X(cqnc.e, this.c);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor$processImdnNegativeDeliveryMessage$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 305, "MlsIncomingImdnProcessor.kt")).q("Received an incoming MLS negative delivery IMDN with no signature.");
                    final basd basdVarA = basd.a(((atuy) this.e).a.j);
                    cckl ccklVarA = cckr.a();
                    ccklVarA.c(new Function() { // from class: cceq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            cckq cckqVar = (cckq) obj2;
                            cckqVar.b(basdVarA);
                            return cckqVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    ccjt ccjtVar = (ccjt) ccklVarA.b().q(cckr.b.g);
                    try {
                        ekgb ekgbVarC = ccjtVar.c();
                        ccjtVar.close();
                        ekgbVarC.getClass();
                        String str = (String) fcva.P(ekgbVarC);
                        ccep ccepVar = str != null ? new ccep(str) : null;
                        if (ccepVar == null) {
                            ekrw ekrwVarJ2 = ccqf.a.j();
                            ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
                            ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
                            ekrdVar2.X(cqnc.e, this.c);
                            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor$processImdnNegativeDeliveryMessage$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 314, "MlsIncomingImdnProcessor.kt")).q("The MLS negative delivery IMDN with no signature and no associated group.");
                        }
                        cbum cbumVar = this.f;
                        cbwd cbwdVar = this.g;
                        eprw eprwVar = this.h;
                        int i3 = this.i;
                        enba enbaVar = enba.SENDING_MESSAGE;
                        this.a = 1;
                        objQ2 = cbumVar.q(cbwdVar, null, eprwVar, ccepVar, i3, enbaVar, this);
                        if (objQ2 == fcylVar) {
                        }
                        epunVar = (epun) objQ2;
                    } finally {
                    }
                } else {
                    cbum cbumVar2 = this.f;
                    cbwd cbwdVar2 = this.g;
                    cchc cchcVar = new cchc(this.b);
                    eprw eprwVar2 = this.h;
                    int i4 = this.i;
                    enba enbaVar2 = enba.SENDING_MESSAGE;
                    this.a = 2;
                    objQ = cbumVar2.q(cbwdVar2, cchcVar, eprwVar2, null, i4, enbaVar2, this);
                    if (objQ == fcylVar) {
                    }
                    epunVar = (epun) objQ;
                }
                return fcylVar;
            }
            if (i == 1) {
                fctl.b(obj);
                objQ2 = obj;
                epunVar = (epun) objQ2;
            } else {
                if (i != 2) {
                    ccqq ccqqVar2 = (ccqq) this.l;
                    fctl.b(obj);
                    ccqqVar = ccqqVar2;
                    objA = obj;
                    atav atavVarA = ccqqVar.a((ccan) objA);
                    ccqf ccqfVar = this.d;
                    if (!ccqfVar.e.a()) {
                        return atavVarA;
                    }
                    ccrj ccrjVar = ccqfVar.d;
                    String str2 = this.c;
                    MessageReceipt messageReceipt = this.k;
                    efkk efkkVar = ((AutoValue_MessageReceipt) messageReceipt).a;
                    String str3 = ((AutoValue_MessageReceipt) messageReceipt).b;
                    eprw eprwVar3 = this.h;
                    if (atavVarA != atav.SUCCESS) {
                        i2 = 7;
                    }
                    ccrj.c(ccrjVar, str2, efkkVar, atavVarA, str3, 3, eprwVar3, 0, i2, 64);
                    return atavVarA;
                }
                fctl.b(obj);
                objQ = obj;
                epunVar = (epun) objQ;
            }
            ekrw ekrwVarE = ccqf.a.e();
            ekrwVarE.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor$processImdnNegativeDeliveryMessage$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 335, "MlsIncomingImdnProcessor.kt")).t("negative IMDN process result: %s", epunVar);
            ccqqVar = ccqq.a;
            ccaq ccaqVar = this.d.c;
            ccpl ccplVar = this.j;
            cbwd cbwdVar3 = this.g;
            this.l = ccqqVar;
            this.a = 3;
            objA = ccaqVar.a(ccplVar, cbwdVar3, epunVar, this);
        } catch (eqbs e) {
            ekrw ekrwVarJ3 = ccqf.a.j();
            ekrwVarJ3.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ3).g(e);
            String str4 = this.c;
            ekrdVar3.X(cqnc.e, str4);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor$processImdnNegativeDeliveryMessage$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 361, "MlsIncomingImdnProcessor.kt")).q("Failed to validate an incoming MLS negative delivery IMDN. Drops it.");
            ccqf ccqfVar2 = this.d;
            if (ccqfVar2.e.a()) {
                ccrj ccrjVar2 = ccqfVar2.d;
                MessageReceipt messageReceipt2 = this.k;
                AutoValue_MessageReceipt autoValue_MessageReceipt = (AutoValue_MessageReceipt) messageReceipt2;
                ccrj.c(ccrjVar2, str4, autoValue_MessageReceipt.a, atav.FAIL_NO_RETRY, autoValue_MessageReceipt.b, 3, this.h, 0, 6, 64);
            }
            return atav.FAIL_NO_RETRY;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ccqa ccqaVar = new ccqa(fcxyVar, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
        ccqaVar.l = obj;
        return ccqaVar;
    }
}
