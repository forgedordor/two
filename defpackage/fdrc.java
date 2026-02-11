package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdrc implements fdpl {
    final /* synthetic */ fdpl a;
    final /* synthetic */ fdau b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdrc(fdpl fdplVar, fdau fdauVar) {
        this.a = fdplVar;
        this.b = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r2.a(r6, r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdrb fdrbVar;
        Object obj;
        if (fcxyVar instanceof fdrb) {
            fdrbVar = (fdrb) fcxyVar;
            int i = fdrbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdrbVar.b = i - Integer.MIN_VALUE;
            } else {
                fdrbVar = new fdrb(this, fcxyVar);
            }
        }
        Object objA = fdrbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdrbVar.b;
        if (i2 == 0) {
            fctl.b(objA);
            fdpl fdplVar = this.a;
            fdrbVar.d = fdpmVar;
            fdrbVar.b = 1;
            objA = fdrj.a(fdplVar, fdpmVar, fdrbVar);
            obj = fdpmVar;
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return fctx.a;
        }
        Object obj2 = fdrbVar.d;
        fctl.b(objA);
        obj = obj2;
        Throwable th = (Throwable) objA;
        if (th != null) {
            fdau fdauVar = this.b;
            fdrbVar.d = null;
            fdrbVar.b = 2;
        }
        return fctx.a;
    }
}
