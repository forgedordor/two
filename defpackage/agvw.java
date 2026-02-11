package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agvw implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agvw(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        agvv agvvVar;
        if (fcxyVar instanceof agvv) {
            agvvVar = (agvv) fcxyVar;
            int i = agvvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                agvvVar.b = i - Integer.MIN_VALUE;
            } else {
                agvvVar = new agvv(this, fcxyVar);
            }
        }
        Object obj2 = agvvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agvvVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            agvi agviVar = (agvi) obj;
            agviVar.getClass();
            agvvVar.b = 1;
            if (fdpmVar.fO((agvf) agviVar, agvvVar) == fcylVar) {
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
