package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffzx implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ ffzy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffzx(ffzy ffzyVar, int i) {
        this.a = i;
        this.b = ffzyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.mObserver.onConnectionTypeChanged(this.a);
    }
}
