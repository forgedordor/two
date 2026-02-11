package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dker {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public dker() {
        boolean z = false;
        this(z, z, z, 31);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dker)) {
            return false;
        }
        dker dkerVar = (dker) obj;
        return this.a == dkerVar.a && this.b == dkerVar.b && this.c == dkerVar.c && this.d == dkerVar.d && this.e == dkerVar.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iA = dkeq.a(this.a);
        boolean z = this.e;
        boolean z2 = this.d;
        return (((((((iA * 31) + dkeq.a(this.b)) * 31) + dkeq.a(this.c)) * 31) + dkeq.a(z2)) * 31) + dkeq.a(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(enableSwipeToShowTimestamps=" + this.a + ", enableMediaBoxSizeCalculatorFix=" + this.b + ", disableNewTimestampsForTalkback=" + this.c + ", useEmojiBubbleInCaption=" + this.d + ", updateBubbleMaxHeight=" + this.e + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dker(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0025: CONSTRUCTOR 
      (wrap:boolean:?: TERNARY null = ((1 int) == (wrap:int:0x001b: ARITH (wrap:int:?: TERNARY null = ((r10v0 boolean A[IMMUTABLE_TYPE, METHOD_ARGUMENT]) == true) ? (1 ??[int, boolean, short, byte, char]) : (0 ??[int, boolean, short, byte, char])) & (wrap:int:0x001a: ARITH (wrap:int:0x0019: ARITH (r13v0 int) & (1 int) A[WRAPPED]) ^ (1 int) A[WRAPPED]) A[WRAPPED])) ? true : false)
      false
      (wrap:boolean:0x0009: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0000: ARITH (r13v0 int) & (4 int) A[WRAPPED]) == (0 int)) ? true : false) & (r11v0 boolean) A[WRAPPED])
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x000b: ARITH (r13v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? true : false)
      (wrap:boolean:0x001c: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0012: ARITH (r13v0 int) & (16 int) A[WRAPPED]) == (0 int)) ? true : false) & (r12v0 boolean) A[WRAPPED])
     A[MD:(boolean, boolean, boolean, boolean, boolean):void (m)] (LINE:3) call: dker.<init>(boolean, boolean, boolean, boolean, boolean):void type: THIS */
    public /* synthetic */ dker(boolean z, boolean z2, boolean z3, int i) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)), false, ((i & 4) == 0) & z2, (i & 8) != 0, ((i & 16) == 0) & z3);
    }
}
