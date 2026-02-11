package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxyc implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cxyc(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cxyb cxybVar;
        if (fcxyVar instanceof cxyb) {
            cxybVar = (cxyb) fcxyVar;
            int i = cxybVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cxybVar.b = i - Integer.MIN_VALUE;
            } else {
                cxybVar = new cxyb(this, fcxyVar);
            }
        }
        Object obj2 = cxybVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cxybVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            String strValueOf = String.valueOf(((Boolean) obj).booleanValue());
            cxybVar.b = 1;
            if (fdpmVar.fO(strValueOf, cxybVar) == fcylVar) {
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
