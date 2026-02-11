package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class osz implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public osz(fdpm fdpmVar, int i) {
        this.a = fdpmVar;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        osy osyVar;
        if (fcxyVar instanceof osy) {
            osyVar = (osy) fcxyVar;
            int i = osyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                osyVar.b = i - Integer.MIN_VALUE;
            } else {
                osyVar = new osy(this, fcxyVar);
            }
        }
        Object obj2 = osyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = osyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            oqg oqgVar = new oqg(this.b, (oxh) obj);
            osyVar.b = 1;
            if (fdpmVar.fO(oqgVar, osyVar) == fcylVar) {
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
