package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lmu implements lmg {
    private final feav a = new feaz();
    private final ljp b = new ljp();
    private final fdpl c = new fdui(new lmt(null));

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:31:0x0020 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r7 == r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0, types: [fdap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [feav] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [feav] */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.lmg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        lmr lmrVar;
        fdap fdapVar2;
        feav feavVar;
        if (fcxyVar instanceof lmr) {
            lmrVar = (lmr) fcxyVar;
            int i = lmrVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                lmrVar.d = i - Integer.MIN_VALUE;
            } else {
                lmrVar = new lmr(this, fcxyVar);
            }
        }
        Object objInvoke = lmrVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = lmrVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objInvoke);
                feav feavVar2 = this.a;
                lmrVar.a = fdapVar;
                lmrVar.e = (feaz) feavVar2;
                lmrVar.d = 1;
                if (feavVar2.b(lmrVar) != fcylVar) {
                    fdapVar2 = fdapVar;
                    feavVar = feavVar2;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feav feavVar3 = (feav) lmrVar.a;
                fctl.b(objInvoke);
                fdapVar = feavVar3;
                return objInvoke;
            }
            feaz feazVar = lmrVar.e;
            fdapVar2 = (fdap) lmrVar.a;
            fctl.b(objInvoke);
            feavVar = feazVar;
            lmrVar.a = feavVar;
            lmrVar.e = null;
            lmrVar.d = 2;
            objInvoke = fdapVar2.invoke(lmrVar);
            fdapVar = feavVar;
        } finally {
            fdapVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.lmg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fdat fdatVar, fcxy fcxyVar) throws Throwable {
        lms lmsVar;
        feav feavVar;
        Throwable th;
        boolean z;
        if (fcxyVar instanceof lms) {
            lmsVar = (lms) fcxyVar;
            int i = lmsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                lmsVar.d = i - Integer.MIN_VALUE;
            } else {
                lmsVar = new lms(this, fcxyVar);
            }
        }
        Object obj = lmsVar.b;
        Object obj2 = fcyl.a;
        int i2 = lmsVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = lmsVar.a;
            feavVar = lmsVar.e;
            try {
                fctl.b(obj);
                if (z) {
                    feavVar.d();
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                }
                throw th;
            }
        }
        fctl.b(obj);
        feav feavVar2 = this.a;
        boolean zC = feavVar2.c();
        try {
            Object objValueOf = Boolean.valueOf(zC);
            lmsVar.e = (feaz) feavVar2;
            lmsVar.a = zC;
            lmsVar.d = 1;
            Object objA = fdatVar.a(objValueOf, lmsVar);
            if (objA == obj2) {
                return obj2;
            }
            feavVar = feavVar2;
            obj = objA;
            z = zC;
            if (z) {
            }
            return obj;
        } catch (Throwable th3) {
            feavVar = feavVar2;
            th = th3;
            z = zC;
            if (z) {
                feavVar.d();
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lmg
    public final fdpl c() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lmg
    public final Object d() {
        return new Integer(this.b.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lmg
    public final Object e() {
        return new Integer(this.b.a.incrementAndGet());
    }
}
