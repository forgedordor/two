package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdkt implements fdiq {
    private final fdks a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdkt(fdks fdksVar) {
        this.a = fdksVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdiq
    public final void b(Throwable th) {
        this.a.hz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DisposeOnCancel[" + this.a + "]";
    }
}
