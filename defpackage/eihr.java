package defpackage;

import java.io.Closeable;
import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eihr implements Closeable {
    private final long a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eihr(long j) {
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        HashMap map = eiid.b;
        synchronized (map) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ecem.d(new Runnable() { // from class: eihq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a();
            }
        }, 5000L);
    }
}
