package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fddm implements fddn {
    private final float a;
    private final float b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fddm(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:float:0x0002: INVOKE (wrap:java.lang.Number:0x0000: CHECK_CAST (java.lang.Number) (r0v0 java.lang.Comparable)) VIRTUAL call: java.lang.Number.floatValue():float A[MD:():float (c), WRAPPED] (LINE:3)) <= (wrap:float:0x0008: INVOKE (wrap:java.lang.Number:0x0006: CHECK_CAST (java.lang.Number) (r1v0 java.lang.Comparable)) VIRTUAL call: java.lang.Number.floatValue():float A[MD:():float (c), WRAPPED] (LINE:9))) ? true : false */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: java.lang.Comparable */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Comparable */
    /* JADX WARN: Multi-variable type inference failed */
    public static final /* bridge */ /* synthetic */ boolean e(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fddn
    public final boolean a() {
        return this.a > this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fddn
    public final /* bridge */ /* synthetic */ Comparable b() {
        return Float.valueOf(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fddn
    public final /* bridge */ /* synthetic */ Comparable c() {
        return Float.valueOf(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Comparable */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* bridge */ /* synthetic */ boolean d(Comparable comparable) {
        float fFloatValue = ((Number) comparable).floatValue();
        return fFloatValue >= this.a && fFloatValue <= this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof fddm) {
            if (a() && ((fddm) obj).a()) {
                return true;
            }
            fddm fddmVar = (fddm) obj;
            return this.a == fddmVar.a && this.b == fddmVar.b;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a + ".." + this.b;
    }
}
