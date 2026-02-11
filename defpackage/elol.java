package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum elol implements evst {
    UNKNOWN_FORMAT_TYPE(0),
    FORMAT_3GPP_GSM(1),
    FORMAT_3GPP2_CDMA(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    elol(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static elol b(int i) {
        if (i == 0) {
            return UNKNOWN_FORMAT_TYPE;
        }
        if (i == 1) {
            return FORMAT_3GPP_GSM;
        }
        if (i != 2) {
            return null;
        }
        return FORMAT_3GPP2_CDMA;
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
