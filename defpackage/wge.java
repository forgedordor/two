package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wge implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wge(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wgd wgdVar;
        if (fcxyVar instanceof wgd) {
            wgdVar = (wgd) fcxyVar;
            int i = wgdVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wgdVar.b = i - Integer.MIN_VALUE;
            } else {
                wgdVar = new wgd(this, fcxyVar);
            }
        }
        Object obj2 = wgdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wgdVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((ekgb) obj).isEmpty());
            wgdVar.b = 1;
            if (fdpmVar.fO(boolValueOf, wgdVar) == fcylVar) {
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
