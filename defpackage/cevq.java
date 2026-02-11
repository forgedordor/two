package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public enum cevq implements evst {
    UNSET_TACHYON_STATE(0),
    NOT_REGISTERED(1),
    REGISTERED_WITHOUT_PREKEYS(2),
    REGISTERED_WITH_PREKEYS(3),
    UNRECOGNIZED(-1);

    private final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cevq(int i) {
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cevq b(int i) {
        if (i == 0) {
            return UNSET_TACHYON_STATE;
        }
        if (i == 1) {
            return NOT_REGISTERED;
        }
        if (i == 2) {
            return REGISTERED_WITHOUT_PREKEYS;
        }
        if (i != 3) {
            return null;
        }
        return REGISTERED_WITH_PREKEYS;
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
