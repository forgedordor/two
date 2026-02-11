package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajjs {
    public final fcsu a;
    private final fcyh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajjs(fcsu fcsuVar, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcyhVar.getClass();
        this.a = fcsuVar;
        this.b = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        ajjq ajjqVar;
        if (fcxyVar instanceof ajjq) {
            ajjqVar = (ajjq) fcxyVar;
            int i = ajjqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajjqVar.c = i - Integer.MIN_VALUE;
            } else {
                ajjqVar = new ajjq(this, fcxyVar);
            }
        }
        Object objA = ajjqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ajjqVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVar = this.b;
            ajjr ajjrVar = new ajjr(this, null);
            ajjqVar.c = 1;
            objA = eicj.a(fcyhVar, ajjrVar, ajjqVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }
}
