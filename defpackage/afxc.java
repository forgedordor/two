package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afxc implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afxc(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afxb afxbVar;
        if (fcxyVar instanceof afxb) {
            afxbVar = (afxb) fcxyVar;
            int i = afxbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afxbVar.b = i - Integer.MIN_VALUE;
            } else {
                afxbVar = new afxb(this, fcxyVar);
            }
        }
        Object obj2 = afxbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afxbVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                afxbVar.b = 1;
                if (fdpmVar.fO(obj, afxbVar) == fcylVar) {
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
