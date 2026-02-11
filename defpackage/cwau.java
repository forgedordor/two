package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwau {
    public final boolean a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwau() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cwau)) {
            return false;
        }
        cwau cwauVar = (cwau) obj;
        return this.a == cwauVar.a && this.b == cwauVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (cwat.a(this.a) * 31) + cwat.a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(enableCoolRanchPhase3=" + this.a + ", enableShortTitle=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cwau(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR false, false A[MD:(boolean, boolean):void (m)] (LINE:3) call: cwau.<init>(boolean, boolean):void type: THIS */
    public /* synthetic */ cwau(byte[] bArr) {
        this(false, false);
    }
}
