package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccrt {
    public final cmnp a;
    private final fcyh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccrt(fcyh fcyhVar, cmnp cmnpVar, cqdr cqdrVar) {
        fcyhVar.getClass();
        cmnpVar.getClass();
        cqdrVar.getClass();
        this.b = fcyhVar;
        this.a = cmnpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ccar ccarVar, evvp evvpVar, fcxy fcxyVar) throws Throwable {
        ccrs ccrsVar;
        if (fcxyVar instanceof ccrs) {
            ccrsVar = (ccrs) fcxyVar;
            int i = ccrsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccrsVar.c = i - Integer.MIN_VALUE;
            } else {
                ccrsVar = new ccrs(this, fcxyVar);
            }
        }
        Object objA = ccrsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccrsVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.b);
            ccrr ccrrVar = new ccrr(null, this, ccarVar, evvpVar);
            ccrsVar.c = 1;
            objA = fdin.a(fcyhVarA, ccrrVar, ccrsVar);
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
