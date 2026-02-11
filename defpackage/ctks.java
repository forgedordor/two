package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctks implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctku b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctks(fdpm fdpmVar, ctku ctkuVar) {
        this.a = fdpmVar;
        this.b = ctkuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctkr ctkrVar;
        if (fcxyVar instanceof ctkr) {
            ctkrVar = (ctkr) fcxyVar;
            int i = ctkrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctkrVar.b = i - Integer.MIN_VALUE;
            } else {
                ctkrVar = new ctkr(this, fcxyVar);
            }
        }
        Object obj2 = ctkrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctkrVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ctlz ctlzVarF = this.b.f((cudx) obj);
            ctkrVar.b = 1;
            if (fdpmVar.fO(ctlzVarF, ctkrVar) == fcylVar) {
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
