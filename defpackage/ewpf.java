package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewpf implements evst {
    SMS_CONNECTION_AVAILABILITY_UNKNOWN(0),
    SMS_CONNECTION_AVAILABLE(1),
    SMS_CONNECTION_UNAVAILABLE(2);

    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewpf(int i) {
        this.d = i;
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
