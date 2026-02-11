package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnvj {
    public final cnyk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnvj(cnyk cnykVar) {
        cnykVar.getClass();
        this.a = cnykVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cnvj) && fdbq.f(this.a, ((cnvj) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SyncResumed(sync=" + this.a + ")";
    }
}
