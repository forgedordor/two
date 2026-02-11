package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlyn extends dlyp {
    public final Throwable a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlyn() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dlyn) && fdbq.f(this.a, ((dlyn) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Throwable th = this.a;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ClosePacket(reason=" + this.a + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dlyn(Throwable th) {
        this.a = th;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (wrap:java.lang.Throwable:?: CAST (java.lang.Throwable) (null java.lang.Throwable)) A[MD:(java.lang.Throwable):void (m)] (LINE:3) call: dlyn.<init>(java.lang.Throwable):void type: THIS */
    public /* synthetic */ dlyn(byte[] bArr) {
        this((Throwable) null);
    }
}
