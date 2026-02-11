package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdrp implements fdpm {
    final /* synthetic */ fdce a;
    final /* synthetic */ fdpm b;
    final /* synthetic */ fdat c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdrp(fdce fdceVar, fdpm fdpmVar, fdat fdatVar) {
        this.a = fdceVar;
        this.b = fdpmVar;
        this.c = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r8.fO(r7, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        if (r8.fO(r7, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdro fdroVar;
        if (fcxyVar instanceof fdro) {
            fdroVar = (fdro) fcxyVar;
            int i = fdroVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdroVar.d = i - Integer.MIN_VALUE;
            } else {
                fdroVar = new fdro(this, fcxyVar);
            }
        }
        Object objA = fdroVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = fdroVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            if (this.a.a) {
                fdpm fdpmVar = this.b;
                fdroVar.d = 1;
            } else {
                fdat fdatVar = this.c;
                fdroVar.a = obj;
                fdroVar.d = 2;
                objA = fdatVar.a(obj, fdroVar);
                if (objA != fcylVar) {
                    if (!((Boolean) objA).booleanValue()) {
                    }
                    return fctx.a;
                }
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                obj = fdroVar.a;
                fctl.b(objA);
                if (!((Boolean) objA).booleanValue()) {
                    this.a.a = true;
                    fdpm fdpmVar2 = this.b;
                    fdroVar.a = null;
                    fdroVar.d = 3;
                }
                return fctx.a;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        fctl.b(objA);
        return fctx.a;
    }
}
