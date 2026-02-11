package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffzv implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ ffzy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffzv(ffzy ffzyVar, long j) {
        this.a = j;
        this.b = ffzyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.mObserver.onNetworkSoonToDisconnect(this.a);
    }
}
