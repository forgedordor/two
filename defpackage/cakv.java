package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cakv implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cakv(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        caku cakuVar;
        if (fcxyVar instanceof caku) {
            cakuVar = (caku) fcxyVar;
            int i = cakuVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cakuVar.b = i - Integer.MIN_VALUE;
            } else {
                cakuVar = new caku(this, fcxyVar);
            }
        }
        Object obj2 = cakuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cakuVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((fctk) ((fcti) obj).b).a instanceof fctj) {
                cakuVar.b = 1;
                if (fdpmVar.fO(obj, cakuVar) == fcylVar) {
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
