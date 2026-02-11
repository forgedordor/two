package defpackage;

import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwws implements Closeable {
    private final ejvr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwws(ejvr ejvrVar) {
        this.a = ejvrVar;
        ejwl.m(!((Boolean) ejvrVar.apply(null)).booleanValue(), "database closed before starting work");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ejwl.m(!((Boolean) this.a.apply(null)).booleanValue(), "database closed while doing work");
    }
}
