package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xdt implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xdt(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xds xdsVar;
        if (fcxyVar instanceof xds) {
            xdsVar = (xds) fcxyVar;
            int i = xdsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xdsVar.b = i - Integer.MIN_VALUE;
            } else {
                xdsVar = new xds(this, fcxyVar);
            }
        }
        Object obj2 = xdsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xdsVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wab wabVar = (wab) obj;
            waa waaVarH = wabVar != null ? wabVar.h() : null;
            xdsVar.b = 1;
            if (fdpmVar.fO(waaVarH, xdsVar) == fcylVar) {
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
