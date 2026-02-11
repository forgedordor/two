package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum ejsr implements evst {
    UNKNOWN_ARCH(0),
    X86_64(1),
    ARM_64(2),
    X86(3),
    X86_32(4),
    ARM_32(5),
    UNRECOGNIZED(-1);

    private final int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ejsr(int i) {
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
