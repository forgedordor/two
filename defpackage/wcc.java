package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wcc implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wcc(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wcb wcbVar;
        if (fcxyVar instanceof wcb) {
            wcbVar = (wcb) fcxyVar;
            int i = wcbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wcbVar.b = i - Integer.MIN_VALUE;
            } else {
                wcbVar = new wcb(this, fcxyVar);
            }
        }
        Object obj2 = wcbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wcbVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            wac wacVar = (wac) obj;
            boolean z = false;
            if ((wacVar instanceof wab) && ((wab) wacVar).o()) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            wcbVar.b = 1;
            if (fdpmVar.fO(boolValueOf, wcbVar) == fcylVar) {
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
