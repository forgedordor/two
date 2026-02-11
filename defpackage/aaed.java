package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aaed {
    public final fcsu a;
    private final vfi b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aaed(fcsu fcsuVar, vfj vfjVar) {
        this.a = fcsuVar;
        this.b = vfjVar.a(15);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        aaec aaecVar;
        if (fcxyVar instanceof aaec) {
            aaecVar = (aaec) fcxyVar;
            int i = aaecVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aaecVar.c = i - Integer.MIN_VALUE;
            } else {
                aaecVar = new aaec(this, fcxyVar);
            }
        }
        Object objA = aaecVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aaecVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            vfi vfiVar = this.b;
            aaecVar.c = 1;
            objA = fdtc.a(vfiVar.c, aaecVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        dihq dihqVar = (dihq) objA;
        if (dihqVar != null) {
            dihqVar.k.invoke();
        }
        return fctx.a;
    }
}
