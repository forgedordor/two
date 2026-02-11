package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agcs implements afzv {
    public final String a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agcs() {
        this(3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agcs)) {
            return false;
        }
        agcs agcsVar = (agcs) obj;
        return fdbq.f(this.a, agcsVar.a) && this.b == agcsVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ExitRenameGroup(newName=" + this.a + ", groupRenamed=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public agcs(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0009: CONSTRUCTOR 
      (wrap:java.lang.String:?: TERNARY null = ((1 int) != (wrap:int:0x0001: ARITH (r2v0 int) & (1 int) A[WRAPPED])) ? (null java.lang.String) : (""))
      false
     A[MD:(java.lang.String, boolean):void (m)] (LINE:3) call: agcs.<init>(java.lang.String, boolean):void type: THIS */
    public /* synthetic */ agcs(int i) {
        this(1 != (i & 1) ? null : "", false);
    }
}
