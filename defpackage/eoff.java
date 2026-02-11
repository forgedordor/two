package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum eoff implements evst {
    UNKNOWN_SPAM_VERDICT(0),
    SPAM(1),
    NOT_SPAM(2),
    NO_VERDICT(3),
    UNRECOGNIZED(-1);

    private final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eoff(int i) {
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eoff b(int i) {
        if (i == 0) {
            return UNKNOWN_SPAM_VERDICT;
        }
        if (i == 1) {
            return SPAM;
        }
        if (i == 2) {
            return NOT_SPAM;
        }
        if (i != 3) {
            return null;
        }
        return NO_VERDICT;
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
