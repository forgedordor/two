package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xnl implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xnl(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xnk xnkVar;
        if (fcxyVar instanceof xnk) {
            xnkVar = (xnk) fcxyVar;
            int i = xnkVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xnkVar.b = i - Integer.MIN_VALUE;
            } else {
                xnkVar = new xnk(this, fcxyVar);
            }
        }
        Object obj2 = xnkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xnkVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wab wabVar = (wab) obj;
            Boolean boolValueOf = Boolean.valueOf(wabVar != null ? wabVar.x() : false);
            xnkVar.b = 1;
            if (fdpmVar.fO(boolValueOf, xnkVar) == fcylVar) {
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
