package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xjz implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xjz(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xjy xjyVar;
        if (fcxyVar instanceof xjy) {
            xjyVar = (xjy) fcxyVar;
            int i = xjyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xjyVar.b = i - Integer.MIN_VALUE;
            } else {
                xjyVar = new xjy(this, fcxyVar);
            }
        }
        Object obj2 = xjyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xjyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((aoff) obj) == aoff.e);
            xjyVar.b = 1;
            if (fdpmVar.fO(boolValueOf, xjyVar) == fcylVar) {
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
