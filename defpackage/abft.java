package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum abft implements evst {
    NOT_PAIRED(0),
    PAIRING(1),
    PAIRED(2),
    REMOVE_PAIRING(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    abft(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static abft b(int i) {
        if (i == 0) {
            return NOT_PAIRED;
        }
        if (i == 1) {
            return PAIRING;
        }
        if (i == 2) {
            return PAIRED;
        }
        if (i != 3) {
            return null;
        }
        return REMOVE_PAIRING;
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
