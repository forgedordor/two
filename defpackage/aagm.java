package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aagm implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aagm(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        aagl aaglVar;
        xsi xsiVarB;
        if (fcxyVar instanceof aagl) {
            aaglVar = (aagl) fcxyVar;
            int i = aaglVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aaglVar.b = i - Integer.MIN_VALUE;
            } else {
                aaglVar = new aagl(this, fcxyVar);
            }
        }
        Object obj2 = aaglVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aaglVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Integer num = (Integer) obj;
            if (num == null) {
                xsiVarB = null;
            } else {
                int i3 = xsj.a;
                xsiVarB = xsj.b(num.intValue());
            }
            aaglVar.b = 1;
            if (fdpmVar.fO(xsiVarB, aaglVar) == fcylVar) {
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
