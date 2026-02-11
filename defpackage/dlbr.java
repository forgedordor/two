package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlbr {
    public final boolean a;
    public final String b;
    public final String c;
    public final boolean d;
    public final fdae e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlbr(boolean z, String str, String str2, boolean z2, fdae fdaeVar) {
        this.a = z;
        this.b = str;
        this.c = str2;
        this.d = z2;
        this.e = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ dlbr a(dlbr dlbrVar, boolean z, String str, String str2, fdae fdaeVar, int i) {
        if ((i & 1) != 0) {
            z = dlbrVar.a;
        }
        boolean z2 = z;
        if ((i & 2) != 0) {
            str = dlbrVar.b;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = dlbrVar.c;
        }
        String str4 = str2;
        boolean z3 = (i & 8) != 0 ? dlbrVar.d : false;
        if ((i & 16) != 0) {
            fdaeVar = dlbrVar.e;
        }
        fdae fdaeVar2 = fdaeVar;
        fdaeVar2.getClass();
        return new dlbr(z2, str3, str4, z3, fdaeVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dlbr)) {
            return false;
        }
        dlbr dlbrVar = (dlbr) obj;
        return this.a == dlbrVar.a && fdbq.f(this.b, dlbrVar.b) && fdbq.f(this.c, dlbrVar.c) && this.d == dlbrVar.d && fdbq.f(this.e, dlbrVar.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.b;
        int iHashCode = str == null ? 0 : str.hashCode();
        boolean z = this.a;
        String str2 = this.c;
        return (((((((dlbq.a(z) * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + dlbq.a(this.d)) * 31) + this.e.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ScrollToBottomUiData(isVisible=" + this.a + ", contentDescription=" + this.b + ", text=" + this.c + ", useSurfaceContainer=" + this.d + ", onClick=" + this.e + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0013: CONSTRUCTOR 
      false
      (r7v0 java.lang.String)
      (wrap:java.lang.String:0x0005: TERNARY null = ((wrap:int:0x0000: ARITH (r11v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r8v0 java.lang.String))
      (wrap:boolean:0x000e: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0006: ARITH (r11v0 int) & (8 int) A[WRAPPED]) == (0 int)) ? true : false) & (r9v0 boolean) A[WRAPPED])
      (r10v0 fdae)
     A[MD:(boolean, java.lang.String, java.lang.String, boolean, fdae):void (m)] (LINE:2) call: dlbr.<init>(boolean, java.lang.String, java.lang.String, boolean, fdae):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dlbr(String str, String str2, boolean z, fdae fdaeVar, int i) {
        this(false, str, (i & 4) != 0 ? null : str2, ((i & 8) == 0) & z, fdaeVar);
    }
}
