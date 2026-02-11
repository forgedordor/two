package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlfq implements dlfr {
    public final dlfp a;
    public final dlen b;
    private final String c;
    private final String d;
    private final fdae e;
    private final boolean f;
    private final fdae g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlfq(String str, String str2, dlfp dlfpVar, dlen dlenVar, fdae fdaeVar, fdae fdaeVar2) {
        str.getClass();
        dlenVar.getClass();
        this.c = str;
        this.d = str2;
        this.a = dlfpVar;
        this.b = dlenVar;
        this.e = fdaeVar;
        this.f = false;
        this.g = fdaeVar2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000d: CONSTRUCTOR 
      (wrap:java.lang.String:0x0002: IGET (r7v0 dlfq) A[WRAPPED] (LINE:3) dlfq.c java.lang.String)
      (wrap:java.lang.String:0x0004: IGET (r7v0 dlfq) A[WRAPPED] (LINE:5) dlfq.d java.lang.String)
      (wrap:dlfp:0x0006: IGET (r7v0 dlfq) A[WRAPPED] (LINE:7) dlfq.a dlfp)
      (wrap:dlen:0x0008: IGET (r7v0 dlfq) A[WRAPPED] (LINE:9) dlfq.b dlen)
      (r8v0 fdae)
      (wrap:fdae:0x000a: IGET (r7v0 dlfq) A[WRAPPED] (LINE:11) dlfq.g fdae)
     A[MD:(java.lang.String, java.lang.String, dlfp, dlen, fdae, fdae):void (m)] (LINE:14) call: dlfq.<init>(java.lang.String, java.lang.String, dlfp, dlen, fdae, fdae):void type: CONSTRUCTOR */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ dlfq e(dlfq dlfqVar, fdae fdaeVar) {
        return new dlfq(dlfqVar.c, dlfqVar.d, dlfqVar.a, dlfqVar.b, fdaeVar, dlfqVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlfg
    public final fdae a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlfr
    public final dlen b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlfr
    public final String c() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlfr
    public final String d() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dlfq)) {
            return false;
        }
        dlfq dlfqVar = (dlfq) obj;
        if (!fdbq.f(this.c, dlfqVar.c) || !fdbq.f(this.d, dlfqVar.d) || !fdbq.f(this.a, dlfqVar.a) || !fdbq.f(this.b, dlfqVar.b) || !fdbq.f(this.e, dlfqVar.e)) {
            return false;
        }
        boolean z = dlfqVar.f;
        return fdbq.f(this.g, dlfqVar.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        String str = this.d;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.e.hashCode()) * 31) + 1237) * 31) + this.g.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CustomIcon(suggestionPrefix=" + this.c + ", displayText=" + this.d + ", iconSource=" + this.a + ", styleData=" + this.b + ", onClick=" + this.e + ", closeable=false, onClose=" + this.g + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x001d: CONSTRUCTOR 
      (r8v0 java.lang.String)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x000a: ARITH (r12v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r9v0 java.lang.String))
      (r10v0 dlfp)
      (wrap:dlen:0x0009: TERNARY null = ((wrap:int:0x0000: ARITH (r12v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:dlen:0x0006: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:2) call: dlem.<init>():void type: CONSTRUCTOR) : (r11v0 dlen))
      (wrap:fdae:0x0012: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dlfl.<init>():void type: CONSTRUCTOR)
      (wrap:fdae:0x0017: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: dlfm.<init>():void type: CONSTRUCTOR)
     A[MD:(java.lang.String, java.lang.String, dlfp, dlen, fdae, fdae):void (m)] (LINE:2) call: dlfq.<init>(java.lang.String, java.lang.String, dlfp, dlen, fdae, fdae):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dlfq(String str, String str2, dlfp dlfpVar, dlen dlenVar, int i) {
        this(str, (i & 2) != 0 ? null : str2, dlfpVar, (i & 8) != 0 ? new dlem() : dlenVar, new fdae() { // from class: dlfl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        }, new fdae() { // from class: dlfm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        });
    }
}
