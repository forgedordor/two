package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccac extends ccad {
    private final ccan a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccac(ccan ccanVar) {
        ccanVar.getClass();
        this.a = ccanVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ccac) && fdbq.f(this.a, ((ccac) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Pending(innerResult=" + this.a + ")";
    }
}
