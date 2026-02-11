package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcrr extends eooi {
    public final fbnh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcrr(fbnh fbnhVar) {
        this.a = fbnhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooi
    protected final String gu() {
        ejwf ejwfVarB = ejwg.b(this);
        ejwfVarB.b("clientCall", this.a);
        return ejwfVarB.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooi
    protected final void l() {
        this.a.c("GrpcFuture was cancelled", null);
    }
}
