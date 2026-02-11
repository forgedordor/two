package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dgi implements dew {
    public final float a;
    public final float b;
    public final Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgi() {
        this(null, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ddz
    public final /* synthetic */ diw a(dib dibVar) {
        Object obj = this.c;
        return new djk(this.a, this.b, obj == null ? null : (deh) dibVar.a.invoke(obj));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof dgi)) {
            return false;
        }
        dgi dgiVar = (dgi) obj;
        return dgiVar.a == this.a && dgiVar.b == this.b && fdbq.f(dgiVar.c, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Object obj = this.c;
        return ((((obj != null ? obj.hashCode() : 0) * 31) + Float.floatToIntBits(this.a)) * 31) + Float.floatToIntBits(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dgi(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0016: CONSTRUCTOR 
      (wrap:float:?: TERNARY null = ((1 int) != (wrap:int:0x0000: ARITH (r5v0 int) & (1 int) A[WRAPPED])) ? (0.0f float) : (1.0f float))
      (wrap:float:?: TERNARY null = ((wrap:int:0x000a: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (1500.0f float) : (0.0f float))
      (wrap:java.lang.Object:?: TERNARY null = ((wrap:int:0x0011: ARITH (r5v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Object) : (r4v0 java.lang.Object))
     A[MD:(float, float, java.lang.Object):void (m)] (LINE:3) call: dgi.<init>(float, float, java.lang.Object):void type: THIS */
    public /* synthetic */ dgi(Object obj, int i) {
        this(1 != (i & 1) ? 0.0f : 1.0f, (i & 2) != 0 ? 1500.0f : 0.0f, (i & 4) != 0 ? null : obj);
    }
}
