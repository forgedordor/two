package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wio implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wio(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        win winVar;
        wlk wlkVarI;
        if (fcxyVar instanceof win) {
            winVar = (win) fcxyVar;
            int i = winVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                winVar.b = i - Integer.MIN_VALUE;
            } else {
                winVar = new win(this, fcxyVar);
            }
        }
        Object obj2 = winVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = winVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wab wabVar = (wab) obj;
            if (wabVar == null || (wlkVarI = wabVar.i()) == null) {
                wlkVarI = wiq.b;
            }
            winVar.b = 1;
            if (fdpmVar.fO(wlkVarI, winVar) == fcylVar) {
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
