package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdpb extends fdpg {
    private final fdat d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdpb(fdat fdatVar, fcyh fcyhVar, int i, int i2) {
        super(fdatVar, fcyhVar, i, i2);
        this.d = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpg, defpackage.fdvt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final Object b(fdos fdosVar, fcxy fcxyVar) throws Throwable {
        fdpa fdpaVar;
        if (fcxyVar instanceof fdpa) {
            fdpaVar = (fdpa) fcxyVar;
            int i = fdpaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdpaVar.c = i - Integer.MIN_VALUE;
            } else {
                fdpaVar = new fdpa(this, fcxyVar);
            }
        }
        Object obj = fdpaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdpaVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdpaVar.d = fdosVar;
            fdpaVar.c = 1;
            if (fdpg.g(this, fdosVar, fdpaVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdosVar = fdpaVar.d;
            fctl.b(obj);
        }
        if (fdosVar.b.f()) {
            return fctx.a;
        }
        throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpg, defpackage.fdvt
    protected final fdvt c(fcyh fcyhVar, int i, int i2) {
        return new fdpb(this.d, fcyhVar, i, i2);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0004: CONSTRUCTOR (r4v0 fdat), (wrap:fcyi:0x0000: SGET  A[WRAPPED] (LINE:2) fcyi.a fcyi), (-2 int), (1 int) A[MD:(fdat, fcyh, int, int):void (m)] (LINE:2) call: fdpb.<init>(fdat, fcyh, int, int):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ fdpb(fdat fdatVar) {
        this(fdatVar, fcyi.a, -2, 1);
    }
}
