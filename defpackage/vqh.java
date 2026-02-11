package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vqh implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vqh(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vqg vqgVar;
        if (fcxyVar instanceof vqg) {
            vqgVar = (vqg) fcxyVar;
            int i = vqgVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vqgVar.b = i - Integer.MIN_VALUE;
            } else {
                vqgVar = new vqg(this, fcxyVar);
            }
        }
        Object obj2 = vqgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vqgVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (!((ajlk) obj).z()) {
                vqgVar.b = 1;
                if (fdpmVar.fO(obj, vqgVar) == fcylVar) {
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
