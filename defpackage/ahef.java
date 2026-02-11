package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahef implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahef(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ahee aheeVar;
        if (fcxyVar instanceof ahee) {
            aheeVar = (ahee) fcxyVar;
            int i = aheeVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aheeVar.b = i - Integer.MIN_VALUE;
            } else {
                aheeVar = new ahee(this, fcxyVar);
            }
        }
        Object obj2 = aheeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aheeVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            aoer aoerVar = (aoer) obj;
            if (aoerVar == null) {
                throw new IllegalStateException("Required value was null.");
            }
            aheeVar.b = 1;
            if (fdpmVar.fO(aoerVar, aheeVar) == fcylVar) {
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
