package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnve {
    public final cnyk a;
    private final cnxu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnve(cnyk cnykVar, cnxu cnxuVar) {
        cnykVar.getClass();
        cnxuVar.getClass();
        this.a = cnykVar;
        this.b = cnxuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cnve)) {
            return false;
        }
        cnve cnveVar = (cnve) obj;
        return fdbq.f(this.a, cnveVar.a) && this.b == cnveVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SyncCompleted(sync=" + this.a + ", status=" + this.b + ")";
    }
}
