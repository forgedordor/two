package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvgj implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvgj(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cvgi cvgiVar;
        if (fcxyVar instanceof cvgi) {
            cvgiVar = (cvgi) fcxyVar;
            int i = cvgiVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvgiVar.b = i - Integer.MIN_VALUE;
            } else {
                cvgiVar = new cvgi(this, fcxyVar);
            }
        }
        Object obj2 = cvgiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cvgiVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((ckcl) obj).a == ckbz.TOGGLE_STATE_ENABLED);
            cvgiVar.b = 1;
            if (fdpmVar.fO(boolValueOf, cvgiVar) == fcylVar) {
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
