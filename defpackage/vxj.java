package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vxj implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vxj(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vxi vxiVar;
        if (fcxyVar instanceof vxi) {
            vxiVar = (vxi) fcxyVar;
            int i = vxiVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vxiVar.b = i - Integer.MIN_VALUE;
            } else {
                vxiVar = new vxi(this, fcxyVar);
            }
        }
        Object obj2 = vxiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vxiVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            vzo vzoVar = (vzo) obj;
            vzr vzrVar = new vzr(vzoVar != null ? vzoVar.b : null);
            vxiVar.b = 1;
            if (fdpmVar.fO(vzrVar, vxiVar) == fcylVar) {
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
