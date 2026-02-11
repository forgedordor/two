package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdti implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdti(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdth fdthVar;
        if (fcxyVar instanceof fdth) {
            fdthVar = (fdth) fcxyVar;
            int i = fdthVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdthVar.b = i - Integer.MIN_VALUE;
            } else {
                fdthVar = new fdth(this, fcxyVar);
            }
        }
        Object obj2 = fdthVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdthVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (obj != null) {
                fdthVar.b = 1;
                if (fdpmVar.fO(obj, fdthVar) == fcylVar) {
                    return fcylVar;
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
