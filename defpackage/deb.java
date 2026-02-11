package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class deb implements hsf {
    public deh a;
    public long b;
    public long c;
    public boolean d;
    public final dib e;
    private final hox f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public deb(dib dibVar, Object obj, deh dehVar, long j, long j2, boolean z) {
        this.e = dibVar;
        this.f = new hpl(obj, hsi.a);
        this.a = dehVar != null ? dei.a(dehVar) : dec.a(dibVar, obj);
        this.b = j;
        this.c = j2;
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hsf
    public final Object a() {
        return this.f.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b() {
        return this.e.b.invoke(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Object obj) {
        this.f.b(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AnimationState(value=" + a() + ", velocity=" + b() + ", isRunning=" + this.d + ", lastFrameTimeNanos=" + this.b + ", finishedTimeNanos=" + this.c + ')';
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000d: CONSTRUCTOR 
      (r10v0 dib)
      (r11v0 java.lang.Object)
      (wrap:deh:?: TERNARY null = ((wrap:int:0x0000: ARITH (r13v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null deh) : (r12v0 deh))
      (Long.MIN_VALUE long)
      (Long.MIN_VALUE long)
      false
     A[MD:(dib, java.lang.Object, deh, long, long, boolean):void (m)] (LINE:3) call: deb.<init>(dib, java.lang.Object, deh, long, long, boolean):void type: THIS */
    public /* synthetic */ deb(dib dibVar, Object obj, deh dehVar, int i) {
        this(dibVar, obj, (i & 4) != 0 ? null : dehVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
