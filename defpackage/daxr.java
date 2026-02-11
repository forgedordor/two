package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daxr {
    public final String a;
    public final ecq b;
    public final diio c;
    public final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public daxr(String str, ecq ecqVar, diio diioVar, boolean z) {
        this.a = str;
        this.b = ecqVar;
        this.c = diioVar;
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof daxr)) {
            return false;
        }
        daxr daxrVar = (daxr) obj;
        return fdbq.f(this.a, daxrVar.a) && fdbq.f(this.b, daxrVar.b) && fdbq.f(this.c, daxrVar.c) && this.d == daxrVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        diio diioVar = this.c;
        return (((iHashCode * 31) + (diioVar == null ? 0 : diioVar.hashCode())) * 31) + (true != this.d ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "NoticeAnnotation(text=" + this.a + ", arrangement=" + this.b + ", urlAnnotation=" + this.c + ", useLargeFontSize=" + this.d + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR 
      (r1v0 java.lang.String)
      (r2v0 ecq)
      (wrap:diio:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null diio) : (r3v0 diio))
      false
     A[MD:(java.lang.String, ecq, diio, boolean):void (m)] (LINE:2) call: daxr.<init>(java.lang.String, ecq, diio, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ daxr(String str, ecq ecqVar, diio diioVar, int i) {
        this(str, ecqVar, (i & 4) != 0 ? null : diioVar, false);
    }
}
