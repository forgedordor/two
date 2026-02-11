package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akjn {
    public final akkf a;
    public final int b;
    public final akke c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akjn(akkf akkfVar, int i, akke akkeVar) {
        akkfVar.getClass();
        this.a = akkfVar;
        this.b = i;
        this.c = akkeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof akjn)) {
            return false;
        }
        akjn akjnVar = (akjn) obj;
        return this.a == akjnVar.a && this.b == akjnVar.b && fdbq.f(this.c, akjnVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        akke akkeVar = this.c;
        return ((iHashCode + this.b) * 31) + (akkeVar == null ? 0 : akkeVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EligibilityResult(upgradeEligibilityStatus=" + this.a + ", capabilitiesNetworkRequestCount=" + this.b + ", nonNormalizedParticipantInfo=" + this.c + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0009: CONSTRUCTOR 
      (r1v0 akkf)
      (wrap:int:0x0007: ARITH (r2v0 int) & (wrap:int:?: TERNARY null = ((wrap:int:0x0000: ARITH (r3v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (0 int) : (1 int)) A[WRAPPED])
      (wrap:akke:?: CAST (akke) (null akke))
     A[MD:(akkf, int, akke):void (m)] (LINE:2) call: akjn.<init>(akkf, int, akke):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ akjn(akkf akkfVar, int i, int i2) {
        this(akkfVar, i & ((i2 & 2) != 0 ? 0 : 1), (akke) null);
    }
}
