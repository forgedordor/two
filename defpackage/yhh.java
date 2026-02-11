package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yhh implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yhh(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yhg yhgVar;
        if (fcxyVar instanceof yhg) {
            yhgVar = (yhg) fcxyVar;
            int i = yhgVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yhgVar.b = i - Integer.MIN_VALUE;
            } else {
                yhgVar = new yhg(this, fcxyVar);
            }
        }
        Object obj2 = yhgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yhgVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(!((vvw) obj).b.isEmpty());
            yhgVar.b = 1;
            if (fdpmVar.fO(boolValueOf, yhgVar) == fcylVar) {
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
