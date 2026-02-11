package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public enum cjhb implements evst {
    DISPOSITION_NOTIFICATION_TYPE_UNKNOWN(0),
    DISPOSITION_NOTIFICATION_TYPE_POSITIVE_DELIVERY(1),
    DISPOSITION_NOTIFICATION_TYPE_DISPLAY(2),
    DISPOSITION_NOTIFICATION_TYPE_NEGATIVE_DELIVERY(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cjhb(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cjhb b(int i) {
        if (i == 0) {
            return DISPOSITION_NOTIFICATION_TYPE_UNKNOWN;
        }
        if (i == 1) {
            return DISPOSITION_NOTIFICATION_TYPE_POSITIVE_DELIVERY;
        }
        if (i == 2) {
            return DISPOSITION_NOTIFICATION_TYPE_DISPLAY;
        }
        if (i != 3) {
            return null;
        }
        return DISPOSITION_NOTIFICATION_TYPE_NEGATIVE_DELIVERY;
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
