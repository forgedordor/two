package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public enum bvee implements evst {
    UNKNOWN_TRIGGER(0),
    TEST_TRIGGER(1),
    UNRECOGNIZED(-1);

    private final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    bvee(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bvee b(int i) {
        if (i == 0) {
            return UNKNOWN_TRIGGER;
        }
        if (i != 1) {
            return null;
        }
        return TEST_TRIGGER;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.e;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.e);
    }
}
