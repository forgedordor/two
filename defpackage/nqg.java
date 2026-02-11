package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nqg extends nod {
    private final long a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nqg(nns nnsVar, long j) {
        super(nnsVar);
        mee.a(((nni) nnsVar).b >= j);
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nod, defpackage.nns
    public final long d() {
        return super.d() - this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nod, defpackage.nns
    public final long e() {
        return super.e() - this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nod, defpackage.nns
    public final long f() {
        return super.f() - this.a;
    }
}
