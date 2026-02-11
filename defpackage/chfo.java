package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chfo {
    public final cbqz a;
    public final aufx b;
    public final cbqx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chfo(cbqz cbqzVar, aufx aufxVar, cbqx cbqxVar) {
        cbqzVar.getClass();
        aufxVar.getClass();
        this.a = cbqzVar;
        this.b = aufxVar;
        this.c = cbqxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof chfo)) {
            return false;
        }
        chfo chfoVar = (chfo) obj;
        return fdbq.f(this.a, chfoVar.a) && fdbq.f(this.b, chfoVar.b) && fdbq.f(this.c, chfoVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = (this.a.hashCode() * 31) + this.b.hashCode();
        cbqx cbqxVar = this.c;
        return (iHashCode * 31) + (cbqxVar == null ? 0 : cbqxVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SendingConfiguration(encryptionProtocol=" + this.a + ", messageClass=" + this.b + ", mlsEncryptionId=" + this.c + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 cbqz), (r3v0 aufx), (null cbqx) A[MD:(cbqz, aufx, cbqx):void (m)] (LINE:2) call: chfo.<init>(cbqz, aufx, cbqx):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ chfo(cbqz cbqzVar, aufx aufxVar) {
        this(cbqzVar, aufxVar, null);
    }
}
