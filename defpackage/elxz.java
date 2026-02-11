package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum elxz implements evst {
    UNKNOWN(0),
    SENDERS_IDENTITY_INCORRECT(1),
    IDENTITY_VERIFICATION_RETRY_LIMIT_REACHED(2),
    SENDERS_USER_ID_INCORRECT(3),
    TACHYON_DOWNLOAD_FAILED(4),
    OTHER_EXCEPTION(5),
    SUCCESS(6),
    SENDERS_USER_ID_EMPTY(7);

    public final int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    elxz(int i) {
        this.i = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.i);
    }
}
