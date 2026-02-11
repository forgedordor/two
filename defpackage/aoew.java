package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aoew {
    public final fcsu a;
    public final awzf b;
    private final fcyh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aoew(fcyh fcyhVar, fcsu fcsuVar, awzf awzfVar) {
        fcyhVar.getClass();
        fcsuVar.getClass();
        awzfVar.getClass();
        this.c = fcyhVar;
        this.a = fcsuVar;
        this.b = awzfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        aoev aoevVar;
        if (fcxyVar instanceof aoev) {
            aoevVar = (aoev) fcxyVar;
            int i = aoevVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aoevVar.c = i - Integer.MIN_VALUE;
            } else {
                aoevVar = new aoev(this, fcxyVar);
            }
        }
        Object objA = aoevVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aoevVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.c);
            aoeu aoeuVar = new aoeu(null, this, axcmVar);
            aoevVar.c = 1;
            objA = fdin.a(fcyhVarA, aoeuVar, aoevVar);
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
