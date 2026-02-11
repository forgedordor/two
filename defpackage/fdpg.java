package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class fdpg extends fdvt {
    private final fdat d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdpg(fdat fdatVar, fcyh fcyhVar, int i, int i2) {
        super(fcyhVar, i, i2);
        this.d = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object g(fdpg fdpgVar, fdos fdosVar, fcxy fcxyVar) {
        Object objA = fdpgVar.d.a(fdosVar, fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    protected Object b(fdos fdosVar, fcxy fcxyVar) {
        return g(this, fdosVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    protected fdvt c(fcyh fcyhVar, int i, int i2) {
        return new fdpg(this.d, fcyhVar, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvt
    public final String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0004: CONSTRUCTOR (r4v0 fdat), (wrap:fcyi:0x0000: SGET  A[WRAPPED] (LINE:2) fcyi.a fcyi), (-2 int), (1 int) A[MD:(fdat, fcyh, int, int):void (m)] (LINE:2) call: fdpg.<init>(fdat, fcyh, int, int):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ fdpg(fdat fdatVar) {
        this(fdatVar, fcyi.a, -2, 1);
    }
}
