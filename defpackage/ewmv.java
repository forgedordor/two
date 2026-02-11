package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public enum ewmv implements evst {
    NETWORK_INTERFACE_TYPE_UNKNOWN(0),
    NETWORK_INTERFACE_TYPE_MOBILE_DATA(1),
    NETWORK_INTERFACE_TYPE_WIFI(2),
    NETWORK_INTERFACE_TYPE_VPN(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ewmv(int i) {
        this.e = i;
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
