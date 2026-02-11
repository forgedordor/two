package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dia implements der {
    private final int a;
    private final int b;
    private final des c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dia() {
        this(0, (des) null, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ddz
    public final /* bridge */ /* synthetic */ diw a(dib dibVar) {
        return c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.der
    public final /* bridge */ /* synthetic */ djb b(dib dibVar) {
        return c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final djl c() {
        return new djl(this.a, this.b, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof dia)) {
            return false;
        }
        dia diaVar = (dia) obj;
        return diaVar.a == this.a && diaVar.b == this.b && fdbq.f(diaVar.c, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a * 31) + this.c.hashCode()) * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dia(int i, int i2, des desVar) {
        this.a = i;
        this.b = i2;
        this.c = desVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000d: CONSTRUCTOR 
      (wrap:int:?: TERNARY null = ((1 int) == (wrap:int:0x0007: ARITH (r4v0 int) & (1 int) A[WRAPPED])) ? (300 int) : (r2v0 int))
      (0 int)
      (wrap:des:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:des:0x0004: SGET  A[WRAPPED] (LINE:3) dev.a des) : (r3v0 des))
     A[MD:(int, int, des):void (m)] (LINE:4) call: dia.<init>(int, int, des):void type: THIS */
    public /* synthetic */ dia(int i, des desVar, int i2) {
        this(1 == (i2 & 1) ? 300 : i, 0, (i2 & 4) != 0 ? dev.a : desVar);
    }
}
