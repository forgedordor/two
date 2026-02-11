package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djah {
    public final String a;
    public final boolean b;
    public final fdap c;
    public final boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djah() {
        this(false, null, 15);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djah)) {
            return false;
        }
        djah djahVar = (djah) obj;
        return fdbq.f(this.a, djahVar.a) && this.b == djahVar.b && fdbq.f(this.c, djahVar.c) && this.d == djahVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.a;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + djaf.a(this.b)) * 31) + this.c.hashCode()) * 31) + djaf.a(this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CircleCheckboxUiData(contentDescription=" + this.a + ", isChecked=" + this.b + ", onCheckedChange=" + this.c + ", isTalkbackTarget=" + this.d + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public djah(String str, boolean z, fdap fdapVar, boolean z2) {
        fdapVar.getClass();
        this.a = str;
        this.b = z;
        this.c = fdapVar;
        this.d = z2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0013: CONSTRUCTOR 
      (null java.lang.String)
      (wrap:boolean:0x0012: ARITH (r3v0 boolean) & (wrap:boolean:?: TERNARY null = ((wrap:int:0x0009: ARITH (r5v0 int) & (2 int) A[WRAPPED]) == (0 int)) ? true : false) A[WRAPPED])
      (wrap:fdap:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (wrap:fdap:0x0006: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:3) call: djag.<init>():void type: CONSTRUCTOR) : (r4v0 fdap))
      true
     A[MD:(java.lang.String, boolean, fdap, boolean):void (m)] (LINE:3) call: djah.<init>(java.lang.String, boolean, fdap, boolean):void type: THIS */
    public /* synthetic */ djah(boolean z, fdap fdapVar, int i) {
        this(null, z & ((i & 2) == 0), (i & 4) != 0 ? new fdap() { // from class: djag
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((Boolean) obj).booleanValue();
                return fctx.a;
            }
        } : fdapVar, true);
    }
}
