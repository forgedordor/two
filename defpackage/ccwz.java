package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccwz implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccwz(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ccwy ccwyVar;
        bpde bpdeVar;
        if (fcxyVar instanceof ccwy) {
            ccwyVar = (ccwy) fcxyVar;
            int i = ccwyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccwyVar.b = i - Integer.MIN_VALUE;
            } else {
                ccwyVar = new ccwy(this, fcxyVar);
            }
        }
        Object obj2 = ccwyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccwyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Object obj3 = ((fctk) obj).a;
            String strK = null;
            if (true == (obj3 instanceof fctj)) {
                obj3 = null;
            }
            ekgb ekgbVar = (ekgb) obj3;
            if (ekgbVar != null && (bpdeVar = (bpde) fcva.Y(ekgbVar)) != null) {
                strK = bpdeVar.k();
            }
            ccwyVar.b = 1;
            if (fdpmVar.fO(strK, ccwyVar) == fcylVar) {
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
