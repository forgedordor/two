package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum elnm implements evst {
    UNKNOWN_INSTANT_MESSAGING_ALWAYS_ON(0),
    INSTANT_MESSAGING_ALWAYS_ON(1),
    INSTANT_MESSAGING_NOT_ALWAYS_ON(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    elnm(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static elnm b(int i) {
        if (i == 0) {
            return UNKNOWN_INSTANT_MESSAGING_ALWAYS_ON;
        }
        if (i == 1) {
            return INSTANT_MESSAGING_ALWAYS_ON;
        }
        if (i != 2) {
            return null;
        }
        return INSTANT_MESSAGING_NOT_ALWAYS_ON;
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
