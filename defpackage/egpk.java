package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egpk implements Runnable {
    private final Runnable a;
    private boolean b = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egpk(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void a() {
        ecem.c();
        this.b = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        ecem.c();
        if (this.b) {
            return;
        }
        this.a.run();
    }
}
