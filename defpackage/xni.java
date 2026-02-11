package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xni implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xni(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xnh xnhVar;
        if (fcxyVar instanceof xnh) {
            xnhVar = (xnh) fcxyVar;
            int i = xnhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xnhVar.b = i - Integer.MIN_VALUE;
            } else {
                xnhVar = new xnh(this, fcxyVar);
            }
        }
        Object obj2 = xnhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xnhVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wac wacVar = (wac) obj;
            wab wabVar = wacVar instanceof wab ? (wab) wacVar : null;
            xnhVar.b = 1;
            if (fdpmVar.fO(wabVar, xnhVar) == fcylVar) {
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
