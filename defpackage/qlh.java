package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qlh {
    public static final String a = qas.d("NetworkRequestCompat");
    public final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qlh() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qlh) && fdbq.f(this.b, ((qlh) obj).b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Object obj = this.b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.b + ')';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public qlh(Object obj) {
        this.b = obj;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (wrap:java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object)) A[MD:(java.lang.Object):void (m)] (LINE:3) call: qlh.<init>(java.lang.Object):void type: THIS */
    public /* synthetic */ qlh(byte[] bArr) {
        this((Object) null);
    }
}
