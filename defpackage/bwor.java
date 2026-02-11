package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public enum bwor implements evst {
    UNKNOWN_DECRYPT_STATE(0),
    UNTRUSTED_IDENTITY_KEY(1),
    UNTRUSTED_USER_ID(2),
    FAIL_TO_DECRYPT(3),
    DECRYPT_SUCCESS(4),
    UNRECOGNIZED(-1);

    private final int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    bwor(int i) {
        this.h = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.h;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.h);
    }
}
