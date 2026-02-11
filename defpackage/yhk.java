package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yhk implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yhk(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yhj yhjVar;
        if (fcxyVar instanceof yhj) {
            yhjVar = (yhj) fcxyVar;
            int i = yhjVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yhjVar.b = i - Integer.MIN_VALUE;
            } else {
                yhjVar = new yhj(this, fcxyVar);
            }
        }
        Object obj2 = yhjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yhjVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(!((vvw) obj).b.isEmpty());
            yhjVar.b = 1;
            if (fdpmVar.fO(boolValueOf, yhjVar) == fcylVar) {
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
