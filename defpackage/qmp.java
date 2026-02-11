package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qmp implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qmp(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        qmo qmoVar;
        if (fcxyVar instanceof qmo) {
            qmoVar = (qmo) fcxyVar;
            int i = qmoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                qmoVar.b = i - Integer.MIN_VALUE;
            } else {
                qmoVar = new qmo(this, fcxyVar);
            }
        }
        Object obj2 = qmoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = qmoVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (obj instanceof qfz) {
                qmoVar.b = 1;
                if (fdpmVar.fO(obj, qmoVar) == fcylVar) {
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
