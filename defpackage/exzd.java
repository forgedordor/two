package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum exzd implements evst {
    ERROR_RECOVERY_TYPE_UNSPECIFIED(0),
    ERROR_NO_RETRY(1),
    ERROR_RETRY_IMMEDIATE(2),
    ERROR_RETRY_REFRESH_REGISTRATION(3),
    ERROR_RETRY_NEEDS_REPROVISION(4),
    ERROR_RETRY_NEEDS_GROUP_RECREATION(5),
    ERROR_REMOVE_SELF_FROM_GROUP(6),
    ERROR_DESTINATION_NOT_TACHYGRAM(7),
    UNRECOGNIZED(-1);

    private final int k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    exzd(int i) {
        this.k = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.k;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.k);
    }
}
