package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auut {
    public final fcyh a;
    private final fcyh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auut() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof auut)) {
            return false;
        }
        auut auutVar = (auut) obj;
        return fdbq.f(this.a, auutVar.a) && fdbq.f(this.b, auutVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CompositionLocalTikTokCoroutineContext(lightweight=" + this.a + ", background=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public auut(fcyh fcyhVar, fcyh fcyhVar2) {
        this.a = fcyhVar;
        this.b = fcyhVar2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ auut(byte[] bArr) {
        fcyi fcyiVar = fcyi.a;
        this(fcyiVar, fcyiVar);
    }
}
