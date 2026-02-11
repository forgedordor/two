package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvvq implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvvq(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cvvp cvvpVar;
        if (fcxyVar instanceof cvvp) {
            cvvpVar = (cvvp) fcxyVar;
            int i = cvvpVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvvpVar.b = i - Integer.MIN_VALUE;
            } else {
                cvvpVar = new cvvp(this, fcxyVar);
            }
        }
        Object obj2 = cvvpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cvvpVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((ajlk) obj).z()) {
                cvvpVar.b = 1;
                if (fdpmVar.fO(obj, cvvpVar) == fcylVar) {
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
