package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dqwk implements AutoCloseable {
    final long a = Thread.currentThread().getId();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        if (Thread.currentThread().getId() != this.a) {
            throw new IllegalStateException("thread state change disallowed here");
        }
    }
}
