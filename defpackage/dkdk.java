package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkdk implements dkdm {
    public final djrr a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkdk(djrr djrrVar, String str) {
        djrrVar.getClass();
        this.a = djrrVar;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkdk)) {
            return false;
        }
        dkdk dkdkVar = (dkdk) obj;
        return this.a == dkdkVar.a && fdbq.f(this.b, dkdkVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Icon(icon=" + this.a + ", bottomLabel=" + this.b + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 djrr), (null java.lang.String) A[MD:(djrr, java.lang.String):void (m)] (LINE:2) call: dkdk.<init>(djrr, java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dkdk(djrr djrrVar) {
        this(djrrVar, null);
    }
}
