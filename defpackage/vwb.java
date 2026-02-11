package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vwb implements vwf {
    public final vvy a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vwb() {
        this((vvy) null, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vwb)) {
            return false;
        }
        vwb vwbVar = (vwb) obj;
        return this.a == vwbVar.a && fdbq.f(this.b, vwbVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Emotive(screen=" + this.a + ", initialSearchTerm=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public vwb(vvy vvyVar, String str) {
        vvyVar.getClass();
        this.a = vvyVar;
        this.b = str;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0007: CONSTRUCTOR 
      (wrap:vvy:?: TERNARY null = ((wrap:int:0x0000: ARITH (r2v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:vvy:0x0004: SGET  A[WRAPPED] (LINE:3) vwh.a vvy) : (r1v0 vvy))
      (wrap:java.lang.String:?: CAST (java.lang.String) (null java.lang.String))
     A[MD:(vvy, java.lang.String):void (m)] (LINE:3) call: vwb.<init>(vvy, java.lang.String):void type: THIS */
    public /* synthetic */ vwb(vvy vvyVar, int i) {
        this((i & 1) != 0 ? vwh.a : vvyVar, (String) null);
    }
}
