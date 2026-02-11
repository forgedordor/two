package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhyt {
    public final dhyv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhyt(dhyv dhyvVar) {
        this.a = dhyvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dhyt) && fdbq.f(this.a, ((dhyt) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ClassificationResult(verdict=" + this.a + ")";
    }
}
