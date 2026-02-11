package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cyai implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cyai(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cyah cyahVar;
        boolean z;
        Boolean boolValueOf;
        if (fcxyVar instanceof cyah) {
            cyahVar = (cyah) fcxyVar;
            int i = cyahVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cyahVar.b = i - Integer.MIN_VALUE;
            } else {
                cyahVar = new cyah(this, fcxyVar);
            }
        }
        Object obj2 = cyahVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cyahVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            cnza cnzaVar = (cnza) obj;
            if (cnzaVar.c.size() > 0) {
                z = true;
                boolValueOf = Boolean.valueOf(z);
                cyahVar.b = 1;
                if (fdpmVar.fO(boolValueOf, cyahVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                cnyk cnykVar = cnzaVar.d;
                if (cnykVar == null) {
                    cnykVar = cnyk.a;
                }
                if (fdbq.f(cnykVar, cnyk.a)) {
                    cnyp cnypVar = cnzaVar.e;
                    if (cnypVar == null) {
                        cnypVar = cnyp.a;
                    }
                    if (fdbq.f(cnypVar, cnyp.a)) {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                    cyahVar.b = 1;
                    if (fdpmVar.fO(boolValueOf, cyahVar) == fcylVar) {
                    }
                }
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
