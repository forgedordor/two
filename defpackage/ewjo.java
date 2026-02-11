package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewjo implements evst {
    OPERATION_TYPE_UNKNOWN(0),
    OPERATION_TYPE_SETUP_VENDOR_IMS(1),
    OPERATION_TYPE_TERMINATE_VENDOR_IMS(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewjo(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ewjo b(int i) {
        if (i == 0) {
            return OPERATION_TYPE_UNKNOWN;
        }
        if (i == 1) {
            return OPERATION_TYPE_SETUP_VENDOR_IMS;
        }
        if (i != 2) {
            return null;
        }
        return OPERATION_TYPE_TERMINATE_VENDOR_IMS;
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
