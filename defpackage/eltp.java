package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum eltp implements evst {
    PHONE_TYPE_NONE(0),
    PHONE_TYPE_GSM(1),
    PHONE_TYPE_CDMA(2),
    PHONE_TYPE_SIP(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eltp(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eltp b(int i) {
        if (i == 0) {
            return PHONE_TYPE_NONE;
        }
        if (i == 1) {
            return PHONE_TYPE_GSM;
        }
        if (i == 2) {
            return PHONE_TYPE_CDMA;
        }
        if (i != 3) {
            return null;
        }
        return PHONE_TYPE_SIP;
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
