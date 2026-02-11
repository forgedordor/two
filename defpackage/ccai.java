package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccai extends ccan {
    private final cbwd a;
    private final ccep b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccai(cbwd cbwdVar, ccep ccepVar) {
        cbwdVar.getClass();
        this.a = cbwdVar;
        this.b = ccepVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ccai)) {
            return false;
        }
        ccai ccaiVar = (ccai) obj;
        return fdbq.f(this.a, ccaiVar.a) && fdbq.f(this.b, ccaiVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "JoinedGroup(mlsContext=" + this.a + ", mlsGroup=" + this.b + ")";
    }
}
