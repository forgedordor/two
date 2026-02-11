package defpackage;

import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cfpj implements Closeable {
    final /* synthetic */ eiju a;
    final /* synthetic */ cfpk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfpj(cfpk cfpkVar, eiju eijuVar) {
        this.a = eijuVar;
        this.b = cfpkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        cfpk cfpkVar = this.b;
        synchronized (cfpkVar.b) {
            if (this.a == cfpkVar.h) {
                cfpkVar.h = null;
            }
        }
    }
}
