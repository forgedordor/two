package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbmt implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbmt(fdpm fdpmVar, String str) {
        this.a = fdpmVar;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cbms cbmsVar;
        if (fcxyVar instanceof cbms) {
            cbmsVar = (cbms) fcxyVar;
            int i = cbmsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbmsVar.b = i - Integer.MIN_VALUE;
            } else {
                cbmsVar = new cbms(this, fcxyVar);
            }
        }
        Object obj2 = cbmsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbmsVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            fcti fctiVar = new fcti(this.b, (cbmk) obj);
            cbmsVar.b = 1;
            if (fdpmVar.fO(fctiVar, cbmsVar) == fcylVar) {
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
