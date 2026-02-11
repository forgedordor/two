package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuba {
    public final cubn a;
    private final cubn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuba() {
        this(null, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cuba)) {
            return false;
        }
        cuba cubaVar = (cuba) obj;
        cubn cubnVar = cubaVar.b;
        return fdbq.f(null, null) && fdbq.f(this.a, cubaVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        cubn cubnVar = this.a;
        if (cubnVar == null) {
            return 0;
        }
        return cubnVar.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ProfileSuggestionUiData(profileSuggestionRow=null, phoneSuggestionRow=" + this.a + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cuba(cubn cubnVar) {
        this.b = null;
        this.a = cubnVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (wrap:cubn:?: TERNARY null = ((wrap:int:0x0000: ARITH (r2v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null cubn) : (r1v0 cubn))
     A[MD:(cubn):void (m)] (LINE:3) call: cuba.<init>(cubn):void type: THIS */
    public /* synthetic */ cuba(cubn cubnVar, int i) {
        this((i & 2) != 0 ? null : cubnVar);
    }
}
