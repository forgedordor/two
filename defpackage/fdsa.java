package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdsa implements fdpm {
    final /* synthetic */ fdau a;
    final /* synthetic */ fdpm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdsa(fdau fdauVar, fdpm fdpmVar) {
        this.a = fdauVar;
        this.b = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdrz fdrzVar;
        if (fcxyVar instanceof fdrz) {
            fdrzVar = (fdrz) fcxyVar;
            int i = fdrzVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdrzVar.b = i - Integer.MIN_VALUE;
            } else {
                fdrzVar = new fdrz(this, fcxyVar);
            }
        }
        Object objA = fdrzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdrzVar.b;
        if (i2 == 0) {
            fctl.b(objA);
            fdau fdauVar = this.a;
            fdpm fdpmVar = this.b;
            fdrzVar.b = 1;
            objA = fdauVar.a(fdpmVar, obj, fdrzVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            return fctx.a;
        }
        throw new fdvn(this);
    }
}
