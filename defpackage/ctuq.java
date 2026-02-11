package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.DefaultRecipient;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.startchat.chip.ChipData;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctuq implements fdpm {
    final /* synthetic */ ctus a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctuq(ctus ctusVar) {
        this.a = ctusVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(cudx cudxVar, fcxy fcxyVar) throws Throwable {
        ctup ctupVar;
        cudx cudxVar2;
        Recipient recipient;
        cudx cudxVar3;
        if (fcxyVar instanceof ctup) {
            ctupVar = (ctup) fcxyVar;
            int i = ctupVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctupVar.c = i - Integer.MIN_VALUE;
            } else {
                ctupVar = new ctup(this, fcxyVar);
            }
        }
        Object objF = ctupVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctupVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            ChipData chipData = cudxVar.b;
            if (chipData != null) {
                Recipient recipientH = ((anty) this.a.a.b()).h(chipData.a);
                eiju eijuVarS = recipientH.s();
                ctupVar.d = cudxVar;
                ctupVar.e = (DefaultRecipient) recipientH;
                ctupVar.c = 1;
                Object objC = fdxs.c(eijuVarS, ctupVar);
                if (objC != fcylVar) {
                    cudxVar2 = cudxVar;
                    recipient = recipientH;
                    objF = objC;
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cudxVar3 = ctupVar.d;
            fctl.b(objF);
            cudy cudyVar = (cudy) this.a.b.b();
            ChipData chipData2 = cudxVar3.b;
            chipData2.getClass();
            cudyVar.c(chipData2);
            return fctx.a;
        }
        recipient = ctupVar.e;
        cudxVar2 = ctupVar.d;
        fctl.b(objF);
        if (objF == anvg.b) {
            afzc afzcVar = (afzc) this.a.c.b();
            agec agecVar = new agec(null, fcva.b(((DefaultRecipient) recipient).c), 1);
            ctupVar.d = cudxVar2;
            ctupVar.e = null;
            ctupVar.c = 2;
            objF = afzcVar.f(agecVar, ctupVar);
            if (objF != fcylVar) {
                cudxVar3 = cudxVar2;
                cudy cudyVar2 = (cudy) this.a.b.b();
                ChipData chipData22 = cudxVar3.b;
                chipData22.getClass();
                cudyVar2.c(chipData22);
            }
            return fcylVar;
        }
        return fctx.a;
    }
}
