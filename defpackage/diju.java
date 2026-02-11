package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diju implements dijt {
    public final String a;
    private final List b;
    private final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public diju(String str, List list, String str2) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = list;
        this.c = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dijt
    public final String a() {
        return this.c;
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
        if (!(obj instanceof diju)) {
            return false;
        }
        diju dijuVar = (diju) obj;
        return fdbq.f(this.a, dijuVar.a) && fdbq.f(this.b, dijuVar.b) && fdbq.f(this.c, dijuVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dijt
    public final List f() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        String str = this.c;
        return (iHashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AnnotationUiDataImpl(text=" + this.a + ", annotations=" + this.b + ", contentDescription=" + this.c + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0007: CONSTRUCTOR 
      (r1v0 java.lang.String)
      (wrap:java.util.List:?: TERNARY null = ((wrap:int:0x0000: ARITH (r3v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.List:0x0004: SGET  A[WRAPPED] (LINE:2) fcvo.a fcvo) : (r2v0 java.util.List))
      (wrap:java.lang.String:?: CAST (java.lang.String) (null java.lang.String))
     A[MD:(java.lang.String, java.util.List, java.lang.String):void (m)] (LINE:2) call: diju.<init>(java.lang.String, java.util.List, java.lang.String):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ diju(String str, List list, int i) {
        this(str, (i & 2) != 0 ? fcvo.a : list, (String) null);
    }
}
