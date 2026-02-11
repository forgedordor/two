package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctyd {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctyd() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ctyd)) {
            return false;
        }
        ctyd ctydVar = (ctyd) obj;
        return this.a == ctydVar.a && this.b == ctydVar.b && this.c == ctydVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((ctyc.a(this.a) * 31) + ctyc.a(this.b)) * 31) + ctyc.a(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(enableEdgeToEdge=" + this.a + ", enableStartChatCoolRanchPhase3=" + this.b + ", enableEmergencyRow=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ctyd(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR false, false, false A[MD:(boolean, boolean, boolean):void (m)] (LINE:3) call: ctyd.<init>(boolean, boolean, boolean):void type: THIS */
    public /* synthetic */ ctyd(byte[] bArr) {
        this(false, false, false);
    }
}
