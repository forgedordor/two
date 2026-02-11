package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum eocq implements evst {
    VIDEO_CALLING_SERVICE_TYPE_UNKNOWN(0),
    VIDEO_CALLING_SERVICE_TYPE_WHATSAPP(1),
    UNRECOGNIZED(-1);

    private final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    eocq(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        if (this != UNRECOGNIZED) {
            return this.e;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.e);
    }
}
