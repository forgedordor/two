package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class edxj {
    public final String a;
    public final boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public edxj(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof edxj)) {
            return false;
        }
        edxj edxjVar = (edxj) obj;
        return fdbq.f(this.a, edxjVar.a) && this.b == edxjVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + (true != this.b ? 1237 : 1231);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "UpdatedPhotoState(updatedPhotoUrl=" + this.a + ", updatedIsMonogram=" + this.b + ")";
    }
}
