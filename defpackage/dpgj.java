package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpgj {
    public final CharSequence a;
    public final long b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpgj(CharSequence charSequence, long j) {
        this.a = charSequence;
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpgj)) {
            return false;
        }
        dpgj dpgjVar = (dpgj) obj;
        if (!fdbq.f(this.a, dpgjVar.a)) {
            return false;
        }
        long j = this.b;
        long j2 = dpgjVar.b;
        long j3 = ije.a;
        return fcts.a(j, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = ije.a;
        return iHashCode + fctr.a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TextPlaceholder(value=" + ((Object) this.a) + ", color=" + ije.g(this.b) + ")";
    }
}
