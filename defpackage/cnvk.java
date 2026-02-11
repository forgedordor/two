package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnvk {
    public final cnyk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnvk(cnyk cnykVar) {
        cnykVar.getClass();
        this.a = cnykVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cnvk) && fdbq.f(this.a, ((cnvk) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SyncStarted(sync=" + this.a + ")";
    }
}
