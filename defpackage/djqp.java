package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djqp implements djqd {
    public final dkri a;
    public final String b;
    public final fdae c;
    public final dihd d;
    public final djqp e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djqp(dkri dkriVar, String str, fdae fdaeVar, dihd dihdVar) {
        fdaeVar.getClass();
        this.a = dkriVar;
        this.b = str;
        this.c = fdaeVar;
        this.d = dihdVar;
        this.e = this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.djqd
    public final djqp a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djqp)) {
            return false;
        }
        djqp djqpVar = (djqp) obj;
        return fdbq.f(this.a, djqpVar.a) && fdbq.f(this.b, djqpVar.b) && fdbq.f(this.c, djqpVar.c) && fdbq.f(this.d, djqpVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        dihd dihdVar = this.d;
        return (iHashCode * 31) + (dihdVar == null ? 0 : dihdVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "FavoriteUiData(monogram=" + this.a + ", text=" + this.b + ", onClick=" + this.c + ", onRemove=" + this.d + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000e: CONSTRUCTOR 
      (r2v0 dkri)
      (r3v0 java.lang.String)
      (wrap:fdae:?: TERNARY null = ((wrap:int:0x0000: ARITH (r6v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:fdae:0x0006: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:2) call: djqo.<init>():void type: CONSTRUCTOR) : (r4v0 fdae))
      (wrap:dihd:?: TERNARY null = ((wrap:int:0x0009: ARITH (r6v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null dihd) : (r5v0 dihd))
     A[MD:(dkri, java.lang.String, fdae, dihd):void (m)] (LINE:2) call: djqp.<init>(dkri, java.lang.String, fdae, dihd):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ djqp(dkri dkriVar, String str, fdae fdaeVar, dihd dihdVar, int i) {
        this(dkriVar, str, (i & 4) != 0 ? new fdae() { // from class: djqo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return fctx.a;
            }
        } : fdaeVar, (i & 8) != 0 ? null : dihdVar);
    }
}
