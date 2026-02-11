package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewfp implements evst {
    TYPE_UNSPECIFIED(0),
    SEND_KEEPALIVE(1),
    REQUEST_RECONFIGURATION(2),
    RESET_PROVISIONING_ENGINE(3),
    UNRECOGNIZED(-1);

    private final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewfp(int i) {
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ewfp b(int i) {
        if (i == 0) {
            return TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return SEND_KEEPALIVE;
        }
        if (i == 2) {
            return REQUEST_RECONFIGURATION;
        }
        if (i != 3) {
            return null;
        }
        return RESET_PROVISIONING_ENGINE;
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
