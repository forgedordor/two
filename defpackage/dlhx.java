package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlhx {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    private final boolean e;
    private final boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public dlhx() {
        boolean z = false;
        this(z, z, 63);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dlhx)) {
            return false;
        }
        dlhx dlhxVar = (dlhx) obj;
        if (this.e != dlhxVar.e || this.a != dlhxVar.a) {
            return false;
        }
        boolean z = dlhxVar.f;
        return this.b == dlhxVar.b && this.c == dlhxVar.c && this.d == dlhxVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iA = dlhw.a(this.e);
        boolean z = this.d;
        boolean z2 = this.c;
        return (((((((((iA * 31) + dlhw.a(this.a)) * 31) + dlhw.a(false)) * 31) + dlhw.a(this.b)) * 31) + dlhw.a(z2)) * 31) + dlhw.a(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(enableInBubbleReadReceipts=" + this.e + ", enableSwipeToShowTimestamps=" + this.a + ", enableColorSwap=false, enableGetTextWithContentMinWidthFix=" + this.b + ", enableRememberMeasurementsForTextBubble=" + this.c + ", disableNewTimestampsForTalkback=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dlhx(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.e = z;
        this.a = z2;
        this.f = false;
        this.b = z3;
        this.c = z4;
        this.d = z5;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0017: CONSTRUCTOR 
      (wrap:boolean:?: TERNARY null = ((1 int) == (wrap:int:0x000b: ARITH (wrap:int:?: TERNARY null = ((r10v0 boolean A[IMMUTABLE_TYPE, METHOD_ARGUMENT]) == true) ? (1 ??[int, boolean, short, byte, char]) : (0 ??[int, boolean, short, byte, char])) & (wrap:int:0x000a: ARITH (wrap:int:0x0009: ARITH (r12v0 int) & (1 int) A[WRAPPED]) ^ (1 int) A[WRAPPED]) A[WRAPPED])) ? true : false)
      false
      false
      (wrap:boolean:0x000c: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0000: ARITH (r12v0 int) & (16 int) A[WRAPPED]) == (0 int)) ? true : false) & (r11v0 boolean) A[WRAPPED])
      false
     A[MD:(boolean, boolean, boolean, boolean, boolean):void (m)] (LINE:3) call: dlhx.<init>(boolean, boolean, boolean, boolean, boolean):void type: THIS */
    public /* synthetic */ dlhx(boolean z, boolean z2, int i) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)), false, false, ((i & 16) == 0) & z2, false);
    }
}
