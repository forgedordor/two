package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tdj implements Comparable {
    public final boolean a;
    public final boolean b;
    private final int c;
    private final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tdj(int i, boolean z, boolean z2, boolean z3) {
        this.c = i;
        this.d = z;
        this.a = z2;
        this.b = z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        tdj tdjVar = (tdj) obj;
        tdjVar.getClass();
        return fdbq.a(this.c, tdjVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tdj)) {
            return false;
        }
        tdj tdjVar = (tdj) obj;
        return this.c == tdjVar.c && this.d == tdjVar.d && this.a == tdjVar.a && this.b == tdjVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int i = this.c;
        boolean z = this.b;
        return (((((i * 31) + tdi.a(this.d)) * 31) + tdi.a(this.a)) * 31) + tdi.a(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BannerPriority(weight=" + this.c + ", canBeShownAgain=" + this.d + ", canShowAfterAnotherBanner=" + this.a + ", anyOtherBannersCanShowAfterThis=" + this.b + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0016: CONSTRUCTOR 
      (r5v0 int)
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0000: ARITH (r6v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? true : false)
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0009: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? true : false)
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0010: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? true : false)
     A[MD:(int, boolean, boolean, boolean):void (m)] (LINE:2) call: tdj.<init>(int, boolean, boolean, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ tdj(int i, int i2) {
        this(i, (i2 & 2) != 0, (i2 & 4) != 0, (i2 & 8) != 0);
    }
}
