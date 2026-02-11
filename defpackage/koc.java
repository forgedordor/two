package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class koc {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    private final boolean e;
    private final boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public koc(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = true;
        this.c = z;
        this.d = z2;
        this.e = true;
        this.f = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof koc)) {
            return false;
        }
        koc kocVar = (koc) obj;
        if (this.a != kocVar.a) {
            return false;
        }
        boolean z = kocVar.b;
        if (this.c != kocVar.c || this.d != kocVar.d) {
            return false;
        }
        boolean z2 = kocVar.e;
        boolean z3 = kocVar.f;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int i = this.a;
        boolean z = this.d;
        return (((((((((i * 31) + kob.a(true)) * 31) + kob.a(this.c)) * 31) + kob.a(z)) * 31) + kob.a(true)) * 31) + kob.a(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public koc(boolean z, boolean z2, boolean z3, boolean z4) {
        int i = kna.a;
        int i2 = true != z ? 262152 : 262144;
        this(z4 ? i2 : i2 | 512, z2, z3);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0019: CONSTRUCTOR 
      (wrap:boolean:?: TERNARY null = ((1 int) == (wrap:int:0x0014: ARITH (wrap:int:?: TERNARY null = ((r4v0 boolean A[IMMUTABLE_TYPE, METHOD_ARGUMENT]) == true) ? (1 ??[int, boolean, short, byte, char]) : (0 ??[int, boolean, short, byte, char])) & (wrap:int:0x0013: ARITH (wrap:int:0x0012: ARITH (r6v0 int) & (1 int) A[WRAPPED]) ^ (1 int) A[WRAPPED]) A[WRAPPED])) ? true : false)
      (wrap:boolean:0x000a: ARITH (r5v0 boolean) | (wrap:boolean:NOT (wrap:boolean:?: TERNARY null = ((wrap:int:0x0000: ARITH (r6v0 int) & (2 int) A[WRAPPED]) == (0 int)) ? true : false) A[WRAPPED]) A[WRAPPED])
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x000b: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? true : false)
      true
     A[MD:(boolean, boolean, boolean, boolean):void (m)] (LINE:4) call: koc.<init>(boolean, boolean, boolean, boolean):void type: THIS */
    public /* synthetic */ koc(boolean z, boolean z2, int i) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)), z2 | (!((i & 2) == 0)), (i & 4) != 0, true);
    }
}
