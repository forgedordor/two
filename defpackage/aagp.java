package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aagp implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aagp(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        aago aagoVar;
        if (fcxyVar instanceof aago) {
            aagoVar = (aago) fcxyVar;
            int i = aagoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aagoVar.b = i - Integer.MIN_VALUE;
            } else {
                aagoVar = new aago(this, fcxyVar);
            }
        }
        Object obj2 = aagoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aagoVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((ajlh) obj).e().g);
            aagoVar.b = 1;
            if (fdpmVar.fO(boolValueOf, aagoVar) == fcylVar) {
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
