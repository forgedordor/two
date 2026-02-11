package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dopo implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dopo(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dopn dopnVar;
        if (fcxyVar instanceof dopn) {
            dopnVar = (dopn) fcxyVar;
            int i = dopnVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dopnVar.b = i - Integer.MIN_VALUE;
            } else {
                dopnVar = new dopn(this, fcxyVar);
            }
        }
        Object obj2 = dopnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dopnVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (obj instanceof dook) {
                dopnVar.b = 1;
                if (fdpmVar.fO(obj, dopnVar) == fcylVar) {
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
