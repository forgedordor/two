package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public enum cjie implements evst {
    UNKNOWN_MESSAGE_PRIORITY(0),
    HIGH(1),
    NORMAL(2),
    LOW(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cjie(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cjie b(int i) {
        if (i == 0) {
            return UNKNOWN_MESSAGE_PRIORITY;
        }
        if (i == 1) {
            return HIGH;
        }
        if (i == 2) {
            return NORMAL;
        }
        if (i != 3) {
            return null;
        }
        return LOW;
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
