package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class axcc {
    public final axcm a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axcc(axcm axcmVar, boolean z) {
        axcmVar.getClass();
        this.a = axcmVar;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof axcc)) {
            return false;
        }
        axcc axccVar = (axcc) obj;
        return fdbq.f(this.a, axccVar.a) && this.b == axccVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MyIdentityUpdateResult(token=" + this.a + ", hasChanges=" + this.b + ")";
    }
}
