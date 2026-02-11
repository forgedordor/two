package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum adik implements evst {
    UNASSIGNED(0),
    PHOTOS_LINK(1),
    STANDARD(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    adik(int i) {
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static adik b(int i) {
        if (i == 0) {
            return UNASSIGNED;
        }
        if (i == 1) {
            return PHOTOS_LINK;
        }
        if (i != 2) {
            return null;
        }
        return STANDARD;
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
