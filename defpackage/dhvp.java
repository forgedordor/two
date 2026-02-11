package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhvp {
    public final String a;
    public final dhun b;
    private final Map c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public dhvp() {
        this((String) null, (dhun) (0 == true ? 1 : 0), 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dhvp)) {
            return false;
        }
        dhvp dhvpVar = (dhvp) obj;
        return fdbq.f(this.a, dhvpVar.a) && this.b == dhvpVar.b && fdbq.f(this.c, dhvpVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Verdict(pv=" + this.a + ", action=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dhvp(String str, dhun dhunVar, Map map) {
        str.getClass();
        dhunVar.getClass();
        this.a = str;
        this.b = dhunVar;
        this.c = map;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000e: CONSTRUCTOR 
      (wrap:java.lang.String:?: TERNARY null = ((1 int) == (wrap:int:0x0007: ARITH (r4v0 int) & (1 int) A[WRAPPED])) ? ("UNKNOWN") : (r2v0 java.lang.String))
      (wrap:dhun:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:dhun:0x0004: SGET  A[WRAPPED] (LINE:3) dhun.d dhun) : (r3v0 dhun))
      (wrap:fcvp:0x000c: SGET  A[WRAPPED] fcvp.a fcvp)
     A[MD:(java.lang.String, dhun, java.util.Map):void (m)] (LINE:3) call: dhvp.<init>(java.lang.String, dhun, java.util.Map):void type: THIS */
    public /* synthetic */ dhvp(String str, dhun dhunVar, int i) {
        this(1 == (i & 1) ? "UNKNOWN" : str, (i & 2) != 0 ? dhun.d : dhunVar, fcvp.a);
    }
}
