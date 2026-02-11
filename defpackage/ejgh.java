package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejgh {
    public final int a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejgh() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ejgh)) {
            return false;
        }
        ejgh ejghVar = (ejgh) obj;
        return this.a == ejghVar.a && this.b == ejghVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ejgh(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (0 int), (0 int) A[MD:(int, int):void (m)] (LINE:3) call: ejgh.<init>(int, int):void type: THIS */
    public /* synthetic */ ejgh(byte[] bArr) {
        this(0, 0);
    }
}
