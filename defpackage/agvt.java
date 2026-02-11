package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agvt implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agvt(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        agvs agvsVar;
        if (fcxyVar instanceof agvs) {
            agvsVar = (agvs) fcxyVar;
            int i = agvsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                agvsVar.b = i - Integer.MIN_VALUE;
            } else {
                agvsVar = new agvs(this, fcxyVar);
            }
        }
        Object obj2 = agvsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agvsVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((agvi) obj) instanceof agvf) {
                agvsVar.b = 1;
                if (fdpmVar.fO(obj, agvsVar) == fcylVar) {
                    return fcylVar;
                }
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
