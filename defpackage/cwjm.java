package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwjm implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwjm(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cwjl cwjlVar;
        if (fcxyVar instanceof cwjl) {
            cwjlVar = (cwjl) fcxyVar;
            int i = cwjlVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwjlVar.b = i - Integer.MIN_VALUE;
            } else {
                cwjlVar = new cwjl(this, fcxyVar);
            }
        }
        Object obj2 = cwjlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cwjlVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            cwjp cwjpVar = new cwjp((dihq) obj);
            cwjlVar.b = 1;
            if (fdpmVar.fO(cwjpVar, cwjlVar) == fcylVar) {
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
