package defpackage;

import android.os.Trace;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ddua implements AutoCloseable {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddua(String str) {
        Trace.beginSection(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        Trace.endSection();
    }
}
