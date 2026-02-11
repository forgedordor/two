package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public enum cqet implements evst {
    SUBSCRIPTION_TYPE_UNSPECIFIED(0),
    DEFAULT_SYSTEM_SUBSCRIPTION(1),
    ALL_ACTIVE_SUBSCRIPTIONS(2),
    SPECIFIED_SUBSCRIPTION(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cqet(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cqet b(int i) {
        if (i == 0) {
            return SUBSCRIPTION_TYPE_UNSPECIFIED;
        }
        if (i == 1) {
            return DEFAULT_SYSTEM_SUBSCRIPTION;
        }
        if (i == 2) {
            return ALL_ACTIVE_SUBSCRIPTIONS;
        }
        if (i != 3) {
            return null;
        }
        return SPECIFIED_SUBSCRIPTION;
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
