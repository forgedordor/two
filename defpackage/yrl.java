package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yrl implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yrl(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yrk yrkVar;
        if (fcxyVar instanceof yrk) {
            yrkVar = (yrk) fcxyVar;
            int i = yrkVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yrkVar.b = i - Integer.MIN_VALUE;
            } else {
                yrkVar = new yrk(this, fcxyVar);
            }
        }
        Object obj2 = yrkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yrkVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            yki ykiVar = (yki) obj;
            dkgq dkgqVar = ykiVar != null ? ykiVar.b : null;
            yrkVar.b = 1;
            if (fdpmVar.fO(dkgqVar, yrkVar) == fcylVar) {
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
