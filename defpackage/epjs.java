package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum epjs implements evst {
    UNKNOWN_CONVERSATION_STATUS(0),
    ACTIVE(1),
    ARCHIVED(2),
    DELETED(3),
    KEEP_ARCHIVED(4),
    SPAM_FOLDER(5),
    BLOCKED_FOLDER(6),
    CROSS_COUNTRY_FOLDER(7),
    UNRECOGNIZED(-1);

    private final int k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    epjs(int i) {
        this.k = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static epjs b(int i) {
        switch (i) {
            case 0:
                return UNKNOWN_CONVERSATION_STATUS;
            case 1:
                return ACTIVE;
            case 2:
                return ARCHIVED;
            case 3:
                return DELETED;
            case 4:
                return KEEP_ARCHIVED;
            case 5:
                return SPAM_FOLDER;
            case 6:
                return BLOCKED_FOLDER;
            case 7:
                return CROSS_COUNTRY_FOLDER;
            default:
                return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.k;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.k);
    }
}
