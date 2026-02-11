package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public enum domz implements evst {
    MEDIA_QUALITY_UNKNOWN(0),
    VERY_LOW(1),
    LOW(2),
    HIGH(3),
    ORIGINAL(4),
    UNRECOGNIZED(-1);

    private final int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    domz(int i) {
        this.h = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static domz b(int i) {
        if (i == 0) {
            return MEDIA_QUALITY_UNKNOWN;
        }
        if (i == 1) {
            return VERY_LOW;
        }
        if (i == 2) {
            return LOW;
        }
        if (i == 3) {
            return HIGH;
        }
        if (i != 4) {
            return null;
        }
        return ORIGINAL;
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
