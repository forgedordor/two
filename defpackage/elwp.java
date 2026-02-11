package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum elwp implements evst {
    UNKNOWN_SEND_MODE(0),
    SEND_MODE_AUTO(1),
    SEND_MODE_XMS(2),
    SEND_MODE_XMS_LATCH(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    elwp(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static elwp b(int i) {
        if (i == 0) {
            return UNKNOWN_SEND_MODE;
        }
        if (i == 1) {
            return SEND_MODE_AUTO;
        }
        if (i == 2) {
            return SEND_MODE_XMS;
        }
        if (i != 3) {
            return null;
        }
        return SEND_MODE_XMS_LATCH;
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
