package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lsz {
    public static final lsz a = new lsz(0.0f, 3);
    public final float b;
    public final float c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lsz() {
        this(0.0f, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public lsz(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR 
      (wrap:float:?: TERNARY null = ((1 int) == (wrap:int:0x0001: ARITH (r4v0 int) & (1 int) A[WRAPPED])) ? (0.0f float) : (r3v0 float))
      (0.0f float)
     A[MD:(float, float):void (m)] (LINE:3) call: lsz.<init>(float, float):void type: THIS */
    public /* synthetic */ lsz(float f, int i) {
        this(1 == (i & 1) ? 0.0f : f, 0.0f);
    }
}
