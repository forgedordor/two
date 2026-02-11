package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctvw {
    public final List a;
    public final List b;
    public final List c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctvw() {
        this(null, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ctvw)) {
            return false;
        }
        ctvw ctvwVar = (ctvw) obj;
        return fdbq.f(this.a, ctvwVar.a) && fdbq.f(this.b, ctvwVar.b) && fdbq.f(this.c, ctvwVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CombinedChipData(visibleNonRcsChips=" + this.a + ", visibleNonE2eeChips=" + this.b + ", totalChips=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ctvw(List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0015: CONSTRUCTOR 
      (wrap:fcvo:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0005: SGET  A[WRAPPED] (LINE:3) fcvo.a fcvo) : (null fcvo))
      (wrap:fcvo:?: TERNARY null = ((wrap:int:0x0009: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:fcvo:0x000d: SGET  A[WRAPPED] fcvo.a fcvo) : (null fcvo))
      (wrap:java.util.List:?: TERNARY null = ((wrap:int:0x000f: ARITH (r5v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.List:0x0013: SGET  A[WRAPPED] fcvo.a fcvo) : (r4v0 java.util.List))
     A[MD:(java.util.List, java.util.List, java.util.List):void (m)] (LINE:3) call: ctvw.<init>(java.util.List, java.util.List, java.util.List):void type: THIS */
    public /* synthetic */ ctvw(List list, int i) {
        this((i & 1) != 0 ? fcvo.a : null, (i & 2) != 0 ? fcvo.a : null, (i & 4) != 0 ? fcvo.a : list);
    }
}
