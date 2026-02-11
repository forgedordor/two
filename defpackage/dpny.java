package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpny implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpny(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dpnx dpnxVar;
        if (fcxyVar instanceof dpnx) {
            dpnxVar = (dpnx) fcxyVar;
            int i = dpnxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpnxVar.b = i - Integer.MIN_VALUE;
            } else {
                dpnxVar = new dpnx(this, fcxyVar);
            }
        }
        Object obj2 = dpnxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dpnxVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dpnu dpnuVar = (dpnu) obj;
            dpmg dpmgVar = dpnuVar != null ? dpnuVar.a : null;
            dpnxVar.b = 1;
            if (fdpmVar.fO(dpmgVar, dpnxVar) == fcylVar) {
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
