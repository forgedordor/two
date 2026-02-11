package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xkc implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xkc(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xkb xkbVar;
        if (fcxyVar instanceof xkb) {
            xkbVar = (xkb) fcxyVar;
            int i = xkbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xkbVar.b = i - Integer.MIN_VALUE;
            } else {
                xkbVar = new xkb(this, fcxyVar);
            }
        }
        Object obj2 = xkbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xkbVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((cljh) obj).c());
            xkbVar.b = 1;
            if (fdpmVar.fO(boolValueOf, xkbVar) == fcylVar) {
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
