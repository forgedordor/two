package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class adce implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ adcg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adce(fdpm fdpmVar, adcg adcgVar) {
        this.a = fdpmVar;
        this.b = adcgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        adcd adcdVar;
        if (fcxyVar instanceof adcd) {
            adcdVar = (adcd) fcxyVar;
            int i = adcdVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                adcdVar.b = i - Integer.MIN_VALUE;
            } else {
                adcdVar = new adcd(this, fcxyVar);
            }
        }
        Object obj2 = adcdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = adcdVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            cljh cljhVar = (cljh) obj;
            boolean z = false;
            if (!this.b.g.get() && cljhVar == cljh.d) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            adcdVar.b = 1;
            if (fdpmVar.fO(boolValueOf, adcdVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
