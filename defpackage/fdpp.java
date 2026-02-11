package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdpp implements fdpl {
    final /* synthetic */ fdap a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdpp(fdap fdapVar) {
        this.a = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r6.fO(r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdpo fdpoVar;
        fdpm fdpmVar2;
        if (fcxyVar instanceof fdpo) {
            fdpoVar = (fdpo) fcxyVar;
            int i = fdpoVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdpoVar.b = i - Integer.MIN_VALUE;
            } else {
                fdpoVar = new fdpo(this, fcxyVar);
            }
        }
        Object objInvoke = fdpoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdpoVar.b;
        if (i2 == 0) {
            fctl.b(objInvoke);
            fdap fdapVar = this.a;
            fdpoVar.d = fdpmVar;
            fdpoVar.b = 1;
            objInvoke = fdapVar.invoke(fdpoVar);
            fdpmVar2 = fdpmVar;
            if (objInvoke != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objInvoke);
            return fctx.a;
        }
        Object obj = fdpoVar.d;
        fctl.b(objInvoke);
        fdpmVar2 = obj;
        fdpoVar.d = null;
        fdpoVar.b = 2;
    }
}
