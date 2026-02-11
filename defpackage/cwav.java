package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwav {
    public final ekgb a;
    public final cwau b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwav(ekgb ekgbVar, cwau cwauVar) {
        this.a = ekgbVar;
        this.b = cwauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cwav)) {
            return false;
        }
        cwav cwavVar = (cwav) obj;
        return fdbq.f(this.a, cwavVar.a) && fdbq.f(this.b, cwavVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "HeaderActionsUiData(actions=" + this.a + ", flags=" + this.b + ")";
    }
}
