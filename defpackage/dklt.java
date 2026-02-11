package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dklt {
    public final fdau a;
    public final fdat b;
    public final fdau c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dklt() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dklt)) {
            return false;
        }
        dklt dkltVar = (dklt) obj;
        return fdbq.f(this.a, dkltVar.a) && fdbq.f(this.b, dkltVar.b) && fdbq.f(this.c, dkltVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        fdau fdauVar = this.c;
        return (iHashCode * 31) + (fdauVar == null ? 0 : fdauVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MetatextStyleData(getColor=" + this.a + ", getReadIconTint=" + this.b + ", textTruncator=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dklt(fdau fdauVar, fdat fdatVar, fdau fdauVar2) {
        this.a = fdauVar;
        this.b = fdatVar;
        this.c = fdauVar2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (wrap:dklr:0x0000: SGET  A[WRAPPED] (LINE:3) dklr.a dklr)
      (wrap:dkls:0x0002: SGET  A[WRAPPED] dkls.a dkls)
      (null fdau)
     A[MD:(fdau, fdat, fdau):void (m)] (LINE:3) call: dklt.<init>(fdau, fdat, fdau):void type: THIS */
    public /* synthetic */ dklt(byte[] bArr) {
        this(dklr.a, dkls.a, null);
    }
}
