package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkkp {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    private final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public dkkp() {
        boolean z = false;
        this(z, z, z, 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkkp)) {
            return false;
        }
        dkkp dkkpVar = (dkkp) obj;
        return this.e == dkkpVar.e && this.a == dkkpVar.a && this.b == dkkpVar.b && this.c == dkkpVar.c && this.d == dkkpVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = this.a;
        int iA = dkko.a(this.e);
        boolean z = this.d;
        return (((((((iA * 31) + ((int) (j ^ (j >>> 32)))) * 31) + dkko.a(this.b)) * 31) + dkko.a(this.c)) * 31) + dkko.a(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(repositionProgressIndicatorForAccessibility=" + this.e + ", slopMultiplierForHorizontalSwipe=" + this.a + ", enableLazyMessageOnClick=" + this.b + ", disableNewTimestampsForTalkback=" + this.c + ", applyTraversalGroup=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dkkp(boolean z, long j, boolean z2, boolean z3, boolean z4) {
        this.e = z;
        this.a = j;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0028: CONSTRUCTOR 
      false
      (wrap:long:0x0009: TERNARY null = ((wrap:int:0x0000: ARITH (r13v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (1 long) : (0 long))
      (wrap:boolean:0x0013: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x000a: ARITH (r13v0 int) & (4 int) A[WRAPPED]) == (0 int)) ? true : false) & (r10v0 boolean) A[WRAPPED])
      (wrap:boolean:0x001c: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0015: ARITH (r13v0 int) & (8 int) A[WRAPPED]) == (0 int)) ? true : false) & (r11v0 boolean) A[WRAPPED])
      (wrap:boolean:0x0025: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x001e: ARITH (r13v0 int) & (16 int) A[WRAPPED]) == (0 int)) ? true : false) & (r12v0 boolean) A[WRAPPED])
     A[MD:(boolean, long, boolean, boolean, boolean):void (m)] (LINE:3) call: dkkp.<init>(boolean, long, boolean, boolean, boolean):void type: THIS */
    public /* synthetic */ dkkp(boolean z, boolean z2, boolean z3, int i) {
        this(false, (i & 2) != 0 ? 1L : 0L, ((i & 4) == 0) & z, ((i & 8) == 0) & z2, ((i & 16) == 0) & z3);
    }
}
