package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlxx implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlxx(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dlxw dlxwVar;
        if (fcxyVar instanceof dlxw) {
            dlxwVar = (dlxw) fcxyVar;
            int i = dlxwVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlxwVar.b = i - Integer.MIN_VALUE;
            } else {
                dlxwVar = new dlxw(this, fcxyVar);
            }
        }
        Object obj2 = dlxwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dlxwVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (obj instanceof dlyn) {
                dlxwVar.b = 1;
                if (fdpmVar.fO(obj, dlxwVar) == fcylVar) {
                    return fcylVar;
                }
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
