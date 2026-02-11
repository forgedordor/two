package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class khu {
    public static final khu a = new khu(0L, 3);
    public final long b;
    public final long c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public khu(long j, long j2) {
        this.b = j;
        this.c = j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof khu)) {
            return false;
        }
        khu khuVar = (khu) obj;
        return kjl.e(this.b, khuVar.b) && kjl.e(this.c, khuVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = kjl.a;
        return (kjk.a(this.b) * 31) + kjk.a(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) kjl.d(this.b)) + ", restLine=" + ((Object) kjl.d(this.c)) + ')';
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0014: CONSTRUCTOR 
      (wrap:long:?: TERNARY null = ((wrap:int:0x0000: ARITH (r7v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0005: INVOKE (0 int) STATIC call: kjm.c(int):long A[MD:(int):long (m), WRAPPED] (LINE:2)) : (0 long))
      (wrap:long:?: TERNARY null = ((wrap:int:0x000c: ARITH (r7v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:long:0x0010: INVOKE (0 int) STATIC call: kjm.c(int):long A[MD:(int):long (m), WRAPPED]) : (r5v0 long))
     A[MD:(long, long):void (m)] (LINE:3) call: khu.<init>(long, long):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ khu(long j, int i) {
        this((i & 1) != 0 ? kjm.c(0) : 0L, (i & 2) != 0 ? kjm.c(0) : j);
    }
}
