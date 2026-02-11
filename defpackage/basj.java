package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public enum basj implements evst {
    UNKNOWN_VALUE(0),
    DISABLED(1),
    EXECUTE_UPGRADE(2),
    EXECUTE_DOWNGRADE(3),
    WIPE_APP_DATA(4),
    UNRECOGNIZED(-1);

    private final int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    basj(int i) {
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
