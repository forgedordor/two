package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecfy extends RuntimeException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecfy() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ecfy(byte[] bArr) {
        super("The caller is trying to acquire a lease on too much data.");
    }

    public ecfy(Throwable th) {
        super(th);
    }
}
