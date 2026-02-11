package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ammy {
    public final fdjx a;
    private final clhd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ammy(fdjx fdjxVar, clhd clhdVar) {
        fdjxVar.getClass();
        clhdVar.getClass();
        this.a = fdjxVar;
        this.b = clhdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        ammw ammwVar;
        if (fcxyVar instanceof ammw) {
            ammwVar = (ammw) fcxyVar;
            int i = ammwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ammwVar.c = i - Integer.MIN_VALUE;
            } else {
                ammwVar = new ammw(this, fcxyVar);
            }
        }
        Object objB = ammwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ammwVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            clhd clhdVar = this.b;
            ammwVar.c = 1;
            objB = clhdVar.b(ammwVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        return new ammv(((Number) objB).intValue());
    }
}
