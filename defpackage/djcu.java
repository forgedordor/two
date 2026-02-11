package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djcu {
    public final boolean a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djcu() {
        this(false, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djcu)) {
            return false;
        }
        djcu djcuVar = (djcu) obj;
        return this.a == djcuVar.a && this.b == djcuVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (djct.a(this.a) * 31) + djct.a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(catchNullPointerExceptionsOnTextFieldDraw=" + this.a + ", skipContentSizeAnimation=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public djcu(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0008: CONSTRUCTOR 
      (wrap:boolean:?: TERNARY null = ((1 int) == (wrap:int:0x0003: ARITH (wrap:int:?: TERNARY null = ((r2v0 boolean A[IMMUTABLE_TYPE, METHOD_ARGUMENT]) == true) ? (1 ??[int, boolean, short, byte, char]) : (0 ??[int, boolean, short, byte, char])) & (wrap:int:0x0002: ARITH (wrap:int:0x0001: ARITH (r3v0 int) & (1 int) A[WRAPPED]) ^ (1 int) A[WRAPPED]) A[WRAPPED])) ? true : false)
      false
     A[MD:(boolean, boolean):void (m)] (LINE:3) call: djcu.<init>(boolean, boolean):void type: THIS */
    public /* synthetic */ djcu(boolean z, int i) {
        this(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)), false);
    }
}
