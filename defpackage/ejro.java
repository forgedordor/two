package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum ejro implements evst {
    UNSET(0),
    OCCURRENCE(8),
    INTEGER(9),
    INTEGER_HISTOGRAM(10),
    STRING(11),
    STRUCT(12),
    UNRECOGNIZED(-1);

    private final int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ejro(int i) {
        this.i = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.i;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.i);
    }
}
