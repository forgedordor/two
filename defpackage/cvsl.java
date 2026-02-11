package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvsl implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvsl(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cvsk cvskVar;
        if (fcxyVar instanceof cvsk) {
            cvskVar = (cvsk) fcxyVar;
            int i = cvskVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvskVar.b = i - Integer.MIN_VALUE;
            } else {
                cvskVar = new cvsk(this, fcxyVar);
            }
        }
        Object obj2 = cvskVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cvskVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((ajlk) obj).i() == bvdk.CROSS_COUNTRY_FOLDER);
            cvskVar.b = 1;
            if (fdpmVar.fO(boolValueOf, cvskVar) == fcylVar) {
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
