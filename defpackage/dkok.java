package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkok {
    private final boolean a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkok() {
        this((char[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkok)) {
            return false;
        }
        boolean z = ((dkok) obj).a;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return 1231;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Flags(animateLastReadMarker=true)";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dkok(byte[] bArr) {
        this.a = true;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (wrap:byte[]:?: CAST (byte[]) (null byte[])) A[MD:(byte[]):void (m)] (LINE:3) call: dkok.<init>(byte[]):void type: THIS */
    public /* synthetic */ dkok(char[] cArr) {
        this((byte[]) null);
    }
}
