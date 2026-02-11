package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public enum ckbz implements evst {
    TOGGLE_STATE_UNSPECIFIED(0),
    TOGGLE_STATE_ENABLED(1),
    TOGGLE_STATE_USER_DISABLED(2),
    TOGGLE_STATE_AUTOMATICALLY_DISABLED(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ckbz(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ckbz b(int i) {
        if (i == 0) {
            return TOGGLE_STATE_UNSPECIFIED;
        }
        if (i == 1) {
            return TOGGLE_STATE_ENABLED;
        }
        if (i == 2) {
            return TOGGLE_STATE_USER_DISABLED;
        }
        if (i != 3) {
            return null;
        }
        return TOGGLE_STATE_AUTOMATICALLY_DISABLED;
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
