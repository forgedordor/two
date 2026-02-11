package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hxg {
    public int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hxg() {
        this((char[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.a);
        sb.append(")@");
        String string = Integer.toString(hashCode(), 16);
        string.getClass();
        sb.append(string);
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public hxg(byte[] bArr) {
        this.a = 0;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (wrap:byte[]:?: CAST (byte[]) (null byte[])) A[MD:(byte[]):void (m)] (LINE:3) call: hxg.<init>(byte[]):void type: THIS */
    public /* synthetic */ hxg(char[] cArr) {
        this((byte[]) null);
    }
}
