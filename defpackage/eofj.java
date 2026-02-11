package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum eofj implements evst {
    UNKNOWN_DESTINATION_TYPE(0),
    LONG_CODE(1),
    SHORT_CODE(2),
    ALPHA_CODE(3),
    EMAIL(4),
    BOT(5),
    UNRECOGNIZED(-1);

    private final int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eofj(int i) {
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
