package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum ezax implements evst {
    PROTOCOL_UNSPECIFIED(0),
    RCS(1),
    XMS(2),
    UNRECOGNIZED(-1);

    private final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ezax(int i) {
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ezax b(int i) {
        if (i == 0) {
            return PROTOCOL_UNSPECIFIED;
        }
        if (i == 1) {
            return RCS;
        }
        if (i != 2) {
            return null;
        }
        return XMS;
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
