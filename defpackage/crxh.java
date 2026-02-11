package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public enum crxh implements evst {
    SUBSCRIPTION_ACTION_TYPE_UNSPECIFIED(0),
    SUBSCRIBE(1),
    UNSUBSCRIBE(2),
    UNRECOGNIZED(-1);

    private final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    crxh(int i) {
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static crxh b(int i) {
        if (i == 0) {
            return SUBSCRIPTION_ACTION_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return SUBSCRIBE;
        }
        if (i != 2) {
            return null;
        }
        return UNSUBSCRIBE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.f;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f);
    }
}
