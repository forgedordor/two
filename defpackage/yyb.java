package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yyb {
    public final qrz a;
    public final int b;
    public final float c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yyb(qrz qrzVar, int i, float f) {
        this.a = qrzVar;
        this.b = i;
        this.c = f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yyb)) {
            return false;
        }
        yyb yybVar = (yyb) obj;
        return fdbq.f(this.a, yybVar.a) && this.b == yybVar.b && Float.compare(this.c, yybVar.c) == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + Float.floatToIntBits(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ReactionAnimation(animation=" + this.a + ", label=" + this.b + ", scale=" + this.c + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r2v0 qrz), (r3v0 int), (1.0f float) A[MD:(qrz, int, float):void (m)] (LINE:2) call: yyb.<init>(qrz, int, float):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ yyb(qrz qrzVar, int i) {
        this(qrzVar, i, 1.0f);
    }
}
