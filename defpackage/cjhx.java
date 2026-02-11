package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public enum cjhx implements evst {
    UNKNOWN_TYPE(0),
    PRESENT(1),
    ABSENT(2),
    PENDING(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cjhx(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cjhx b(int i) {
        if (i == 0) {
            return UNKNOWN_TYPE;
        }
        if (i == 1) {
            return PRESENT;
        }
        if (i == 2) {
            return ABSENT;
        }
        if (i != 3) {
            return null;
        }
        return PENDING;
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
