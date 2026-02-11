package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdwb extends fdwa {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdwb(fdpl fdplVar, fcyh fcyhVar, int i, int i2) {
        super(fdplVar, fcyhVar, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    protected final fdvt c(fcyh fcyhVar, int i, int i2) {
        return new fdwb(this.d, fcyhVar, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    public final fdpl f() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdwa
    protected final Object g(fdpm fdpmVar, fcxy fcxyVar) {
        Object objA = this.d.a(fdpmVar, fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0010: CONSTRUCTOR 
      (r2v0 fdpl)
      (wrap:fcyh:?: TERNARY null = ((wrap:int:0x0000: ARITH (r6v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:fcyh:0x0004: SGET  A[WRAPPED] (LINE:2) fcyi.a fcyi) : (r3v0 fcyh))
      (wrap:int:?: TERNARY null = ((wrap:int:0x0006: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (-3 int) : (r4v0 int))
      (wrap:int:?: TERNARY null = ((wrap:int:0x000b: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (1 int) : (r5v0 int))
     A[MD:(fdpl, fcyh, int, int):void (m)] (LINE:2) call: fdwa.<init>(fdpl, fcyh, int, int):void type: SUPER */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ fdwb(fdpl fdplVar, fcyh fcyhVar, int i, int i2, int i3) {
        super(fdplVar, (i3 & 2) != 0 ? fcyi.a : fcyhVar, (i3 & 4) != 0 ? -3 : i, (i3 & 8) != 0 ? 1 : i2);
    }
}
