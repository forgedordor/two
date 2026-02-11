package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bmgh implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bmgh(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x0038 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:37:? */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006e, code lost:
    
        if (r7.fO(r2, r0) != r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        bmgg bmggVar;
        Throwable th;
        ?? r7;
        Object objA;
        fdpm fdpmVar;
        if (fcxyVar instanceof bmgg) {
            bmggVar = (bmgg) fcxyVar;
            int i = bmggVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                bmggVar.b = i - Integer.MIN_VALUE;
            } else {
                bmggVar = new bmgg(this, fcxyVar);
            }
        }
        Object obj2 = bmggVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bmggVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            try {
                eiju eijuVarX = ((dqwl) obj).x();
                eijuVarX.getClass();
                bmggVar.c = fdpmVar2;
                bmggVar.b = 1;
                Object objC = fdxs.c(eijuVarX, bmggVar);
                if (objC != fcylVar) {
                    obj2 = objC;
                    r7 = fdpmVar2;
                }
            } catch (Throwable th2) {
                th = th2;
                r7 = fdpmVar2;
                objA = fctl.a(th);
                fdpmVar = r7;
                fctk fctkVar = new fctk(objA);
                bmggVar.c = null;
                bmggVar.b = 2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        r7 = bmggVar.c;
        try {
            fctl.b(obj2);
            r7 = r7;
        } catch (Throwable th3) {
            th = th3;
            objA = fctl.a(th);
            fdpmVar = r7;
            fctk fctkVar2 = new fctk(objA);
            bmggVar.c = null;
            bmggVar.b = 2;
        }
        objA = (ekgb) obj2;
        fdpmVar = r7;
        fctk fctkVar22 = new fctk(objA);
        bmggVar.c = null;
        bmggVar.b = 2;
    }
}
