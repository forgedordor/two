package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xvq implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xvq(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xvp xvpVar;
        if (fcxyVar instanceof xvp) {
            xvpVar = (xvp) fcxyVar;
            int i = xvpVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xvpVar.b = i - Integer.MIN_VALUE;
            } else {
                xvpVar = new xvp(this, fcxyVar);
            }
        }
        Object obj2 = xvpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xvpVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlh ajlhVar = (ajlh) obj;
            xvo xvoVar = new xvo(ajlhVar, ajlhVar.d(), ajlhVar.e().h);
            xvpVar.b = 1;
            if (fdpmVar.fO(xvoVar, xvpVar) == fcylVar) {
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
