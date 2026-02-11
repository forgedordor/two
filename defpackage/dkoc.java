package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkoc {
    public final diih a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkoc(diih diihVar) {
        this.a = diihVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dkoc) && fdbq.f(this.a, ((dkoc) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        diih diihVar = this.a;
        if (diihVar == null) {
            return 0;
        }
        return diihVar.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "LastReadMarker(initialCompositionElement=" + this.a + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dkoc() {
        this(null);
    }
}
