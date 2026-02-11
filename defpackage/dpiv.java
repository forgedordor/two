package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpiv extends dpix {
    public final dpji a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpiv(dpji dpjiVar) {
        this.a = dpjiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dpiv) && fdbq.f(this.a, ((dpiv) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Attached(detector=" + this.a + ")";
    }
}
