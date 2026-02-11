package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcca implements Runnable {
    final /* synthetic */ fccd a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcca(fccd fccdVar) {
        this.a = fccdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        ejwl.m(((fcga) this.a.f).a.B.get(), "Channel must have been shut down");
    }
}
