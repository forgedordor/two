package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diio implements diip {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    private final String e;
    private final fdap f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public diio(String str, int i, int i2, String str2, boolean z, fdap fdapVar) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.e = str2;
        this.d = z;
        this.f = fdapVar;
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
        return new diio(this.a, i, i2, this.e, this.d, this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final String d() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final fdap e() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof diio)) {
            return false;
        }
        diio diioVar = (diio) obj;
        return fdbq.f(this.a, diioVar.a) && this.b == diioVar.b && this.c == diioVar.c && fdbq.f(this.e, diioVar.e) && this.d == diioVar.d && fdbq.f(this.f, diioVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.e;
        int iHashCode2 = (((((((iHashCode + this.b) * 31) + this.c) * 31) + (str == null ? 0 : str.hashCode())) * 31) + (true != this.d ? 1237 : 1231)) * 31;
        fdap fdapVar = this.f;
        return iHashCode2 + (fdapVar != null ? fdapVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Url(url=" + this.a + ", start=" + this.b + ", end=" + this.c + ", onClickLabel=" + this.e + ", usePrimaryColor=" + this.d + ", onClick=" + this.f + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0013: CONSTRUCTOR 
      (r9v0 java.lang.String)
      (r10v0 int)
      (r11v0 int)
      (null java.lang.String)
      (wrap:boolean:0x0007: TERNARY null = ((wrap:int:0x0000: ARITH (r13v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? true : false)
      (wrap:fdap:?: TERNARY null = ((wrap:int:0x0008: ARITH (r13v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (null fdap) : (r12v0 fdap))
     A[MD:(java.lang.String, int, int, java.lang.String, boolean, fdap):void (m)] (LINE:2) call: diio.<init>(java.lang.String, int, int, java.lang.String, boolean, fdap):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ diio(String str, int i, int i2, fdap fdapVar, int i3) {
        this(str, i, i2, null, (i3 & 16) != 0, (i3 & 32) != 0 ? null : fdapVar);
    }
}
