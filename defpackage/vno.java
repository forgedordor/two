package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vno implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vno(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vnn vnnVar;
        if (fcxyVar instanceof vnn) {
            vnnVar = (vnn) fcxyVar;
            int i = vnnVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vnnVar.b = i - Integer.MIN_VALUE;
            } else {
                vnnVar = new vnn(this, fcxyVar);
            }
        }
        Object obj2 = vnnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vnnVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            vwv vwvVar = (vwv) obj;
            Boolean boolValueOf = Boolean.valueOf((vwvVar != null ? vwvVar.a() : null) == ajna.SIMPLE);
            vnnVar.b = 1;
            if (fdpmVar.fO(boolValueOf, vnnVar) == fcylVar) {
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
