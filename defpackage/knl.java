package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class knl {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public knl() {
        this(false, false, 0, false, false, 63);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof knl)) {
            return false;
        }
        knl knlVar = (knl) obj;
        return this.a == knlVar.a && this.b == knlVar.b && this.f == knlVar.f && this.c == knlVar.c && this.d == knlVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        kod.a(this.f);
        return (((((((knk.a(this.a) * 31) + knk.a(this.b)) * 31) + 1) * 31) + knk.a(this.c)) * 31) + knk.a(this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ knl(boolean z, boolean z2, int i, boolean z3, boolean z4, int i2) {
        this.a = 1 == ((z ? 1 : 0) | (i2 & 1));
        this.b = (!((i2 & 2) == 0)) | z2;
        this.f = (((i2 & 4) != 0 ? 0 : 1) ^ 1) | i;
        this.c = (!((i2 & 8) == 0)) | z3;
        this.d = (!((i2 & 16) == 0)) | z4;
        this.e = "";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x001e: CONSTRUCTOR 
      (wrap:boolean:?: TERNARY null = ((1 int) == (wrap:int:0x0010: ARITH (r12v0 int) & (1 int) A[WRAPPED])) ? true : false)
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0000: ARITH (r12v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? true : false)
      (1 int)
      (wrap:boolean:0x0012: ARITH (wrap:boolean:NOT (wrap:boolean:?: TERNARY null = ((wrap:int:0x0009: ARITH (r12v0 int) & (4 int) A[WRAPPED]) == (0 int)) ? true : false) A[WRAPPED]) | (r11v0 boolean) A[WRAPPED])
      true
      (32 int)
     A[MD:(boolean, boolean, int, boolean, boolean, int):void (m)] (LINE:3) call: knl.<init>(boolean, boolean, int, boolean, boolean, int):void type: THIS */
    public /* synthetic */ knl(boolean z, int i) {
        this(1 == (i & 1), (i & 2) != 0, 1, (!((i & 4) == 0)) | z, true, 32);
    }
}
