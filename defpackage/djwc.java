package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djwc implements djvp {
    public final String a;
    public final String b;
    public final List c;
    public final boolean d;
    public final boolean e;
    public final fdae f;
    public final int g;
    public final icc h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djwc(String str, String str2, List list, boolean z, boolean z2, fdae fdaeVar, icc iccVar, int i) {
        list.getClass();
        fdaeVar.getClass();
        iccVar.getClass();
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = z;
        this.e = z2;
        this.f = fdaeVar;
        this.h = iccVar;
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ djwc a(djwc djwcVar, String str, String str2, List list, boolean z, fdae fdaeVar, icc iccVar, int i) {
        if ((i & 1) != 0) {
            str = djwcVar.a;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            str2 = djwcVar.b;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            list = djwcVar.c;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            z = djwcVar.d;
        }
        boolean z2 = z;
        boolean z3 = (i & 16) != 0 ? djwcVar.e : false;
        if ((i & 32) != 0) {
            fdaeVar = djwcVar.f;
        }
        fdae fdaeVar2 = fdaeVar;
        icc iccVar2 = (i & 64) != 0 ? djwcVar.h : iccVar;
        int i2 = djwcVar.g;
        str3.getClass();
        list2.getClass();
        fdaeVar2.getClass();
        iccVar2.getClass();
        return new djwc(str3, str4, list2, z2, z3, fdaeVar2, iccVar2, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djwc)) {
            return false;
        }
        djwc djwcVar = (djwc) obj;
        return fdbq.f(this.a, djwcVar.a) && fdbq.f(this.b, djwcVar.b) && fdbq.f(this.c, djwcVar.c) && this.d == djwcVar.d && this.e == djwcVar.e && fdbq.f(this.f, djwcVar.f) && fdbq.f(this.h, djwcVar.h) && this.g == djwcVar.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.c.hashCode()) * 31) + djwa.a(this.d)) * 31) + djwa.a(this.e)) * 31) + this.f.hashCode()) * 31) + this.h.hashCode()) * 31) + this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CheckboxListItemUiData(title=" + this.a + ", subtitle=" + this.b + ", subtitleAnnotations=" + this.c + ", isChecked=" + this.d + ", useTrailingCheckbox=" + this.e + ", onToggle=" + this.f + ", verticalAlignment=" + this.h + ", titleMaxLines=" + this.g + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0042: CONSTRUCTOR 
      (r10v0 java.lang.String)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0032: ARITH (r18v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r11v0 java.lang.String))
      (wrap:java.util.List:0x0008: TERNARY null = ((wrap:int:0x0002: ARITH (r18v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.List:0x0006: SGET  A[WRAPPED] (LINE:2) fcvo.a fcvo) : (r12v0 java.util.List))
      (wrap:boolean:0x0012: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0009: ARITH (r18v0 int) & (8 int) A[WRAPPED]) == (0 int)) ? true : false) & (r13v0 boolean) A[WRAPPED])
      (wrap:boolean:0x001a: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0014: ARITH (r18v0 int) & (16 int) A[WRAPPED]) == (0 int)) ? true : false) & (r14v0 boolean) A[WRAPPED])
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x001c: ARITH (r18v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0025: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: djwb.<init>():void type: CONSTRUCTOR) : (r15v0 fdae))
      (wrap:icc:?: TERNARY null = ((wrap:int:0x0028: ARITH (r18v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x002e: SGET  A[WRAPPED] ibw.n icc) : (r16v0 icc))
      (wrap:int:?: TERNARY null = ((wrap:int:0x0037: ARITH (r18v0 int) & (128 int) A[WRAPPED]) != (0 int)) ? (1 int) : (r17v0 int))
     A[MD:(java.lang.String, java.lang.String, java.util.List, boolean, boolean, fdae, icc, int):void (m)] (LINE:2) call: djwc.<init>(java.lang.String, java.lang.String, java.util.List, boolean, boolean, fdae, icc, int):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ djwc(String str, String str2, List list, boolean z, boolean z2, fdae fdaeVar, icc iccVar, int i, int i2) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? fcvo.a : list, ((i2 & 8) == 0) & z, ((i2 & 16) == 0) & z2, (i2 & 32) != 0 ? new fdae() { // from class: djwb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        } : fdaeVar, (i2 & 64) != 0 ? ibw.n : iccVar, (i2 & 128) != 0 ? 1 : i);
    }
}
