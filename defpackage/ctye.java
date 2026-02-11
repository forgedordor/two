package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctye {
    public final String a;
    public final List b;
    public final fdae c;
    public final String d;
    public final ctqg e;
    public final ctyd f;
    public final fdae g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctye() {
        this((String) null, (List) null, (fdae) null, (String) null, (ctyd) null, (fdae) null, 127);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ctye)) {
            return false;
        }
        ctye ctyeVar = (ctye) obj;
        return fdbq.f(this.a, ctyeVar.a) && fdbq.f(this.b, ctyeVar.b) && fdbq.f(this.c, ctyeVar.c) && fdbq.f(this.d, ctyeVar.d) && fdbq.f(this.e, ctyeVar.e) && fdbq.f(this.f, ctyeVar.f) && fdbq.f(this.g, ctyeVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        String str = this.d;
        int iHashCode2 = ((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31;
        ctqg ctqgVar = this.e;
        int iHashCode3 = (((iHashCode2 + (ctqgVar == null ? 0 : ctqgVar.hashCode())) * 31) + this.f.hashCode()) * 31;
        fdae fdaeVar = this.g;
        return iHashCode3 + (fdaeVar != null ? fdaeVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ContactSuggestionListUiData(id=" + this.a + ", suggestionList=" + this.b + ", onSuggestionListInteractive=" + this.c + ", a11ySuggestionsTitle=" + this.d + ", emergencyRowUiData=" + this.e + ", flags=" + this.f + ", onShowingRcsCapabilitiesComplete=" + this.g + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ctye(String str, List list, fdae fdaeVar, String str2, ctqg ctqgVar, ctyd ctydVar, fdae fdaeVar2) {
        str.getClass();
        list.getClass();
        fdaeVar.getClass();
        ctydVar.getClass();
        this.a = str;
        this.b = list;
        this.c = fdaeVar;
        this.d = str2;
        this.e = ctqgVar;
        this.f = ctydVar;
        this.g = fdaeVar2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0034: CONSTRUCTOR 
      (wrap:java.lang.String:0x002a: TERNARY null = ((1 int) == (wrap:int:0x0023: ARITH (r15v0 int) & (1 int) A[WRAPPED])) ? ("") : (r9v0 java.lang.String))
      (wrap:java.util.List:0x0006: TERNARY null = ((wrap:int:0x0000: ARITH (r15v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:java.util.List:0x0004: SGET  A[WRAPPED] (LINE:3) fcvo.a fcvo) : (r10v0 java.util.List))
      (wrap:fdae:0x0010: TERNARY null = ((wrap:int:0x0007: ARITH (r15v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:fdae:0x000d: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: ctyb.<init>():void type: CONSTRUCTOR) : (r11v0 fdae))
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0011: ARITH (r15v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r12v0 java.lang.String))
      (wrap:ctqg:?: CAST (ctqg) (null ctqg))
      (wrap:ctyd:0x0022: TERNARY null = ((wrap:int:0x0019: ARITH (r15v0 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap:ctyd:0x001f: CONSTRUCTOR (null byte[]) A[MD:(byte[]):void (m), WRAPPED] call: ctyd.<init>(byte[]):void type: CONSTRUCTOR) : (r13v0 ctyd))
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x002b: ARITH (r15v0 int) & (64 int) A[WRAPPED]) != (0 int)) ? (null fdae) : (r14v0 fdae))
     A[MD:(java.lang.String, java.util.List, fdae, java.lang.String, ctqg, ctyd, fdae):void (m)] (LINE:4) call: ctye.<init>(java.lang.String, java.util.List, fdae, java.lang.String, ctqg, ctyd, fdae):void type: THIS */
    public /* synthetic */ ctye(String str, List list, fdae fdaeVar, String str2, ctyd ctydVar, fdae fdaeVar2, int i) {
        this(1 == (i & 1) ? "" : str, (i & 2) != 0 ? fcvo.a : list, (i & 4) != 0 ? new fdae() { // from class: ctyb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        } : fdaeVar, (i & 8) != 0 ? null : str2, (ctqg) null, (i & 32) != 0 ? new ctyd(null) : ctydVar, (i & 64) != 0 ? null : fdaeVar2);
    }
}
