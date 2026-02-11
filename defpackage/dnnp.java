package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnnp {
    public final dnmj a;
    public final dnkf b;
    public final Integer c;
    public final dnno d;
    public final boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnnp(dnmj dnmjVar, dnkf dnkfVar, Integer num, dnno dnnoVar, boolean z) {
        dnkfVar.getClass();
        this.a = dnmjVar;
        this.b = dnkfVar;
        this.c = num;
        this.d = dnnoVar;
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dnnp)) {
            return false;
        }
        dnnp dnnpVar = (dnnp) obj;
        return fdbq.f(this.a, dnnpVar.a) && fdbq.f(this.b, dnnpVar.b) && fdbq.f(this.c, dnnpVar.c) && fdbq.f(this.d, dnnpVar.d) && this.e == dnnpVar.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        Integer num = this.c;
        return (((((iHashCode * 31) + (num == null ? 0 : num.hashCode())) * 31) + this.d.hashCode()) * 31) + (true != this.e ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EmojiUsage(emojiSet=" + this.a + ", selectedEmoji=" + this.b + ", listPosition=" + this.c + ", source=" + this.d + ", fromVariantPicker=" + this.e + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0013: CONSTRUCTOR 
      (r7v0 dnmj)
      (r8v0 dnkf)
      (wrap:java.lang.Integer:0x0005: TERNARY null = ((wrap:int:0x0000: ARITH (r12v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Integer) : (r9v0 java.lang.Integer))
      (r10v0 dnno)
      (wrap:boolean:0x000d: ARITH (wrap:boolean:?: TERNARY null = ((wrap:int:0x0006: ARITH (r12v0 int) & (16 int) A[WRAPPED]) == (0 int)) ? true : false) & (r11v0 boolean) A[WRAPPED])
     A[MD:(dnmj, dnkf, java.lang.Integer, dnno, boolean):void (m)] (LINE:2) call: dnnp.<init>(dnmj, dnkf, java.lang.Integer, dnno, boolean):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ dnnp(dnmj dnmjVar, dnkf dnkfVar, Integer num, dnno dnnoVar, boolean z, int i) {
        this(dnmjVar, dnkfVar, (i & 4) != 0 ? null : num, dnnoVar, ((i & 16) == 0) & z);
    }
}
