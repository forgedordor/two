package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhwt {
    private final dhwf a;
    private final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhwt(dhwf dhwfVar, int i) {
        this.a = dhwfVar;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dhvz dhvzVar, fcxy fcxyVar) throws Throwable {
        dhws dhwsVar;
        if (fcxyVar instanceof dhws) {
            dhwsVar = (dhws) fcxyVar;
            int i = dhwsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhwsVar.c = i - Integer.MIN_VALUE;
            } else {
                dhwsVar = new dhws(this, fcxyVar);
            }
        }
        Object objB = dhwsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dhwsVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            dhwf dhwfVar = this.a;
            dhwsVar.c = 1;
            objB = dhwfVar.b(dhvzVar, dhwsVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        return new dhwy((dhwe) objB, this.a, this.b);
    }
}
