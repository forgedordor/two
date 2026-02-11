package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdln extends fdlx {
    private final fdap a;
    private final fdhw b = new fdhw(false, fdia.a);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdln(fdap fdapVar) {
        this.a = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlx
    public final void a(Throwable th) {
        if (this.b.a(false, true)) {
            this.a.invoke(th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlx
    public final boolean b() {
        return true;
    }
}
