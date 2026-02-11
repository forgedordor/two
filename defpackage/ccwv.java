package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccwv implements ccwp {
    private final fdjx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccwv(fdjx fdjxVar, fcyh fcyhVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        this.a = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccwp
    public final Object a(amgc amgcVar, fcxy fcxyVar) {
        return fdil.c(this.a, null, new ccwr(amgcVar, null), 3).c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ccwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, amgc amgcVar, fcxy fcxyVar) throws Throwable {
        ccws ccwsVar;
        if (fcxyVar instanceof ccws) {
            ccwsVar = (ccws) fcxyVar;
            int i = ccwsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccwsVar.c = i - Integer.MIN_VALUE;
            } else {
                ccwsVar = new ccws(this, fcxyVar);
            }
        }
        Object objC = ccwsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccwsVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarC = auvw.c(this.a, fcyi.a, fdjz.a, new ccwu(amgcVar, str, null));
            ccwsVar.c = 1;
            objC = fdxs.c(eijuVarC, ccwsVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
