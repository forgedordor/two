package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ceog {
    public static final cczi a = cdag.l(cdag.b, "tachyon_phone_host_and_port", "instantmessaging-pa-us.googleapis.com:443");
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ceog(String str) {
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ceog) && fdbq.f(this.b, ((ceog) obj).b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ChannelConfiguration(url=" + this.b + ")";
    }
}
