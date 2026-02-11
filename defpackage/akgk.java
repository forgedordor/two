package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akgk {
    private final akgl a;
    private final cgsr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akgk(akgl akglVar, cgsr cgsrVar) {
        akglVar.getClass();
        this.a = akglVar;
        this.b = cgsrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof akgk)) {
            return false;
        }
        akgk akgkVar = (akgk) obj;
        return this.a == akgkVar.a && fdbq.f(this.b, akgkVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cgsr cgsrVar = this.b;
        return iHashCode + (cgsrVar == null ? 0 : cgsrVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "PalModeData(state=" + this.a + ", geminiConversationId=" + this.b + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 akgl), (null cgsr) A[MD:(akgl, cgsr):void (m)] (LINE:2) call: akgk.<init>(akgl, cgsr):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ akgk(akgl akglVar) {
        this(akglVar, null);
    }
}
