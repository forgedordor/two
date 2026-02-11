package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnuz {
    public final float a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnuz() {
        this(0.0f, false, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dnuz)) {
            return false;
        }
        dnuz dnuzVar = (dnuz) obj;
        return Float.compare(this.a, dnuzVar.a) == 0 && this.b == dnuzVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Configuration(smallSegmentRatio=" + this.a + ", enableEmotifyActivityEdgeToEdgeDisplay=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dnuz(float f, boolean z) {
        this.a = f;
        this.b = z;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000c: CONSTRUCTOR 
      (wrap:float:?: TERNARY null = ((1 int) == (wrap:int:0x0000: ARITH (r5v0 int) & (1 int) A[WRAPPED])) ? (0.0f float) : (r3v0 float))
      (wrap:boolean:0x000b: ARITH (r4v0 boolean) & (wrap:boolean:?: TERNARY null = ((wrap:int:0x0006: ARITH (r5v0 int) & (2 int) A[WRAPPED]) == (0 int)) ? true : false) A[WRAPPED])
     A[MD:(float, boolean):void (m)] (LINE:3) call: dnuz.<init>(float, boolean):void type: THIS */
    public /* synthetic */ dnuz(float f, boolean z, int i) {
        this(1 == (i & 1) ? 0.0f : f, z & ((i & 2) == 0));
    }
}
