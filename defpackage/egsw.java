package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egsw extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egsw() {
        super("Worker is not an account worker, or lost its tag!");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public egsw(Throwable th) {
        super("Account was no longer valid when task executed.", th);
    }
}
