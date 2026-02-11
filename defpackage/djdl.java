package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djdl {
    public final djit a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djdl() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof djdl)) {
            return false;
        }
        djdl djdlVar = (djdl) obj;
        return this.a == djdlVar.a && this.b == djdlVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(voiceButtonBackground=" + this.a + ", enableOnDisabledClickBehavior=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public djdl(djit djitVar, boolean z) {
        djitVar.getClass();
        this.a = djitVar;
        this.b = z;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0003: CONSTRUCTOR (wrap:djit:0x0000: SGET  A[WRAPPED] (LINE:3) djit.a djit), false A[MD:(djit, boolean):void (m)] (LINE:3) call: djdl.<init>(djit, boolean):void type: THIS */
    public /* synthetic */ djdl(byte[] bArr) {
        this(djit.VOICE_BUTTON_BACKGROUND_DEFAULT, false);
    }
}
