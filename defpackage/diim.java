package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diim implements diip {
    public final String a;
    public final String b;
    public final fdap c;
    private final int d;
    private final String e;
    private final int f;
    private final int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public diim(String str, String str2, int i, fdap fdapVar) {
        this.a = str;
        this.b = str2;
        this.d = i;
        this.e = null;
        this.c = fdapVar;
        this.f = i;
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final int a() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final int b() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final /* bridge */ /* synthetic */ diip c(int i, int i2) {
        return new diim(this.a, this.b, i, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final String d() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.diip
    public final fdap e() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof diim)) {
            return false;
        }
        diim diimVar = (diim) obj;
        if (!fdbq.f(this.a, diimVar.a) || !fdbq.f(this.b, diimVar.b) || this.d != diimVar.d) {
            return false;
        }
        String str = diimVar.e;
        return fdbq.f(null, null) && fdbq.f(this.c, diimVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        int i = this.d;
        fdap fdapVar = this.c;
        return ((iHashCode2 + i) * 961) + (fdapVar != null ? fdapVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Image(url=" + this.a + ", contentDescription=" + this.b + ", position=" + this.d + ", onClickLabel=null, onClick=" + this.c + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r1v0 java.lang.String)
      (r2v0 java.lang.String)
      (r3v0 int)
      (wrap:fdap:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null fdap) : (r4v0 fdap))
     A[MD:(java.lang.String, java.lang.String, int, fdap):void (m)] (LINE:2) call: diim.<init>(java.lang.String, java.lang.String, int, fdap):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ diim(String str, String str2, int i, fdap fdapVar, int i2) {
        this(str, str2, i, (i2 & 16) != 0 ? null : fdapVar);
    }
}
