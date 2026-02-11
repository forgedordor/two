package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum auml implements evst {
    UNSPECIFIED_STATUS(0),
    ENABLED(1),
    ENABLING(2),
    ENABLE_FAILED(3),
    DISABLED(4),
    DISABLING(5),
    DISABLE_FAILED(6);

    public final int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    auml(int i2) {
        this.h = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static auml b(int i2) {
        switch (i2) {
            case 0:
                return UNSPECIFIED_STATUS;
            case 1:
                return ENABLED;
            case 2:
                return ENABLING;
            case 3:
                return ENABLE_FAILED;
            case 4:
                return DISABLED;
            case 5:
                return DISABLING;
            case 6:
                return DISABLE_FAILED;
            default:
                return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.h);
    }
}
