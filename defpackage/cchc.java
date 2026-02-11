package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cchc {
    public final evqs a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cchc(evqs evqsVar) {
        evqsVar.getClass();
        this.a = evqsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cchc) && fdbq.f(this.a, ((cchc) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MlsMessage(bytes=" + this.a + ")";
    }
}
