package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diin implements diip {
    public final dijs a;
    public final int b;
    public final int c;
    private final String d;
    private final fdap e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public diin(dijs dijsVar, int i, int i2, String str, fdap fdapVar) {
        dijsVar.getClass();
        this.a = dijsVar;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final int a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final int b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final /* bridge */ /* synthetic */ diip c(int i, int i2) {
        return new diin(this.a, i, i2, this.d, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final String d() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final fdap e() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof diin)) {
            return false;
        }
        diin diinVar = (diin) obj;
        return this.a == diinVar.a && this.b == diinVar.b && this.c == diinVar.c && fdbq.f(this.d, diinVar.d) && fdbq.f(this.e, diinVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.d;
        int iHashCode2 = (((((iHashCode + this.b) * 31) + this.c) * 31) + (str == null ? 0 : str.hashCode())) * 31;
        fdap fdapVar = this.e;
        return iHashCode2 + (fdapVar != null ? fdapVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Standard(type=" + this.a + ", start=" + this.b + ", end=" + this.c + ", onClickLabel=" + this.d + ", onClick=" + this.e + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000b: CONSTRUCTOR 
      (r7v0 dijs)
      (r8v0 int)
      (r9v0 int)
      (wrap:java.lang.String:?: CAST (java.lang.String) (null java.lang.String))
      (wrap:fdap:?: TERNARY null = ((wrap:int:0x0000: ARITH (r11v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null fdap) : (r10v0 fdap))
     A[MD:(dijs, int, int, java.lang.String, fdap):void (m)] (LINE:2) call: diin.<init>(dijs, int, int, java.lang.String, fdap):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ diin(dijs dijsVar, int i, int i2, fdap fdapVar, int i3) {
        this(dijsVar, i, i2, (String) null, (i3 & 16) != 0 ? null : fdapVar);
    }
}
