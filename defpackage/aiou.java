package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public enum aiou implements evst {
    UNKNOWN_SAMPLING_MODE(0),
    ALWAYS_LOGGING(3),
    PER_EVENT_THROTTLING(1),
    ONCE_PER_APP_START(2),
    NO_LOGGING(4);

    private final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    aiou(int i) {
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static aiou b(int i) {
        if (i == 0) {
            return UNKNOWN_SAMPLING_MODE;
        }
        if (i == 1) {
            return PER_EVENT_THROTTLING;
        }
        if (i == 2) {
            return ONCE_PER_APP_START;
        }
        if (i == 3) {
            return ALWAYS_LOGGING;
        }
        if (i != 4) {
            return null;
        }
        return NO_LOGGING;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.g);
    }
}
