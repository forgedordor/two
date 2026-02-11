package org.chromium.net;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class QuicException extends NetworkException {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected QuicException(String str, Throwable th) {
        super(str, th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getConnectionCloseSource() {
        return 0;
    }

    public abstract int getQuicDetailedErrorCode();
}
