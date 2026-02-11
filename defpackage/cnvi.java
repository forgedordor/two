package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnvi {
    private final cnyz a;
    private final enqq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnvi(cnyz cnyzVar, enqq enqqVar) {
        enqqVar.getClass();
        this.a = cnyzVar;
        this.b = enqqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cnvi)) {
            return false;
        }
        cnvi cnviVar = (cnvi) obj;
        return fdbq.f(this.a, cnviVar.a) && this.b == cnviVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SyncRequested(request=" + this.a + ", reason=" + this.b + ")";
    }
}
