package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vyv implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vyv(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vyu vyuVar;
        if (fcxyVar instanceof vyu) {
            vyuVar = (vyu) fcxyVar;
            int i = vyuVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vyuVar.b = i - Integer.MIN_VALUE;
            } else {
                vyuVar = new vyu(this, fcxyVar);
            }
        }
        Object obj2 = vyuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vyuVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(!((vvw) obj).b.isEmpty());
            vyuVar.b = 1;
            if (fdpmVar.fO(boolValueOf, vyuVar) == fcylVar) {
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
