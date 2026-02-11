package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum elnw implements evst {
    UNKNOWN_RESEND_ATTEMPT(0),
    RESEND_ATTEMPT(1),
    FIRST_ATTEMPT_TO_SEND(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    elnw(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static elnw b(int i) {
        if (i == 0) {
            return UNKNOWN_RESEND_ATTEMPT;
        }
        if (i == 1) {
            return RESEND_ATTEMPT;
        }
        if (i != 2) {
            return null;
        }
        return FIRST_ATTEMPT_TO_SEND;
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
