package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class hty {
    public final int b;
    public final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hty(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    protected abstract void a(hud hudVar, hlw hlwVar, hre hreVar, hqs hqsVar, htz htzVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected hlv b(hud hudVar) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        int i = fdcj.a;
        String strC = new fdbi(getClass()).c();
        return strC == null ? "" : strC;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000c: CONSTRUCTOR 
      (wrap:int:?: TERNARY null = ((1 int) == (wrap:int:0x0000: ARITH (r6v0 int) & (1 int) A[WRAPPED])) ? (0 int) : (r4v0 int))
      (wrap:int:?: TERNARY null = ((wrap:int:0x0007: ARITH (r6v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r5v0 int))
     A[MD:(int, int):void (m)] (LINE:2) call: hty.<init>(int, int):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ hty(int i, int i2, int i3) {
        this(1 == (i3 & 1) ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
