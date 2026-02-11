package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdry implements fdpm {
    final /* synthetic */ fdat a;
    final /* synthetic */ fdpm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdry(fdat fdatVar, fdpm fdpmVar) {
        this.a = fdatVar;
        this.b = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r7.fO(r6, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdrx fdrxVar;
        if (fcxyVar instanceof fdrx) {
            fdrxVar = (fdrx) fcxyVar;
            int i = fdrxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdrxVar.b = i - Integer.MIN_VALUE;
            } else {
                fdrxVar = new fdrx(this, fcxyVar);
            }
        }
        Object objA = fdrxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdrxVar.b;
        if (i2 == 0) {
            fctl.b(objA);
            fdat fdatVar = this.a;
            fdrxVar.d = obj;
            fdrxVar.b = 1;
            objA = fdatVar.a(obj, fdrxVar);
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
        obj = fdrxVar.d;
        fctl.b(objA);
        if (!((Boolean) objA).booleanValue()) {
            throw new fdvn(this);
        }
        fdpm fdpmVar = this.b;
        fdrxVar.d = null;
        fdrxVar.b = 2;
    }
}
