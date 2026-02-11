package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctpi {
    public final fdvc a;
    public final fdae b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctpi(fdvc fdvcVar, fdae fdaeVar) {
        this.a = fdvcVar;
        this.b = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ctpi)) {
            return false;
        }
        ctpi ctpiVar = (ctpi) obj;
        return fdbq.f(this.a, ctpiVar.a) && fdbq.f(this.b, ctpiVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DestinationsDialogUiData(destinations=" + this.a + ", onDismiss=" + this.b + ")";
    }
}
