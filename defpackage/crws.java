package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public enum crws implements evst {
    CONVERSATION_TOOLSTONE_STATE_UNSPECIFIED(0),
    HIDE(1),
    SHOW(2),
    UNRECOGNIZED(-1);

    private final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    crws(int i) {
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static crws b(int i) {
        if (i == 0) {
            return CONVERSATION_TOOLSTONE_STATE_UNSPECIFIED;
        }
        if (i == 1) {
            return HIDE;
        }
        if (i != 2) {
            return null;
        }
        return SHOW;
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
