package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class esyt {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((wrap:int:0x0000: ARITH (r0v0 int) + (-1 int) A[WRAPPED] (LINE:1)) != (0 int)) ? (wrap:etad:0x000a: CONSTRUCTOR 
      (wrap:java.lang.String:0x0006: INVOKE (r1v0 etdb) VIRTUAL call: etdb.j():java.lang.String A[MD:():java.lang.String throws java.io.IOException (m), WRAPPED] (LINE:7))
     A[MD:(java.lang.String):void (m), WRAPPED] (LINE:11) call: etad.<init>(java.lang.String):void type: CONSTRUCTOR) : (wrap:java.lang.Double:0x0012: INVOKE 
      (wrap:double:0x000e: INVOKE (r1v0 etdb) VIRTUAL call: etdb.a():double A[MD:():double throws java.io.IOException, java.lang.NumberFormatException (m), WRAPPED] (LINE:15))
     STATIC call: java.lang.Double.valueOf(double):java.lang.Double A[MD:(double):java.lang.Double (c), WRAPPED] (LINE:19)) */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Number a(int i, etdb etdbVar) {
        return i + (-1) != 0 ? new etad(etdbVar.j()) : Double.valueOf(etdbVar.a());
    }
}
