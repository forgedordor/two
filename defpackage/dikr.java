package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dikr {
    public final dlps a;
    public final dlpo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dikr(dlps dlpsVar, dlpo dlpoVar) {
        this.a = dlpsVar;
        this.b = dlpoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dikr)) {
            return false;
        }
        dikr dikrVar = (dikr) obj;
        return fdbq.f(this.a, dikrVar.a) && fdbq.f(this.b, dikrVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Transcript(uiData=" + this.a + ", uiAction=" + this.b + ")";
    }
}
