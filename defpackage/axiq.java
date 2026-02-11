package defpackage;

import java.io.Closeable;
import java.util.concurrent.locks.Lock;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class axiq implements Closeable {
    Lock a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axiq(Lock lock) {
        if (lock.tryLock()) {
            this.a = lock;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Lock lock = this.a;
        if (lock != null) {
            this.a = null;
            lock.unlock();
        }
    }
}
