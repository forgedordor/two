package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum eyrm implements evst {
    UNKNOWN(0),
    READ_RECEIPT_OPT_IN(1),
    REVIEW_PRIVATE_REPLY_OPT_IN(2),
    UNRECOGNIZED(-1);

    private final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eyrm(int i) {
        this.f = i;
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
