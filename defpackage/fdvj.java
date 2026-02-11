package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdvj implements fdpm {
    private final fdpm a;
    private final fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdvj(fdpm fdpmVar, fdat fdatVar) {
        this.a = fdpmVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:0x0020 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (((defpackage.fdvj) r7).b(r0) == r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [fdxb] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        fdvi fdviVar;
        fdxb fdxbVar;
        if (fcxyVar instanceof fdvi) {
            fdviVar = (fdvi) fcxyVar;
            int i = fdviVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdviVar.c = i - Integer.MIN_VALUE;
            } else {
                fdviVar = new fdvi(this, fcxyVar);
            }
        }
        Object obj = fdviVar.a;
        fcyl fcylVar = fcyl.a;
        ?? r2 = fdviVar.c;
        try {
            if (r2 == 0) {
                fctl.b(obj);
                fdxbVar = new fdxb(this.a, fdviVar.u());
                fdat fdatVar = this.b;
                fdviVar.d = fdxbVar;
                fdviVar.c = 1;
                if (fdatVar.a(fdxbVar, fdviVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (r2 != 1) {
                if (r2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return fctx.a;
            }
            fdxbVar = fdviVar.d;
            fctl.b(obj);
            fdxbVar.f();
            fdpm fdpmVar = this.a;
            r2 = fdpmVar instanceof fdvj;
            if (r2 != 0) {
                fdviVar.d = null;
                fdviVar.c = 2;
            }
            return fctx.a;
        } catch (Throwable th) {
            r2.f();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final Object fO(Object obj, fcxy fcxyVar) {
        return this.a.fO(obj, fcxyVar);
    }
}
