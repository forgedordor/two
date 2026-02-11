package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chmt implements chmd {
    public static final String a = new String();
    public final ecjh b;
    public final eosd c;
    private final fcyh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chmt(ecjh ecjhVar, eosd eosdVar, fcyh fcyhVar) {
        ecjhVar.getClass();
        eosdVar.getClass();
        fcyhVar.getClass();
        this.b = ecjhVar;
        this.c = eosdVar;
        this.d = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chmd
    public final Object a(String str, String str2, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new chme(null, this, str, str2), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.chmd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        chmh chmhVar;
        if (fcxyVar instanceof chmh) {
            chmhVar = (chmh) fcxyVar;
            int i = chmhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chmhVar.c = i - Integer.MIN_VALUE;
            } else {
                chmhVar = new chmh(this, fcxyVar);
            }
        }
        Object objA = chmhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chmhVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            chmg chmgVar = new chmg(null, this);
            chmhVar.c = 1;
            objA = fdin.a(fcyhVarA, chmgVar, chmhVar);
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chmd
    public final Object c(fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new chmi(null, this), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chmd
    public final Object d(fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new chmk(null, this), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chmd
    public final Object e(String str, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new chmm(null, this, str), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chmd
    public final Object f(evvp evvpVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new chmp(null, this, evvpVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chmd
    public final Object g(String str, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new chmr(null, this, str), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
