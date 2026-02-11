package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbte extends cbtf {
    public final eyfn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbte(eyfn eyfnVar) {
        eyfnVar.getClass();
        this.a = eyfnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cbte) && fdbq.f(this.a, ((cbte) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Scytale(fileEncryptionMetadata=" + this.a + ")";
    }
}
