package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xkk implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xkk(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xkj xkjVar;
        if (fcxyVar instanceof xkj) {
            xkjVar = (xkj) fcxyVar;
            int i = xkjVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xkjVar.b = i - Integer.MIN_VALUE;
            } else {
                xkjVar = new xkj(this, fcxyVar);
            }
        }
        Object obj2 = xkjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xkjVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wab wabVar = (wab) obj;
            Integer num = wabVar != null ? new Integer((int) wabVar.e()) : null;
            xkjVar.b = 1;
            if (fdpmVar.fO(num, xkjVar) == fcylVar) {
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
