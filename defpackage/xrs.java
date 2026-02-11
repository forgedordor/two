package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xrs implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xrs(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xrr xrrVar;
        if (fcxyVar instanceof xrr) {
            xrrVar = (xrr) fcxyVar;
            int i = xrrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xrrVar.b = i - Integer.MIN_VALUE;
            } else {
                xrrVar = new xrr(this, fcxyVar);
            }
        }
        Object obj2 = xrrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xrrVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            akcy akcyVarG = ((ajlk) obj).g();
            Integer numB = akcyVarG != null ? akcyVarG.b() : null;
            xrrVar.b = 1;
            if (fdpmVar.fO(numB, xrrVar) == fcylVar) {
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
