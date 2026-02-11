package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctlm implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctlm(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctll ctllVar;
        if (fcxyVar instanceof ctll) {
            ctllVar = (ctll) fcxyVar;
            int i = ctllVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctllVar.b = i - Integer.MIN_VALUE;
            } else {
                ctllVar = new ctll(this, fcxyVar);
            }
        }
        Object obj2 = ctllVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctllVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                ctllVar.b = 1;
                if (fdpmVar.fO(obj, ctllVar) == fcylVar) {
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
