package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yce {
    public final oxm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yce(oxm oxmVar) {
        oxmVar.getClass();
        this.a = oxmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yce) && fdbq.f(this.a, ((yce) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "LazyPagingWrapper(items=" + this.a + ")";
    }
}
