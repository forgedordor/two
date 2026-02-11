package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public enum bwva implements evst {
    UNKNOWN(0),
    NONE(1),
    ONE_ON_ONE_ENCRYPTION(2),
    GROUP_ENCRYPTION(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    bwva(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static bwva b(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return NONE;
        }
        if (i == 2) {
            return ONE_ON_ONE_ENCRYPTION;
        }
        if (i != 3) {
            return null;
        }
        return GROUP_ENCRYPTION;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.e);
    }
}
