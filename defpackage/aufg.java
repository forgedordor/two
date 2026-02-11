package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum aufg implements evst {
    UNKNOWN_REQUESTED_REPORT(0),
    POSITIVE_DELIVERY(1),
    DISPLAY(2),
    NEGATIVE_DELIVERY(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    aufg(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static aufg b(int i) {
        if (i == 0) {
            return UNKNOWN_REQUESTED_REPORT;
        }
        if (i == 1) {
            return POSITIVE_DELIVERY;
        }
        if (i == 2) {
            return DISPLAY;
        }
        if (i != 3) {
            return null;
        }
        return NEGATIVE_DELIVERY;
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
