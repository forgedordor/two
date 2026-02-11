package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dknq implements dknr {
    public final Float a;
    public final fdae b;
    public final boolean c;
    public final dknp d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dknq(Float f, fdae fdaeVar, boolean z, dknp dknpVar) {
        this.a = f;
        this.b = fdaeVar;
        this.c = z;
        this.d = dknpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dknq)) {
            return false;
        }
        dknq dknqVar = (dknq) obj;
        return fdbq.f(this.a, dknqVar.a) && fdbq.f(this.b, dknqVar.b) && this.c == dknqVar.c && fdbq.f(this.d, dknqVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Float f = this.a;
        return ((((((f == null ? 0 : f.hashCode()) * 31) + this.b.hashCode()) * 31) + (true != this.c ? 1237 : 1231)) * 31) + this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Transferring(progressPercentage=" + this.a + ", onCancelButtonClicked=" + this.b + ", isPreprocessing=" + this.c + ", flags=" + this.d + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0007: CONSTRUCTOR 
      (r3v0 java.lang.Float)
      (r4v0 fdae)
      false
      (wrap:dknp:0x0003: CONSTRUCTOR (wrap:byte[]:?: CAST (byte[]) (null byte[])) A[MD:(byte[]):void (m), WRAPPED] (LINE:2) call: dknp.<init>(byte[]):void type: CONSTRUCTOR)
     A[MD:(java.lang.Float, fdae, boolean, dknp):void (m)] (LINE:3) call: dknq.<init>(java.lang.Float, fdae, boolean, dknp):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dknq(Float f, fdae fdaeVar) {
        this(f, fdaeVar, false, new dknp((byte[]) null));
    }
}
