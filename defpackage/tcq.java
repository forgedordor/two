package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tcq implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ fcti b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tcq(fdpm fdpmVar, fcti fctiVar) {
        this.a = fdpmVar;
        this.b = fctiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        tcp tcpVar;
        if (fcxyVar instanceof tcp) {
            tcpVar = (tcp) fcxyVar;
            int i = tcpVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                tcpVar.b = i - Integer.MIN_VALUE;
            } else {
                tcpVar = new tcp(this, fcxyVar);
            }
        }
        Object obj2 = tcpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tcpVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            fcti fctiVar = new fcti((egxh) obj, this.b.b);
            tcpVar.b = 1;
            if (fdpmVar.fO(fctiVar, tcpVar) == fcylVar) {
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
