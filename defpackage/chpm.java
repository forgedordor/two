package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public enum chpm implements evst {
    PREFER_UNKNOWN(0),
    PREFER_PROFILE_PHOTO(1),
    PREFER_CONTACT_PHOTO(2),
    UNRECOGNIZED(-1);

    private final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    chpm(int i) {
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static chpm b(int i) {
        if (i == 0) {
            return PREFER_UNKNOWN;
        }
        if (i == 1) {
            return PREFER_PROFILE_PHOTO;
        }
        if (i != 2) {
            return null;
        }
        return PREFER_CONTACT_PHOTO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f);
    }
}
