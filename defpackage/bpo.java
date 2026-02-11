package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bpo implements Runnable {
    final /* synthetic */ Runnable a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bpo(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
    }
}
