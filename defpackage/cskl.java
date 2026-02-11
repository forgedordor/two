package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cskl {
    public final int a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cskl(int i, String str) {
        this.a = i;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cskl)) {
            return false;
        }
        cskl csklVar = (cskl) obj;
        return this.a == csklVar.a && fdbq.f(this.b, csklVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "RcsNetworkSpamIndicator(spamVerdict=" + this.a + ", source=" + this.b + ")";
    }
}
