package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfzb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ewmv a(int i) {
        int i2 = i - 1;
        return i2 != 0 ? i2 != 1 ? i2 != 4 ? ewmv.NETWORK_INTERFACE_TYPE_UNKNOWN : ewmv.NETWORK_INTERFACE_TYPE_VPN : ewmv.NETWORK_INTERFACE_TYPE_WIFI : ewmv.NETWORK_INTERFACE_TYPE_MOBILE_DATA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(int i) {
        int i2 = i - 1;
        return i2 != 0 ? i2 != 1 ? i2 != 4 ? "Unknown" : "VPN" : "WiFi" : "Mobile";
    }
}
