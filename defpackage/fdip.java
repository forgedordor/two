package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdip implements fdiq {
    private final fdap a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdip(fdap fdapVar) {
        this.a = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdiq
    public final void b(Throwable th) {
        this.a.invoke(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CancelHandler.UserSupplied[" + fdkc.a(this.a) + "@" + fdkc.b(this) + "]";
    }
}
