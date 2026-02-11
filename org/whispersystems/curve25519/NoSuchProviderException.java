package org.whispersystems.curve25519;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class NoSuchProviderException extends RuntimeException {
    private final Throwable nested;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public NoSuchProviderException(String str) {
        super(str);
        this.nested = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Throwable getNested() {
        return this.nested;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public NoSuchProviderException(Throwable th) {
        this.nested = th;
    }
}
