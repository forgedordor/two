package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vzr implements vzv {
    public final waa a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vzr() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vzr) && fdbq.f(this.a, ((vzr) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        waa waaVar = this.a;
        if (waaVar == null) {
            return 0;
        }
        return waaVar.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SATELLITE(textCounterData=" + this.a + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public vzr(waa waaVar) {
        this.a = waaVar;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (wrap:waa:?: CAST (waa) (null waa)) A[MD:(waa):void (m)] (LINE:3) call: vzr.<init>(waa):void type: THIS */
    public /* synthetic */ vzr(byte[] bArr) {
        this((waa) null);
    }
}
