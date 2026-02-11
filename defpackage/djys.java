package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djys implements djyu {
    public final dkri a;
    public final String b;
    public final String c;
    public final boolean d;
    public final List e;
    public final fdae f;
    public final djyo g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djys(dkri dkriVar, String str, String str2, boolean z, List list, fdae fdaeVar, djyo djyoVar) {
        this.a = dkriVar;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = list;
        this.f = fdaeVar;
        this.g = djyoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djys)) {
            return false;
        }
        djys djysVar = (djys) obj;
        return fdbq.f(this.a, djysVar.a) && fdbq.f(this.b, djysVar.b) && fdbq.f(this.c, djysVar.c) && this.d == djysVar.d && fdbq.f(this.e, djysVar.e) && fdbq.f(this.f, djysVar.f) && fdbq.f(this.g, djysVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + (true != this.d ? 1237 : 1231)) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Selectable(monogram=" + this.a + ", title=" + this.b + ", subtitle=" + this.c + ", isSelected=" + this.d + ", annotations=" + this.e + ", onToggle=" + this.f + ", flags=" + this.g + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0009: CONSTRUCTOR 
      (r9v0 dkri)
      (r10v0 java.lang.String)
      (r11v0 java.lang.String)
      (r12v0 boolean)
      (wrap:fcvo:0x0000: SGET  A[WRAPPED] (LINE:2) fcvo.a fcvo)
      (r13v0 fdae)
      (r14v0 djyo)
     A[MD:(dkri, java.lang.String, java.lang.String, boolean, java.util.List, fdae, djyo):void (m)] (LINE:2) call: djys.<init>(dkri, java.lang.String, java.lang.String, boolean, java.util.List, fdae, djyo):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ djys(dkri dkriVar, String str, String str2, boolean z, fdae fdaeVar, djyo djyoVar) {
        this(dkriVar, str, str2, z, fcvo.a, fdaeVar, djyoVar);
    }
}
