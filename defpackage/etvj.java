package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum etvj implements evst {
    MESSAGE_UNDEFINED(0),
    NO_MESSAGE(1),
    ENTERPRISE_CONTACT_ADMIN(2);

    private final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    etvj(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static etvj b(int i) {
        if (i == 0) {
            return MESSAGE_UNDEFINED;
        }
        if (i == 1) {
            return NO_MESSAGE;
        }
        if (i != 2) {
            return null;
        }
        return ENTERPRISE_CONTACT_ADMIN;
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
