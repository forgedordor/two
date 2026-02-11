package defpackage;

import internal.J.N;
import org.chromium.base.JavaHandlerThread;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffxz implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ JavaHandlerThread b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffxz(JavaHandlerThread javaHandlerThread, long j) {
        this.a = j;
        this.b = javaHandlerThread;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.quit();
        N.MYwg$x8E(this.a);
    }
}
