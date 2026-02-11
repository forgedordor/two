package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum evmr implements evst {
    PULSE_ANIMATION_TYPE_UNSPECIFIED(0),
    PULSE_WITH_INNER_CIRCLE(1),
    PULSE(2);

    private final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    evmr(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static evmr b(int i) {
        if (i == 0) {
            return PULSE_ANIMATION_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return PULSE_WITH_INNER_CIRCLE;
        }
        if (i != 2) {
            return null;
        }
        return PULSE;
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
