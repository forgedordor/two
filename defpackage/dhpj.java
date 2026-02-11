package defpackage;

import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhpj extends dhph {
    public final int a;
    private final byte[] b;
    private final dhzv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhpj() {
        this(0, 7);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dhpj)) {
            return false;
        }
        dhpj dhpjVar = (dhpj) obj;
        return this.a == dhpjVar.a && fdbq.f(this.b, dhpjVar.b) && fdbq.f(this.c, dhpjVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int i = this.a;
        if (i == 0) {
            i = 0;
        }
        byte[] bArr = this.b;
        int iHashCode = bArr == null ? 0 : Arrays.hashCode(bArr);
        int i2 = i * 31;
        dhzv dhzvVar = this.c;
        return ((i2 + iHashCode) * 31) + (dhzvVar != null ? dhzvVar.hashCode() : 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dhpj(int i, byte[] bArr, dhzv dhzvVar) {
        this.a = i;
        this.b = bArr;
        this.c = dhzvVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR 
      (wrap:int:?: TERNARY null = ((1 int) == (wrap:int:0x0001: ARITH (r3v0 int) & (1 int) A[WRAPPED])) ? (0 int) : (r2v0 int))
      (null byte[])
      (null dhzv)
     A[MD:(int, byte[], dhzv):void (m)] (LINE:3) call: dhpj.<init>(int, byte[], dhzv):void type: THIS */
    public /* synthetic */ dhpj(int i, int i2) {
        this(1 == (i2 & 1) ? 0 : i, null, null);
    }
}
