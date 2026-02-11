package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewnk implements evst {
    SIP_TRANSPORT_EVENT_TYPE_UNKNOWN(0),
    SIP_TRANSPORT_EVENT_TYPE_ERROR(1);

    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewnk(int i) {
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ewnk b(int i) {
        if (i == 0) {
            return SIP_TRANSPORT_EVENT_TYPE_UNKNOWN;
        }
        if (i != 1) {
            return null;
        }
        return SIP_TRANSPORT_EVENT_TYPE_ERROR;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.c);
    }
}
