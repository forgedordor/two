package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public enum aubp implements evst {
    UNKNOWN_TYPE(0),
    PHONE(1),
    GROUP(2),
    BOT(3),
    EMERGENCY(4);

    public final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    aubp(int i) {
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static aubp b(int i) {
        if (i == 0) {
            return UNKNOWN_TYPE;
        }
        if (i == 1) {
            return PHONE;
        }
        if (i == 2) {
            return GROUP;
        }
        if (i == 3) {
            return BOT;
        }
        if (i != 4) {
            return null;
        }
        return EMERGENCY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f);
    }
}
