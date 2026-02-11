package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum avoe implements evst {
    NONE(0),
    RCS_GROUP_SELF_ONLY(1),
    RCS_GROUP_CREATED_TOO_LARGE(2),
    RCS_GROUP_NOT_FOUND(3),
    UNRECOGNIZED(-1);

    private final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    avoe(int i) {
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static avoe b(int i) {
        if (i == 0) {
            return NONE;
        }
        if (i == 1) {
            return RCS_GROUP_SELF_ONLY;
        }
        if (i == 2) {
            return RCS_GROUP_CREATED_TOO_LARGE;
        }
        if (i != 3) {
            return null;
        }
        return RCS_GROUP_NOT_FOUND;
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
