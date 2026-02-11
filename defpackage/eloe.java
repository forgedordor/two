package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum eloe implements evst {
    UNKNOWN_WAS_RCS_CONVERSATION(0),
    WAS_RCS_CONVERSATION(1),
    HAS_ALWAYS_BEEN_XMS_CONVERSATION(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eloe(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eloe b(int i) {
        if (i == 0) {
            return UNKNOWN_WAS_RCS_CONVERSATION;
        }
        if (i == 1) {
            return WAS_RCS_CONVERSATION;
        }
        if (i != 2) {
            return null;
        }
        return HAS_ALWAYS_BEEN_XMS_CONVERSATION;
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
