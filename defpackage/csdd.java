package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csdd {
    public final eoff a;
    public final csdo b;
    public final String c;
    public final Integer d;
    public final csdb e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csdd(eoff eoffVar, csdo csdoVar, String str, Integer num, csdb csdbVar) {
        eoffVar.getClass();
        csdoVar.getClass();
        this.a = eoffVar;
        this.b = csdoVar;
        this.c = str;
        this.d = num;
        this.e = csdbVar;
        if (num != null && num.intValue() < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof csdd)) {
            return false;
        }
        csdd csddVar = (csdd) obj;
        return this.a == csddVar.a && fdbq.f(this.b, csddVar.b) && fdbq.f(this.c, csddVar.c) && fdbq.f(this.d, csddVar.d) && fdbq.f(this.e, csddVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        String str = this.c;
        int iHashCode2 = ((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        csdb csdbVar = this.e;
        return iHashCode3 + (csdbVar != null ? csdbVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SpamClassificationResult(outcome=" + this.a + ", score=" + this.b + ", classificationSourceMetadata=" + this.c + ", reclassificationDelaySeconds=" + this.d + ", reinforcementParams=" + this.e + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0017: CONSTRUCTOR 
      (r3v0 eoff)
      (r4v0 csdo)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r8v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r5v0 java.lang.String))
      (wrap:java.lang.Integer:?: TERNARY null = ((wrap:int:0x0006: ARITH (r8v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Integer) : (r6v0 java.lang.Integer))
      (wrap:csdb:?: TERNARY null = ((wrap:int:0x000b: ARITH (r8v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null csdb) : (r7v0 csdb))
     A[MD:(eoff, csdo, java.lang.String, java.lang.Integer, csdb):void (m)] (LINE:3) call: csdd.<init>(eoff, csdo, java.lang.String, java.lang.Integer, csdb):void type: THIS */
    public /* synthetic */ csdd(eoff eoffVar, csdo csdoVar, String str, Integer num, csdb csdbVar, int i) {
        this(eoffVar, csdoVar, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : csdbVar);
    }
}
