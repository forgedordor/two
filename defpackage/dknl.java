package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dknl implements dknr {
    public final String a;
    public final fdae b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dknl(String str, fdae fdaeVar) {
        this.a = str;
        this.b = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dknl)) {
            return false;
        }
        dknl dknlVar = (dknl) obj;
        return fdbq.f(this.a, dknlVar.a) && fdbq.f(this.b, dknlVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        String str = this.a;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Downloadable(label=" + this.a + ", onDownloadButtonClicked=" + this.b + ")";
    }
}
