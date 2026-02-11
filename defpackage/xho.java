package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xho implements xhq {
    private final Exception a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xho() {
        this((char[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xho)) {
            return false;
        }
        Exception exc = ((xho) obj).a;
        return fdbq.f(null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return a.h(null, "Rejected(exception=", ")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public xho(byte[] bArr) {
        this.a = null;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (wrap:byte[]:?: CAST (byte[]) (null byte[])) A[MD:(byte[]):void (m)] (LINE:3) call: xho.<init>(byte[]):void type: THIS */
    public /* synthetic */ xho(char[] cArr) {
        this((byte[]) null);
    }
}
