package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdgc {
    public final String a;
    private final fddq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdgc(String str, fddq fddqVar) {
        fddqVar.getClass();
        this.a = str;
        this.b = fddqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fdgc)) {
            return false;
        }
        fdgc fdgcVar = (fdgc) obj;
        return fdbq.f(this.a, fdgcVar.a) && fdbq.f(this.b, fdgcVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MatchGroup(value=" + this.a + ", range=" + this.b + ")";
    }
}
