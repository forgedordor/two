package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class eqcx extends Exception {
    public final eqcs a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqcx(String str, eqcs eqcsVar, int i, Throwable th) {
        super(str + ", " + eqcsVar, th);
        eqcsVar.getClass();
        if (i == 0) {
            throw null;
        }
        this.a = eqcsVar;
        this.b = i;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0015: CONSTRUCTOR 
      (r4v0 java.lang.String)
      (wrap:eqcs:?: TERNARY null = ((wrap:int:0x0000: ARITH (r6v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (wrap:??:0x0005: SGET  A[WRAPPED] (LINE:4) eqcs.a eqcs) : (null eqcs))
      (wrap:int:?: TERNARY null = ((wrap:int:0x0009: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (4 int) : (0 int))
      (wrap:java.lang.Throwable:?: TERNARY null = ((wrap:int:0x0010: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Throwable) : (r5v0 java.lang.Throwable))
     A[MD:(java.lang.String, eqcs, int, java.lang.Throwable):void (m)] (LINE:5) call: eqcx.<init>(java.lang.String, eqcs, int, java.lang.Throwable):void type: THIS */
    public /* synthetic */ eqcx(String str, Throwable th, int i) {
        this(str, (i & 2) != 0 ? eqcs.a : null, (i & 4) != 0 ? 4 : 0, (i & 8) != 0 ? null : th);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public eqcx(String str, eqcs eqcsVar, Throwable th) {
        this(str, eqcsVar, 4, th);
        str.getClass();
    }

    public eqcx(String str, Throwable th) {
        this(str, eqcs.a, 4, th);
    }
}
