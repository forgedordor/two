package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public enum cdjs implements evst {
    GSOS_UNKNOWN(0),
    GSOS_INTENTIONALLY_SIGNED_OUT(1),
    GSOS_UNINTENTIONALLY_SIGNED_OUT(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cdjs(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cdjs b(int i) {
        if (i == 0) {
            return GSOS_UNKNOWN;
        }
        if (i == 1) {
            return GSOS_INTENTIONALLY_SIGNED_OUT;
        }
        if (i != 2) {
            return null;
        }
        return GSOS_UNINTENTIONALLY_SIGNED_OUT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.d);
    }
}
