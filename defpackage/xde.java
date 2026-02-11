package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xde implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xde(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xdd xddVar;
        if (fcxyVar instanceof xdd) {
            xddVar = (xdd) fcxyVar;
            int i = xddVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xddVar.b = i - Integer.MIN_VALUE;
            } else {
                xddVar = new xdd(this, fcxyVar);
            }
        }
        Object obj2 = xddVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xddVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wac wacVar = (wac) obj;
            wab wabVar = wacVar instanceof wab ? (wab) wacVar : null;
            xddVar.b = 1;
            if (fdpmVar.fO(wabVar, xddVar) == fcylVar) {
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
