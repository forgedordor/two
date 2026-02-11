package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum etsf implements evst {
    CONFIGURATION_TYPE_UNKNOWN(0),
    CONFIGURATION_TYPE_RCS_ONBOARDING_FLAGS(1),
    CONFIGURATION_TYPE_MESSAGES_XMS_CARRIER_CONFIG_FLAGS(2),
    CONFIGURATION_TYPE_RCS_UPI_POLICY_FLAGS(3),
    CONFIGURATION_TYPE_RENUMBERINGS_CONFIGURATION_WITH_VERSION(4),
    UNRECOGNIZED(-1);

    private final int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    etsf(int i) {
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
