package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum auhk implements evst {
    UNKNOWN_RECEIPT_TYPE(1),
    DELIVERY(2),
    DISPLAYED(3),
    DELIVERY_FAILED(4);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    auhk(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static auhk b(int i) {
        if (i == 1) {
            return UNKNOWN_RECEIPT_TYPE;
        }
        if (i == 2) {
            return DELIVERY;
        }
        if (i == 3) {
            return DISPLAYED;
        }
        if (i != 4) {
            return null;
        }
        return DELIVERY_FAILED;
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
