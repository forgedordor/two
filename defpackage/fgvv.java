package defpackage;

import android.util.Log;
import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fgvv implements Closeable {
    private static final String b = "fgvv";
    public final long a;
    private boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fgvv(long j) {
        if (j == 0) {
            throw new IllegalArgumentException("Failed to load C++ pointer from JNI");
        }
        this.a = j;
    }

    protected abstract void a(long j);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.c) {
            return;
        }
        a(this.a);
        this.c = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void finalize() throws Throwable {
        try {
            if (!this.c) {
                Log.w(b, "Closing an already closed native lib");
                close();
            }
        } finally {
            super.finalize();
        }
    }
}
