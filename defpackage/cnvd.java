package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cnvd {
    private final cnyz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnvd(cnyz cnyzVar) {
        cnyzVar.getClass();
        this.a = cnyzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cnvd) && fdbq.f(this.a, ((cnvd) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SyncAddedToQueue(request=" + this.a + ")";
    }
}
