package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xou implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xou(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xot xotVar;
        if (fcxyVar instanceof xot) {
            xotVar = (xot) fcxyVar;
            int i = xotVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xotVar.b = i - Integer.MIN_VALUE;
            } else {
                xotVar = new xot(this, fcxyVar);
            }
        }
        Object obj2 = xotVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xotVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Object objP = fcva.P((ekgb) obj);
            xotVar.b = 1;
            if (fdpmVar.fO(objP, xotVar) == fcylVar) {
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
