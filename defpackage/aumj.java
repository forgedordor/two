package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum aumj implements evst {
    ENCRYPTION_STATUS_UNSPECIFIED(0),
    ENCRYPTION_STATUS_ENCRYPTED(1),
    ENCRYPTION_STATUS_NOT_ENCRYPTED(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    aumj(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static aumj b(int i) {
        if (i == 0) {
            return ENCRYPTION_STATUS_UNSPECIFIED;
        }
        if (i == 1) {
            return ENCRYPTION_STATUS_ENCRYPTED;
        }
        if (i != 2) {
            return null;
        }
        return ENCRYPTION_STATUS_NOT_ENCRYPTED;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.d);
    }
}
