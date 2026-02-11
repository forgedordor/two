package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afyh {
    public final boolean a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afyh() {
        this(false, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof afyh)) {
            return false;
        }
        afyh afyhVar = (afyh) obj;
        if (this.a != afyhVar.a) {
            return false;
        }
        boolean z = afyhVar.b;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (afyg.a(this.a) * 31) + afyg.a(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(enableMultiShareCoolRanchPhase3=" + this.a + ", enablePolishAnimationInMultishare=false)";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public afyh(boolean z) {
        this.a = z;
        this.b = false;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0007: CONSTRUCTOR 
      (wrap:boolean:?: TERNARY null = ((1 int) == (wrap:int:0x0003: ARITH (wrap:int:?: TERNARY null = ((r2v0 boolean A[IMMUTABLE_TYPE, METHOD_ARGUMENT]) == true) ? (1 ??[int, boolean, short, byte, char]) : (0 ??[int, boolean, short, byte, char])) & (wrap:int:0x0002: ARITH (wrap:int:0x0001: ARITH (r3v0 int) & (1 int) A[WRAPPED]) ^ (1 int) A[WRAPPED]) A[WRAPPED])) ? true : false)
     A[MD:(boolean):void (m)] (LINE:3) call: afyh.<init>(boolean):void type: THIS */
    public /* synthetic */ afyh(boolean z, int i) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)));
    }
}
