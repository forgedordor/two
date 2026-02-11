package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wmu {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0011: CONSTRUCTOR 
      (wrap:wnn:0x000d: CONSTRUCTOR 
      (wrap:doin:0x000b: SGET  A[WRAPPED] (LINE:12) doin.b doin)
      (wrap:doht:0x0004: CONSTRUCTOR (null dogm), (7 int) A[MD:(dogm, int):void (m), WRAPPED] (LINE:5) call: doht.<init>(dogm, int):void type: CONSTRUCTOR)
      (null java.lang.Long)
     A[MD:(doin, doht, java.lang.Long):void (m), WRAPPED] (LINE:14) call: wnn.<init>(doin, doht, java.lang.Long):void type: CONSTRUCTOR)
      false
     A[MD:(wnn, boolean):void (m)] (LINE:18) call: wmv.<init>(wnn, boolean):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ wmv a() {
        return new wmv(new wnn(doin.b, new doht(null, 7), null), false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final wmv b(doht dohtVar, Long l, boolean z) {
        dohtVar.getClass();
        return new wmv(new wnn(doin.c, dohtVar, l), z);
    }
}
