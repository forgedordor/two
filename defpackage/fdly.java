package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdly extends fdiu {
    private final fdme f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdly(fcxy fcxyVar, fdme fdmeVar) {
        super(fcxyVar, 1);
        this.f = fdmeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdiu
    protected final String q() {
        return "AwaitContinuation";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdiu
    public final Throwable r(fdlr fdlrVar) {
        Throwable thD;
        Object objE = this.f.E();
        return (!(objE instanceof fdma) || (thD = ((fdma) objE).d()) == null) ? objE instanceof fdjg ? ((fdjg) objE).b : fdlrVar.p() : thD;
    }
}
