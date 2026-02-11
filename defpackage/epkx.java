package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum epkx implements evst {
    ETOUFFEE_STATUS_UNKNOWN(0),
    UNENCRYPTED(1),
    ENCRYPTED(2),
    CAN_FALLBACK(3),
    UNRECOGNIZED(-1);

    private final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    epkx(int i) {
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.g;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.g);
    }
}
