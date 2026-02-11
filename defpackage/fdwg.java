package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdwg extends fdwa {
    public final fdau e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdwg(fdau fdauVar, fdpl fdplVar, fcyh fcyhVar, int i, int i2) {
        super(fdplVar, fcyhVar, i, i2);
        this.e = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    protected final fdvt c(fcyh fcyhVar, int i, int i2) {
        return new fdwg(this.e, this.d, fcyhVar, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdwa
    protected final Object g(fdpm fdpmVar, fcxy fcxyVar) {
        boolean z = fdkb.a;
        Object objA = fdjy.a(new fdwf(this, fdpmVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0007: CONSTRUCTOR (r7v0 fdau), (r8v0 fdpl), (wrap:fcyi:0x0000: SGET  A[WRAPPED] (LINE:2) fcyi.a fcyi), (-2 int), (1 int) A[MD:(fdau, fdpl, fcyh, int, int):void (m)] (LINE:2) call: fdwg.<init>(fdau, fdpl, fcyh, int, int):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ fdwg(fdau fdauVar, fdpl fdplVar) {
        this(fdauVar, fdplVar, fcyi.a, -2, 1);
    }
}
