package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwim {
    public final djvp a;
    public final dizj b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwim(djvp djvpVar, dizj dizjVar) {
        this.a = djvpVar;
        this.b = dizjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cwim)) {
            return false;
        }
        cwim cwimVar = (cwim) obj;
        return fdbq.f(this.a, cwimVar.a) && fdbq.f(this.b, cwimVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        dizj dizjVar = this.b;
        return iHashCode + (dizjVar == null ? 0 : dizjVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SearchActionItemUiData(listItemUiData=" + this.a + ", previewUiData=" + this.b + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 djvp), (null dizj) A[MD:(djvp, dizj):void (m)] (LINE:2) call: cwim.<init>(djvp, dizj):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ cwim(djvp djvpVar) {
        this(djvpVar, null);
    }
}
