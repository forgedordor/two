package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vyj implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vyj(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vyi vyiVar;
        if (fcxyVar instanceof vyi) {
            vyiVar = (vyi) fcxyVar;
            int i = vyiVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vyiVar.b = i - Integer.MIN_VALUE;
            } else {
                vyiVar = new vyi(this, fcxyVar);
            }
        }
        Object obj2 = vyiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vyiVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            String str = ((vvw) obj).a;
            vyiVar.b = 1;
            if (fdpmVar.fO(str, vyiVar) == fcylVar) {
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
