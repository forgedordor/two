package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgyg {
    public final Throwable a;
    public final chhl b;
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgyg(int i, Throwable th) {
        this.c = i;
        this.a = th;
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cgyg)) {
            return false;
        }
        cgyg cgygVar = (cgyg) obj;
        if (this.c != cgygVar.c || !fdbq.f(this.a, cgygVar.a)) {
            return false;
        }
        chhl chhlVar = cgygVar.b;
        return fdbq.f(null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Throwable th = this.a;
        return ((this.c * 31) + (th == null ? 0 : th.hashCode())) * 31;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "PipelineWorkResult(executionResult=" + ((Object) cgyf.a(this.c)) + ", exception=" + this.a + ", recoveryDescriptor=null)";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r1v0 int)
      (wrap:java.lang.Throwable:?: TERNARY null = ((wrap:int:0x0000: ARITH (r3v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Throwable) : (r2v0 java.lang.Throwable))
     A[MD:(int, java.lang.Throwable):void (m)] (LINE:2) call: cgyg.<init>(int, java.lang.Throwable):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ cgyg(int i, Throwable th, int i2) {
        this(i, (i2 & 2) != 0 ? null : th);
    }
}
