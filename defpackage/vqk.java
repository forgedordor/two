package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vqk implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vqk(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vqj vqjVar;
        if (fcxyVar instanceof vqj) {
            vqjVar = (vqj) fcxyVar;
            int i = vqjVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vqjVar.b = i - Integer.MIN_VALUE;
            } else {
                vqjVar = new vqj(this, fcxyVar);
            }
        }
        Object obj2 = vqjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vqjVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            aoer aoerVarH = ((ajlk) obj).h();
            vqjVar.b = 1;
            if (fdpmVar.fO(aoerVarH, vqjVar) == fcylVar) {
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
