package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class adal {
    public final rbr a;
    public final rbr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adal() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof adal)) {
            return false;
        }
        adal adalVar = (adal) obj;
        return fdbq.f(this.a, adalVar.a) && fdbq.f(this.b, adalVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        rbr rbrVar = this.a;
        int iHashCode = rbrVar == null ? 0 : rbrVar.hashCode();
        rbr rbrVar2 = this.b;
        return (iHashCode * 31) + (rbrVar2 != null ? rbrVar2.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AvatarViewPartUiData(glideRequestBuilder=" + this.a + ", glideFallbackRequestBuilder=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public adal(rbr rbrVar, rbr rbrVar2) {
        this.a = rbrVar;
        this.b = rbrVar2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (null rbr), (null rbr) A[MD:(rbr, rbr):void (m)] (LINE:3) call: adal.<init>(rbr, rbr):void type: THIS */
    public /* synthetic */ adal(byte[] bArr) {
        this(null, null);
    }
}
