package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdxb extends fcyv implements fdpm, fcyw {
    public final fdpm a;
    public final fcyh b;
    public final int c;
    private fcyh d;
    private fcxy e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdxb(fdpm fdpmVar, fcyh fcyhVar) {
        super(fdwx.a, fcyi.a);
        this.a = fdpmVar;
        this.b = fcyhVar;
        this.c = ((Number) fcyhVar.fold(0, new fdat() { // from class: fdxa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            }
        })).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    protected final Object b(Object obj) {
        Throwable thC = fctk.c(obj);
        if (thC != null) {
            this.d = new fdwp(thC, u());
        }
        fcxy fcxyVar = this.e;
        if (fcxyVar != null) {
            fcxyVar.w(obj);
        }
        return fcyl.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt, defpackage.fcyw
    public final fcyw dJ() {
        fcxy fcxyVar = this.e;
        if (fcxyVar instanceof fcyw) {
            return (fcyw) fcxyVar;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyv, defpackage.fcyt
    public final void f() {
        super.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final Object fO(Object obj, fcxy fcxyVar) {
        try {
            fcyh fcyhVarU = fcxyVar.u();
            fdlw.f(fcyhVarU);
            fcyh fcyhVar = this.d;
            if (fcyhVar != fcyhVarU) {
                if (fcyhVar instanceof fdwp) {
                    throw new IllegalStateException(fdgn.b("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((fdwp) fcyhVar).a + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            "));
                }
                if (((Number) fcyhVarU.fold(0, new fdat() { // from class: fdxe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
                    @Override // defpackage.fdat
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object a(Object obj2, Object obj3) {
                        int iIntValue = ((Integer) obj2).intValue();
                        fcyf fcyfVar = (fcyf) obj3;
                        fcyg<?> key = fcyfVar.getKey();
                        fcyf fcyfVar2 = this.a.b.get(key);
                        if (key != fdlr.c) {
                            iIntValue = fcyfVar != fcyfVar2 ? Integer.MIN_VALUE : iIntValue + 1;
                        } else {
                            fdlr fdlrVar = (fdlr) fcyfVar2;
                            fcyfVar.getClass();
                            fdlr fdlrVarC = (fdlr) fcyfVar;
                            while (true) {
                                if (fdlrVarC == null) {
                                    fdlrVarC = null;
                                    break;
                                }
                                if (fdlrVarC == fdlrVar || !(fdlrVarC instanceof fdze)) {
                                    break;
                                }
                                fdiz fdizVarI = ((fdze) fdlrVarC).I();
                                fdlrVarC = fdizVarI != null ? fdizVarI.c() : null;
                            }
                            if (fdlrVarC != fdlrVar) {
                                throw new IllegalStateException(a.j(fdlrVar, fdlrVarC, "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of ", ", expected child of ", ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'"));
                            }
                            if (fdlrVar != null) {
                            }
                        }
                        return Integer.valueOf(iIntValue);
                    }
                })).intValue() != this.c) {
                    throw new IllegalStateException("Flow invariant is violated:\n\t\tFlow was collected in " + this.b + ",\n\t\tbut emission happened in " + fcyhVarU + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead");
                }
                this.d = fcyhVarU;
            }
            this.e = fcxyVar;
            fdau fdauVar = fdxd.a;
            fdpm fdpmVar = this.a;
            fdpmVar.getClass();
            Object objA = fdauVar.a(fdpmVar, obj, this);
            fcyl fcylVar = fcyl.a;
            if (!fdbq.f(objA, fcylVar)) {
                this.e = null;
            }
            if (objA == fcylVar) {
                fcxyVar.getClass();
            }
            return objA == fcylVar ? objA : fctx.a;
        } catch (Throwable th) {
            this.d = new fdwp(th, fcxyVar.u());
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyv, defpackage.fcxy
    public final fcyh u() {
        fcyh fcyhVar = this.d;
        return fcyhVar == null ? fcyi.a : fcyhVar;
    }

    @Override // defpackage.fcyt, defpackage.fcyw
    public final void dK() {
    }
}
