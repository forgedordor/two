package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iqt {
    public iqy a;
    public iqy b;
    public fdae c = new iqq(this);
    public fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a(long j, long j2, int i) {
        iqp iqpVarC = c();
        if (iqpVarC != null) {
            return iqpVarC.a(j, j2, i);
        }
        return 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long b(long j, int i) {
        iqp iqpVarC = c();
        if (iqpVarC != null) {
            return iqpVarC.b(j, i);
        }
        return 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final iqp c() {
        iqy iqyVar = this.a;
        if (iqyVar != null) {
            return iqyVar.f();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        if (r14 != r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (r14 != r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(long j, long j2, fcxy fcxyVar) throws Throwable {
        iqr iqrVar;
        long j3;
        if (fcxyVar instanceof iqr) {
            iqrVar = (iqr) fcxyVar;
            int i = iqrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                iqrVar.c = i - Integer.MIN_VALUE;
            } else {
                iqrVar = new iqr(this, fcxyVar);
            }
        }
        iqr iqrVar2 = iqrVar;
        Object objC = iqrVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = iqrVar2.c;
        if (i2 == 0) {
            fctl.b(objC);
            j3 = 0;
            if (c() == null) {
                iqy iqyVar = this.b;
                if (iqyVar != null) {
                    iqrVar2.c = 1;
                    objC = iqyVar.c(j, j2, iqrVar2);
                }
            } else {
                iqp iqpVarC = c();
                if (iqpVarC != null) {
                    iqrVar2.c = 2;
                    objC = iqpVarC.c(j, j2, iqrVar2);
                } else {
                    j3 = 0;
                }
            }
        } else if (i2 == 1) {
            fctl.b(objC);
            j3 = ((kjo) objC).a;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            j3 = ((kjo) objC).a;
        }
        return new kjo(j3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(long j, fcxy fcxyVar) throws Throwable {
        iqs iqsVar;
        long j2;
        if (fcxyVar instanceof iqs) {
            iqsVar = (iqs) fcxyVar;
            int i = iqsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                iqsVar.c = i - Integer.MIN_VALUE;
            } else {
                iqsVar = new iqs(this, fcxyVar);
            }
        }
        Object objD = iqsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = iqsVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            iqp iqpVarC = c();
            if (iqpVarC == null) {
                j2 = 0;
                return new kjo(j2);
            }
            iqsVar.c = 1;
            objD = iqpVarC.d(j, iqsVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        j2 = ((kjo) objD).a;
        return new kjo(j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdjx f() {
        fdjx fdjxVar = (fdjx) this.c.invoke();
        if (fdjxVar != null) {
            return fdjxVar;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }
}
