package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agkv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcsu fcsuVar, fcxy fcxyVar) throws Throwable {
        agku agkuVar;
        if (fcxyVar instanceof agku) {
            agkuVar = (agku) fcxyVar;
            int i = agkuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agkuVar.c = i - Integer.MIN_VALUE;
            } else {
                agkuVar = new agku(this, fcxyVar);
            }
        }
        Object objC = agkuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agkuVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            if (((Boolean) ((cczi) agkx.e.get()).e()).booleanValue()) {
                eiju eijuVarA = ((crkw) fcsuVar.b()).a();
                eijuVarA.getClass();
                agkuVar.c = 1;
                objC = fdxs.c(eijuVarA, agkuVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
