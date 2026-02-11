package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vwe implements vwf {
    public final xhh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vwe() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vwe) && fdbq.f(this.a, ((vwe) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a == null ? 0 : -1654225729;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Shortcuts(selected=" + this.a + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public vwe(xhh xhhVar) {
        this.a = xhhVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (wrap:xhh:?: CAST (xhh) (null xhh)) A[MD:(xhh):void (m)] (LINE:3) call: vwe.<init>(xhh):void type: THIS */
    public /* synthetic */ vwe(byte[] bArr) {
        this((xhh) null);
    }
}
