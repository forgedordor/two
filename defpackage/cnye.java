package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnye implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnye(fdpm fdpmVar, boolean z) {
        this.a = fdpmVar;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cnyd cnydVar;
        if (fcxyVar instanceof cnyd) {
            cnydVar = (cnyd) fcxyVar;
            int i = cnydVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cnydVar.b = i - Integer.MIN_VALUE;
            } else {
                cnydVar = new cnyd(this, fcxyVar);
            }
        }
        Object obj2 = cnydVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cnydVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((cnza) obj).f == this.b) {
                cnydVar.b = 1;
                if (fdpmVar.fO(obj, cnydVar) == fcylVar) {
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
