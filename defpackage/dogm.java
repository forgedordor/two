package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dogm extends dogp<dohm, dogm> {
    private final boolean a;
    private final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dogm() {
        this(3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dogp
    public final /* bridge */ /* synthetic */ boolean a(dogj dogjVar) {
        dohm dohmVar = (dohm) dogjVar;
        if (fdbq.f(dohmVar, dohj.a)) {
            return this.a;
        }
        if (fdbq.f(dohmVar, dogx.a)) {
            return this.b;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dogm)) {
            return false;
        }
        dogm dogmVar = (dogm) obj;
        return this.a == dogmVar.a && this.b == dogmVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (dogl.a(this.a) * 31) + dogl.a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Image(supportsWebP=" + this.a + ", supportsHEIF=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dogm(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR 
      (wrap:boolean:?: TERNARY null = ((1 int) == (wrap:int:0x0001: ARITH (r3v0 int) & (1 int) A[WRAPPED])) ? true : false)
      false
     A[MD:(boolean, boolean):void (m)] (LINE:3) call: dogm.<init>(boolean, boolean):void type: THIS */
    public /* synthetic */ dogm(int i) {
        this(1 == (i & 1), false);
    }
}
