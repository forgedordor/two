package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvgm implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvgm(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cvgl cvglVar;
        if (fcxyVar instanceof cvgl) {
            cvglVar = (cvgl) fcxyVar;
            int i = cvglVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvglVar.b = i - Integer.MIN_VALUE;
            } else {
                cvglVar = new cvgl(this, fcxyVar);
            }
        }
        Object obj2 = cvglVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cvglVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((ckcl) obj).a == ckbz.TOGGLE_STATE_USER_DISABLED);
            cvglVar.b = 1;
            if (fdpmVar.fO(boolValueOf, cvglVar) == fcylVar) {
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
