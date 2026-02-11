package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dirz {
    public final int a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dirz() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dirz)) {
            return false;
        }
        dirz dirzVar = (dirz) obj;
        return this.a == dirzVar.a && this.b == dirzVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("Style(colors=");
        sb.append((Object) (this.a != 1 ? "MONOCHROME" : "DEFAULT"));
        sb.append(", size=");
        sb.append((Object) (this.b != 1 ? "LARGE" : "DEFAULT"));
        sb.append(")");
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dirz(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (1 int), (1 int) A[MD:(int, int):void (m)] (LINE:3) call: dirz.<init>(int, int):void type: THIS */
    public /* synthetic */ dirz(byte[] bArr) {
        this(1, 1);
    }
}
