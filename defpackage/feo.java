package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class feo extends fcyz implements fdat {
    int a;
    final /* synthetic */ fes b;
    final /* synthetic */ fft c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public feo(fes fesVar, fft fftVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = fesVar;
        this.c = fftVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((feo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        if (defpackage.fdum.g((defpackage.fdum) r4, r2, r3) == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            throw new fcta();
        }
        fdap fdapVar = new fdap() { // from class: fem
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                ((Long) obj2).longValue();
                return fctx.a;
            }
        };
        this.a = 1;
        if (hos.b(fdapVar, this) != fcylVar) {
        }
        return fcylVar;
        fdue fdueVarA = this.b.a();
        if (fdueVarA == null) {
            return fctx.a;
        }
        fen fenVar = new fen(this.c);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new feo(this.b, this.c, fcxyVar);
    }
}
