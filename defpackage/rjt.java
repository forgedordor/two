package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rjt implements ThreadFactory {
    final boolean a;
    private final String b;
    private final AtomicInteger c = new AtomicInteger();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rjt(String str, boolean z) {
        this.b = str;
        this.a = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        rjr rjrVar = new rjr(new rjs(this, runnable));
        rjrVar.setName("glide-" + this.b + "-thread-" + this.c.getAndIncrement());
        return rjrVar;
    }
}
