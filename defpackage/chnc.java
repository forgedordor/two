package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public enum chnc implements evst {
    SHARE_TO_UNKNOWN(0),
    SHARE_TO_EVERYONE(1),
    SHARE_TO_CONTACTS_ONLY(2),
    SHARE_TO_NO_ONE(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    chnc(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static chnc b(int i) {
        if (i == 0) {
            return SHARE_TO_UNKNOWN;
        }
        if (i == 1) {
            return SHARE_TO_EVERYONE;
        }
        if (i == 2) {
            return SHARE_TO_CONTACTS_ONLY;
        }
        if (i != 3) {
            return null;
        }
        return SHARE_TO_NO_ONE;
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
