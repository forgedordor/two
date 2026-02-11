package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxwz implements Runnable {
    final /* synthetic */ dxjh a;
    final /* synthetic */ int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxwz(dxjh dxjhVar, int i) {
        this.a = dxjhVar;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.a();
        ((eksl) ((eksl) dxxa.a.h()).h("com/google/android/libraries/notifications/platform/tiktok/executor/GnpExecutorApiImpl$2", "run", 128, "GnpExecutorApiImpl.java")).r("Finished Broadcast execution [%d].", this.b);
    }
}
