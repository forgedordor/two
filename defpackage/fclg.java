package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fclg implements Runnable {
    private final fbnz a;
    private final Throwable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fclg(fbnz fbnzVar, Throwable th) {
        this.a = fbnzVar;
        this.b = th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.j(this.b);
    }
}
