package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cttd {
    public final boolean a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cttd() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cttd)) {
            return false;
        }
        cttd cttdVar = (cttd) obj;
        return this.a == cttdVar.a && this.b == cttdVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (cttc.a(this.a) * 31) + cttc.a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(enableStartChatCoolRanchPhase3=" + this.a + ", enableGroupIconOnCreation=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cttd(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR false, false A[MD:(boolean, boolean):void (m)] (LINE:3) call: cttd.<init>(boolean, boolean):void type: THIS */
    public /* synthetic */ cttd(byte[] bArr) {
        this(false, false);
    }
}
