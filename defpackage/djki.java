package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djki {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djki() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djki)) {
            return false;
        }
        djki djkiVar = (djki) obj;
        return this.a == djkiVar.a && this.b == djkiVar.b && this.c == djkiVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((djkh.a(this.a) * 31) + djkh.a(this.b)) * 31) + djkh.a(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(enableStartChatCoolRanchPhase3=" + this.a + ", enablePhoneNumberLtrFormatting=" + this.b + ", enablePreviewBackspaceEvent=" + this.c + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public djki(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR false, false, false A[MD:(boolean, boolean, boolean):void (m)] (LINE:3) call: djki.<init>(boolean, boolean, boolean):void type: THIS */
    public /* synthetic */ djki(byte[] bArr) {
        this(false, false, false);
    }
}
