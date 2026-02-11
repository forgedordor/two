package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class inx extends inz {
    public int a;
    private final ijp b;
    private final long c;
    private final long d;
    private final long e;
    private float f;
    private ijf g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public inx(ijp ijpVar, long j) {
        int i;
        int i2;
        this.b = ijpVar;
        this.c = 0L;
        this.d = j;
        this.a = 1;
        if (kjb.a(0L) < 0 || kjb.b(0L) < 0 || (i = (int) (j >> 32)) < 0 || (i2 = (int) (4294967295L & j)) < 0 || i > ijpVar.c() || i2 > ijpVar.b()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.e = j;
        this.f = 1.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.inz
    public final long a() {
        return kjh.d(this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.inz
    protected final void b(imz imzVar) {
        imy.k(imzVar, this.b, this.d, (Math.round(Float.intBitsToFloat((int) (imzVar.b() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (imzVar.b() & 4294967295L))) & 4294967295L), this.f, this.g, this.a, 328);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.inz
    protected final void c(float f) {
        this.f = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.inz
    protected final void d(ijf ijfVar) {
        this.g = ijfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof inx)) {
            return false;
        }
        inx inxVar = (inx) obj;
        if (!fdbq.f(this.b, inxVar.b)) {
            return false;
        }
        long j = inxVar.c;
        return kjb.f(0L, 0L) && kjg.e(this.d, inxVar.d) && ijl.a(this.a, inxVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((this.b.hashCode() * 31) + kja.a(0L)) * 31) + kjf.a(this.d)) * 31) + this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.b);
        sb.append(", srcOffset=");
        sb.append((Object) kjb.e(0L));
        sb.append(", srcSize=");
        sb.append((Object) kjg.c(this.d));
        sb.append(", filterQuality=");
        int i = this.a;
        sb.append((Object) (ijl.a(i, 0) ? "None" : ijl.a(i, 1) ? "Low" : ijl.a(i, 2) ? "Medium" : ijl.a(i, 3) ? "High" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0014: CONSTRUCTOR 
      (r7v0 ijp)
      (wrap:long:0x0013: ARITH (wrap:long:0x000c: ARITH (wrap:int:0x0000: INVOKE (r7v0 ijp) INTERFACE call: ijp.c():int A[DONT_GENERATE, MD:():int (m), REMOVE, WRAPPED] (LINE:7)) << (32 long) A[WRAPPED] (LINE:7)) | (wrap:long:0x0012: ARITH (wrap:int:0x0005: INVOKE (r7v0 ijp) INTERFACE call: ijp.b():int A[DONT_GENERATE, MD:():int (m), REMOVE, WRAPPED]) & (4294967295L long) A[WRAPPED]) A[WRAPPED])
     A[MD:(ijp, long):void (m)] (LINE:8) call: inx.<init>(ijp, long):void type: THIS */
    public /* synthetic */ inx(ijp ijpVar) {
        this(ijpVar, (ijpVar.c() << 32) | (ijpVar.b() & 4294967295L));
    }
}
