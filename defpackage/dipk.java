package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dipk {
    public final float a;
    public final fdap b;
    public final fdae c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dipk() {
        this(0.0f, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dipk)) {
            return false;
        }
        dipk dipkVar = (dipk) obj;
        return Float.compare(this.a, dipkVar.a) == 0 && fdbq.f(this.b, dipkVar.b) && fdbq.f(this.c, dipkVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((Float.floatToIntBits(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "PlaybackUiData(progress=" + this.a + ", onSeek=" + this.b + ", onSeekFinished=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dipk(float f, fdap fdapVar, fdae fdaeVar) {
        fdapVar.getClass();
        fdaeVar.getClass();
        this.a = f;
        this.b = fdapVar;
        this.c = fdaeVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000f: CONSTRUCTOR 
      (wrap:float:?: TERNARY null = ((1 int) == (wrap:int:0x000b: ARITH (r5v0 int) & (1 int) A[WRAPPED])) ? (0.0f float) : (r4v0 float))
      (wrap:fdap:0x0002: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:3) call: dipi.<init>():void type: CONSTRUCTOR)
      (wrap:fdae:0x0007: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dipj.<init>():void type: CONSTRUCTOR)
     A[MD:(float, fdap, fdae):void (m)] (LINE:3) call: dipk.<init>(float, fdap, fdae):void type: THIS */
    public /* synthetic */ dipk(float f, int i) {
        this(1 == (i & 1) ? 0.0f : f, new fdap() { // from class: dipi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((Float) obj).floatValue();
                return fctx.a;
            }
        }, new fdae() { // from class: dipj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        });
    }
}
