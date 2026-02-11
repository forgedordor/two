package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwjp {
    private final dihq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwjp(dihq dihqVar) {
        this.a = dihqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cwjp) && fdbq.f(this.a, ((cwjp) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        dihq dihqVar = this.a;
        if (dihqVar == null) {
            return 0;
        }
        return dihqVar.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TopbarUiData(goBackAction=" + this.a + ")";
    }
}
