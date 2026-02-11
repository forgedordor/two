package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cshv {
    public final eygg a;
    private final fcyh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cshv(eygg eyggVar, fcyh fcyhVar) {
        eyggVar.getClass();
        fcyhVar.getClass();
        this.a = eyggVar;
        this.b = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cshx cshxVar, fcxy fcxyVar) throws Throwable {
        cshu cshuVar;
        if (fcxyVar instanceof cshu) {
            cshuVar = (cshu) fcxyVar;
            int i = cshuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cshuVar.c = i - Integer.MIN_VALUE;
            } else {
                cshuVar = new cshu(this, fcxyVar);
            }
        }
        Object objA = cshuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cshuVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.b);
            csht cshtVar = new csht(null, this, cshxVar);
            cshuVar.c = 1;
            objA = fdin.a(fcyhVarA, cshtVar, cshuVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return new cshw((dhov) objA);
    }
}
