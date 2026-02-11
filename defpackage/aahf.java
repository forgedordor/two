package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aahf implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aahf(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        aahe aaheVar;
        if (fcxyVar instanceof aahe) {
            aaheVar = (aahe) fcxyVar;
            int i = aaheVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aaheVar.b = i - Integer.MIN_VALUE;
            } else {
                aaheVar = new aahe(this, fcxyVar);
            }
        }
        Object obj2 = aaheVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aaheVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((aahj) obj).c);
            aaheVar.b = 1;
            if (fdpmVar.fO(boolValueOf, aaheVar) == fcylVar) {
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
