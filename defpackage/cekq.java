package defpackage;

import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cekq implements Closeable {
    final /* synthetic */ ceku a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cekq(ceku cekuVar) {
        this.a = cekuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ceku cekuVar = this.a;
        synchronized (cekuVar) {
            cekuVar.x = null;
        }
    }
}
