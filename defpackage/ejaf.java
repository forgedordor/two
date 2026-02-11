package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejaf implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejaf(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ejae ejaeVar;
        if (fcxyVar instanceof ejae) {
            ejaeVar = (ejae) fcxyVar;
            int i = ejaeVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ejaeVar.b = i - Integer.MIN_VALUE;
            } else {
                ejaeVar = new ejae(this, fcxyVar);
            }
        }
        Object obj2 = ejaeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ejaeVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ejaeVar.b = 1;
            if (fdpmVar.fO(obj, ejaeVar) == fcylVar) {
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
