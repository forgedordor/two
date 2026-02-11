package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dopb {
    private final doph a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dopb(doph dophVar) {
        this.a = dophVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dlsu dlsuVar, fcxy fcxyVar) throws Throwable {
        dooz doozVar;
        if (fcxyVar instanceof dooz) {
            doozVar = (dooz) fcxyVar;
            int i = doozVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                doozVar.c = i - Integer.MIN_VALUE;
            } else {
                doozVar = new dooz(this, fcxyVar);
            }
        }
        Object objA = doozVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = doozVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            doph dophVar = this.a;
            dopa dopaVar = new dopa(dlsuVar, null);
            doozVar.c = 1;
            objA = dophVar.a(dopaVar, doozVar);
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
