package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum ezsa implements evst {
    UNKNOWN_GROUP_ICON_MODIFICATION_POLICY(0),
    NO_GROUP_ICON_MODIFICATION_ALLOWED(1),
    GROUP_ICON_MODIFICATION_ALLOWED(2),
    UNRECOGNIZED(-1);

    private final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ezsa(int i) {
        this.f = i;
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
