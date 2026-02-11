package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhxx extends dhxr {
    public final ecjh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhxx(ecjh ecjhVar) {
        this.a = ecjhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dhxr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final Object i(fcxy fcxyVar) throws Throwable {
        dhxs dhxsVar;
        if (fcxyVar instanceof dhxs) {
            dhxsVar = (dhxs) fcxyVar;
            int i = dhxsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxsVar.c = i - Integer.MIN_VALUE;
            } else {
                dhxsVar = new dhxs(this, fcxyVar);
            }
        }
        Object objA = dhxsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhxsVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            dhxt dhxtVar = new dhxt(this, null);
            dhxsVar.c = 1;
            objA = fdjy.a(dhxtVar, dhxsVar);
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
    @Override // defpackage.dhxr
    protected final Object p(fdap fdapVar, fcxy fcxyVar) {
        Object objA = fdjy.a(new dhxw(this, fdapVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
