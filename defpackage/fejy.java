package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fejy implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ fekg b;
    final /* synthetic */ fdjx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fejy(fdpm fdpmVar, fekg fekgVar, fdjx fdjxVar) {
        this.a = fdpmVar;
        this.b = fekgVar;
        this.c = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fejx fejxVar;
        if (fcxyVar instanceof fejx) {
            fejxVar = (fejx) fcxyVar;
            int i = fejxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fejxVar.b = i - Integer.MIN_VALUE;
            } else {
                fejxVar = new fejx(this, fcxyVar);
            }
        }
        Object obj2 = fejxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fejxVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            doec doecVar = (doec) obj;
            if (((Boolean) crbf.ba.e()).booleanValue() && (((Boolean) crbf.bd.e()).booleanValue() || ((aqab) this.b.c.b()).a())) {
                doec doecVar2 = doec.b;
                if (doecVar == doecVar2) {
                    auvw.k(this.c, null, null, new fekb(this.b, null), 3);
                }
                doecVar = doecVar2;
            }
            fejxVar.b = 1;
            if (fdpmVar.fO(doecVar, fejxVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
