package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cxxp {
    public final String a;
    public final hsf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cxxp(String str, hsf hsfVar) {
        hsfVar.getClass();
        this.a = str;
        this.b = hsfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cxxp)) {
            return false;
        }
        cxxp cxxpVar = (cxxp) obj;
        return fdbq.f(this.a, cxxpVar.a) && fdbq.f(this.b, cxxpVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "OverviewCardRowData(label=" + this.a + ", valueState=" + this.b + ")";
    }
}
