package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlpq implements dlps {
    public final dlow a;
    private final boolean b;
    private final float c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlpq() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dlpq)) {
            return false;
        }
        dlpq dlpqVar = (dlpq) obj;
        return this.b == dlpqVar.b && Float.compare(this.c, dlpqVar.c) == 0 && fdbq.f(this.a, dlpqVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((true != this.b ? 1237 : 1231) * 31) + Float.floatToIntBits(this.c)) * 31) + this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "LoadingInProgress(visible=" + this.b + ", loadingProgress=" + this.c + ", flags=" + this.a + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dlpq(boolean z, float f, dlow dlowVar) {
        this.b = z;
        this.c = f;
        this.a = dlowVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0008: CONSTRUCTOR 
      true
      (0.0f float)
      (wrap:dlow:0x0003: CONSTRUCTOR (null byte[]) A[MD:(byte[]):void (m), WRAPPED] (LINE:3) call: dlow.<init>(byte[]):void type: CONSTRUCTOR)
     A[MD:(boolean, float, dlow):void (m)] (LINE:4) call: dlpq.<init>(boolean, float, dlow):void type: THIS */
    public /* synthetic */ dlpq(byte[] bArr) {
        this(true, 0.0f, new dlow(null));
    }
}
