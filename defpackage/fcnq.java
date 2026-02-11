package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fcnq {
    private final fdae a;
    private final fdoa b = fdod.a(-1, 0, 6);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcnq(fdae fdaeVar) {
        this.a = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        fcnp fcnpVar;
        if (fcxyVar instanceof fcnp) {
            fcnpVar = (fcnp) fcxyVar;
            int i = fcnpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fcnpVar.c = i - Integer.MIN_VALUE;
            } else {
                fcnpVar = new fcnp(this, fcxyVar);
            }
        }
        Object obj = fcnpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fcnpVar.c;
        if (i2 != 0 && i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        while (!((Boolean) this.a.invoke()).booleanValue()) {
            fdoa fdoaVar = this.b;
            fcnpVar.c = 1;
            if (fdoaVar.i(fcnpVar) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() throws Throwable {
        Object objB = this.b.b(fctx.a);
        if (objB instanceof fdof) {
            Throwable thB = fdog.b(objB);
            if (thB != null) {
                throw thB;
            }
            throw new AssertionError("Should be impossible; a CONFLATED channel should never return false on offer");
        }
    }
}
