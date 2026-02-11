package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ddq {
    public static final ded a = new ded(Float.POSITIVE_INFINITY);
    public static final dee b = new dee(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final def c = new def(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final deg d = new deg(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final ded e = new ded(Float.NEGATIVE_INFINITY);
    public static final dee f = new dee(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final def g = new def(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
    public static final deg h = new deg(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0011: CONSTRUCTOR 
      (wrap:java.lang.Float:0x0002: INVOKE (r4v0 float) STATIC call: java.lang.Float.valueOf(float):java.lang.Float A[MD:(float):java.lang.Float (c), WRAPPED] (LINE:3))
      (wrap:dib:0x0006: SGET  A[WRAPPED] (LINE:7) diu.a dib)
      (wrap:java.lang.Float:0x000b: INVOKE (0.01f float) STATIC call: java.lang.Float.valueOf(float):java.lang.Float A[MD:(float):java.lang.Float (c), WRAPPED] (LINE:12))
      (8 int)
     A[MD:(java.lang.Object, dib, java.lang.Object, int):void (m)] (LINE:18) call: ddp.<init>(java.lang.Object, dib, java.lang.Object, int):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ ddp a(float f2) {
        return new ddp(Float.valueOf(f2), diu.a, Float.valueOf(0.01f), 8);
    }
}
