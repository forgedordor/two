package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajmt implements ajmz {
    private final ajmb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajmt(ajmb ajmbVar) {
        ajmbVar.getClass();
        this.a = ajmbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ajmt) && fdbq.f(this.a, ((ajmt) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "PreviewSummary(content=" + this.a + ")";
    }
}
