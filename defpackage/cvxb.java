package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvxb {
    public final djvp a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvxb(djvp djvpVar, int i) {
        this.a = djvpVar;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cvxb)) {
            return false;
        }
        cvxb cvxbVar = (cvxb) obj;
        return fdbq.f(this.a, cvxbVar.a) && this.b == cvxbVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("ConversationActionUiData(data=");
        sb.append(this.a);
        sb.append(", color=");
        sb.append((Object) (this.b != 1 ? "ERROR" : "PRIMARY"));
        sb.append(")");
        return sb.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 djvp), (1 int) A[MD:(djvp, int):void (m)] (LINE:2) call: cvxb.<init>(djvp, int):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ cvxb(djvp djvpVar) {
        this(djvpVar, 1);
    }
}
