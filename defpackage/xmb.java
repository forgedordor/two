package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xmb implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xmb(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xma xmaVar;
        if (fcxyVar instanceof xma) {
            xmaVar = (xma) fcxyVar;
            int i = xmaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xmaVar.b = i - Integer.MIN_VALUE;
            } else {
                xmaVar = new xma(this, fcxyVar);
            }
        }
        Object obj2 = xmaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xmaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wab wabVar = (wab) obj;
            boolean z = false;
            if (((Boolean) aonl.g.e()).booleanValue() && wabVar != null && wabVar.t()) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            xmaVar.b = 1;
            if (fdpmVar.fO(boolValueOf, xmaVar) == fcylVar) {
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
