package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xdn implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xdn(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xdm xdmVar;
        if (fcxyVar instanceof xdm) {
            xdmVar = (xdm) fcxyVar;
            int i = xdmVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xdmVar.b = i - Integer.MIN_VALUE;
            } else {
                xdmVar = new xdm(this, fcxyVar);
            }
        }
        Object obj2 = xdmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xdmVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wab wabVar = (wab) obj;
            String strJ = wabVar != null ? wabVar.j() : "";
            xdmVar.b = 1;
            if (fdpmVar.fO(strJ, xdmVar) == fcylVar) {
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
