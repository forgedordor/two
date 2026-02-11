package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewvn implements evst {
    UNKNOWN_REQUEST_REASON(0),
    PERIODIC(1),
    PUSH_UPDATES(2),
    ON_DEMAND(4),
    INITIALIZATION(6),
    DOWNLOAD_REQUIRED_CORPORA(7),
    INTEGRATION_TEST(8);

    public final int h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewvn(int i2) {
        this.h = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ewvn b(int i2) {
        if (i2 == 0) {
            return UNKNOWN_REQUEST_REASON;
        }
        if (i2 == 1) {
            return PERIODIC;
        }
        if (i2 == 2) {
            return PUSH_UPDATES;
        }
        if (i2 == 4) {
            return ON_DEMAND;
        }
        if (i2 == 6) {
            return INITIALIZATION;
        }
        if (i2 == 7) {
            return DOWNLOAD_REQUIRED_CORPORA;
        }
        if (i2 != 8) {
            return null;
        }
        return INTEGRATION_TEST;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.h);
    }
}
