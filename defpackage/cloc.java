package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public enum cloc implements evst {
    SESSION_STATUS_UNKNOWN(0),
    SESSION_STATUS_OFF(1),
    SESSION_STATUS_DEMO(2),
    SESSION_STATUS_NON_EMERGENCY(3),
    SESSION_STATUS_EMERGENCY(4),
    SESSION_STATUS_DISABLING(5),
    SESSION_STATUS_ENDING_EMERGENCY(6),
    SESSION_STATUS_NON_STARGATE_SESSION(7),
    UNRECOGNIZED(-1);

    private final int k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cloc(int i) {
        this.k = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cloc b(int i) {
        switch (i) {
            case 0:
                return SESSION_STATUS_UNKNOWN;
            case 1:
                return SESSION_STATUS_OFF;
            case 2:
                return SESSION_STATUS_DEMO;
            case 3:
                return SESSION_STATUS_NON_EMERGENCY;
            case 4:
                return SESSION_STATUS_EMERGENCY;
            case 5:
                return SESSION_STATUS_DISABLING;
            case 6:
                return SESSION_STATUS_ENDING_EMERGENCY;
            case 7:
                return SESSION_STATUS_NON_STARGATE_SESSION;
            default:
                return null;
        }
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
