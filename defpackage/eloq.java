package defpackage;

/* compiled from: PG */
@Deprecated
/* loaded from: classes5.dex */
public enum eloq implements evst {
    UNKNOWN_IS_IMS(0),
    IMS(1),
    NOT_IMS(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eloq(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eloq b(int i) {
        if (i == 0) {
            return UNKNOWN_IS_IMS;
        }
        if (i == 1) {
            return IMS;
        }
        if (i != 2) {
            return null;
        }
        return NOT_IMS;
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
