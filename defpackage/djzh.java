package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djzh implements djvp, dijt {
    public final String a;
    public final djrr b;
    public final Integer c;
    public final List d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djzh(String str, djrr djrrVar, Integer num, List list, boolean z) {
        list.getClass();
        this.a = str;
        this.b = djrrVar;
        this.c = num;
        this.d = list;
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dijt
    public final /* bridge */ /* synthetic */ String a() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dijt
    public final String e() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djzh)) {
            return false;
        }
        djzh djzhVar = (djzh) obj;
        return fdbq.f(this.a, djzhVar.a) && this.b == djzhVar.b && fdbq.f(this.c, djzhVar.c) && fdbq.f(this.d, djzhVar.d) && this.e == djzhVar.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dijt
    public final List f() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        djrr djrrVar = this.b;
        int iHashCode2 = (iHashCode + (djrrVar == null ? 0 : djrrVar.hashCode())) * 31;
        Integer num = this.c;
        return ((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + this.d.hashCode()) * 31) + (true != this.e ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "InfoListItemUiData(text=" + this.a + ", icon=" + this.b + ", iconTint=" + this.c + ", annotations=" + this.d + ", isError=" + this.e + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0019: CONSTRUCTOR 
      (r7v0 java.lang.String)
      (wrap:djrr:0x000c: TERNARY null = ((wrap:int:0x0007: ARITH (r11v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null djrr) : (r8v0 djrr))
      (wrap:java.lang.Integer:?: CAST (java.lang.Integer) (null java.lang.Integer))
      (wrap:java.util.List:0x0006: TERNARY null = ((wrap:int:0x0000: ARITH (r11v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.List:0x0004: SGET  A[WRAPPED] (LINE:2) fcvo.a fcvo) : (r9v0 java.util.List))
      (wrap:boolean:0x0015: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x000d: ARITH (r11v0 int) & (16 int) A[WRAPPED]) == (0 int)) ? true : false) & (r10v0 boolean) A[WRAPPED])
     A[MD:(java.lang.String, djrr, java.lang.Integer, java.util.List, boolean):void (m)] (LINE:2) call: djzh.<init>(java.lang.String, djrr, java.lang.Integer, java.util.List, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ djzh(String str, djrr djrrVar, List list, boolean z, int i) {
        this(str, (i & 2) != 0 ? null : djrrVar, (Integer) null, (i & 8) != 0 ? fcvo.a : list, ((i & 16) == 0) & z);
    }
}
