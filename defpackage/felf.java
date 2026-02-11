package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum felf implements evst {
    ACCESS_NETWORK_TYPE_UNSPECIFIED(0),
    ETHERNET(1),
    MOBILE(2),
    WIFI(3),
    SATELLITE(4),
    UNRECOGNIZED(-1);

    private final int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    felf(int i) {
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
