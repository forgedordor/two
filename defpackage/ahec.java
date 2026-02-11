package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahec implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahec(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        aheb ahebVar;
        if (fcxyVar instanceof aheb) {
            ahebVar = (aheb) fcxyVar;
            int i = ahebVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahebVar.b = i - Integer.MIN_VALUE;
            } else {
                ahebVar = new aheb(this, fcxyVar);
            }
        }
        Object obj2 = ahebVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahebVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((aoer) obj) != null) {
                ahebVar.b = 1;
                if (fdpmVar.fO(obj, ahebVar) == fcylVar) {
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
