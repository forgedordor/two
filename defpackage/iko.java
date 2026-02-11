package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iko {
    public static final iko a = new iko();
    public final long b;
    public final long c;
    public final float d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public iko(long j, long j2, float f) {
        this.b = j;
        this.c = j2;
        this.d = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iko)) {
            return false;
        }
        long j = this.b;
        iko ikoVar = (iko) obj;
        long j2 = ikoVar.b;
        long j3 = ije.a;
        return fcts.a(j, j2) && ihs.h(this.c, ikoVar.c) && this.d == ikoVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = ije.a;
        return (((fctr.a(this.b) * 31) + ihr.a(this.c)) * 31) + Float.floatToIntBits(this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Shadow(color=" + ((Object) ije.g(this.b)) + ", offset=" + ((Object) ihs.g(this.c)) + ", blurRadius=" + this.d + ')';
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000d: CONSTRUCTOR 
      (wrap:long:0x0005: INVOKE (4278190080L long) STATIC call: ijg.d(long):long A[MD:(long):long (m), WRAPPED] (LINE:2))
      (0 long)
      (0.0f float)
     A[MD:(long, long, float):void (m)] (LINE:3) call: iko.<init>(long, long, float):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ iko() {
        this(ijg.d(4278190080L), 0L, 0.0f);
    }
}
