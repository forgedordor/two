package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eqcj extends eqdb {
    private final evqs a;
    private final eqcn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqcj(evqs evqsVar, eqcn eqcnVar) {
        this.a = evqsVar;
        this.b = eqcnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqdb
    public final eqcn a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqdb
    public final evqs b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eqdb) {
            eqdb eqdbVar = (eqdb) obj;
            if (this.a.equals(eqdbVar.b()) && this.b.equals(eqdbVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        eqcn eqcnVar = this.b;
        return "TransportMessage{content=" + this.a.toString() + ", contentType=" + eqcnVar.toString() + "}";
    }
}
