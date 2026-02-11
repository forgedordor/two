package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmyb {
    public final int a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmyb(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cmyb)) {
            return false;
        }
        cmyb cmybVar = (cmyb) obj;
        return this.a == cmybVar.a && this.b == cmybVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SuggestionCombinationBounds(min=" + this.a + ", max=" + this.b + ")";
    }
}
