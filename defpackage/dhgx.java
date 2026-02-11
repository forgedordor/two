package defpackage;

import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dhgx {
    public Map a;
    public final CountDownLatch b = new CountDownLatch(1);
    public volatile boolean c = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(boolean z) {
        this.c = z;
        this.b.countDown();
    }
}
