package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class eaef implements Runnable {
    final /* synthetic */ Runnable a;
    final /* synthetic */ eosd b;
    final /* synthetic */ long c;
    final /* synthetic */ TimeUnit d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eaef(Runnable runnable, eosd eosdVar, long j, TimeUnit timeUnit) {
        this.a = runnable;
        this.b = eosdVar;
        this.c = j;
        this.d = timeUnit;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.run();
        eadw.a(this.b.schedule(this, this.c, this.d));
    }
}
