package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class pkf extends RuntimeException {
    public final Throwable a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pkf(int i, Throwable th) {
        super(th);
        this.b = i;
        this.a = th;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.a;
    }
}
