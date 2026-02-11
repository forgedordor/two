package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djdh implements djcw {
    public final String a;
    public final String b;
    public final fdae c;
    public final fdae d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djdh(String str, String str2, fdae fdaeVar, fdae fdaeVar2) {
        this.a = str;
        this.b = str2;
        this.c = fdaeVar;
        this.d = fdaeVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djdh)) {
            return false;
        }
        djdh djdhVar = (djdh) obj;
        return fdbq.f(this.a, djdhVar.a) && fdbq.f(this.b, djdhVar.b) && fdbq.f(this.c, djdhVar.c) && fdbq.f(this.d, djdhVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        fdae fdaeVar = this.c;
        return ((iHashCode2 + (fdaeVar != null ? fdaeVar.hashCode() : 0)) * 31) + this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ComposeRowHeaderUiData(headerText=" + this.a + ", onClick=<redacted>, onDismiss=<redacted>)";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (r3v0 java.lang.String)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r7v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r4v0 java.lang.String))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0006: ARITH (r7v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null fdae) : (r5v0 fdae))
      (r6v0 fdae)
     A[MD:(java.lang.String, java.lang.String, fdae, fdae):void (m)] (LINE:2) call: djdh.<init>(java.lang.String, java.lang.String, fdae, fdae):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ djdh(String str, String str2, fdae fdaeVar, fdae fdaeVar2, int i) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : fdaeVar, fdaeVar2);
    }
}
