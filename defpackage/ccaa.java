package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccaa extends ccad {
    private final ccan a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccaa(ccan ccanVar) {
        ccanVar.getClass();
        this.a = ccanVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ccaa) && fdbq.f(this.a, ((ccaa) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Other(innerResult=" + this.a + ")";
    }
}
