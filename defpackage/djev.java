package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djev {
    public final boolean a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djev() {
        this(false, 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ djev a(djev djevVar, boolean z, int i) {
        boolean z2 = (i & 1) != 0 ? djevVar.a : false;
        if ((i & 2) != 0) {
            z = djevVar.b;
        }
        return new djev(z2, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djev)) {
            return false;
        }
        djev djevVar = (djev) obj;
        return this.a == djevVar.a && this.b == djevVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (djeu.a(this.a) * 31) + djeu.a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(enableDraftContentsCheck=" + this.a + ", enableInvertedColors=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public djev(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000f: CONSTRUCTOR 
      (wrap:boolean:?: TERNARY null = ((1 int) == (wrap:int:0x0009: ARITH (r5v0 int) & (1 int) A[WRAPPED])) ? true : false)
      (wrap:boolean:0x000a: ARITH (r4v0 boolean) & (wrap:boolean:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (2 int) A[WRAPPED]) == (0 int)) ? true : false) A[WRAPPED])
     A[MD:(boolean, boolean):void (m)] (LINE:3) call: djev.<init>(boolean, boolean):void type: THIS */
    public /* synthetic */ djev(boolean z, int i) {
        this(1 == (i & 1), z & ((i & 2) == 0));
    }
}
