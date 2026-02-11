package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tab {
    public final Object a;
    public final Exception b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tab(Object obj, Exception exc) {
        this.a = obj;
        this.b = exc;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tab)) {
            return false;
        }
        tab tabVar = (tab) obj;
        return fdbq.f(this.a, tabVar.a) && fdbq.f(this.b, tabVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Exception exc = this.b;
        return (iHashCode * 31) + (exc != null ? exc.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "D2DSourceApiResult(response=" + this.a + ", exception=" + this.b + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 java.lang.Object), (null java.lang.Exception) A[MD:(java.lang.Object, java.lang.Exception):void (m)] (LINE:2) call: tab.<init>(java.lang.Object, java.lang.Exception):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ tab(Object obj) {
        this(obj, null);
    }
}
