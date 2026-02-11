package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ehas extends ehce {
    private final ehay a;
    private final ehcl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehas(ehay ehayVar, ehcl ehclVar) {
        if (ehayVar == null) {
            throw new NullPointerException("Null callbacks");
        }
        this.a = ehayVar;
        this.b = ehclVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehce
    public final ehay a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehce
    public final ehcl b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ehce) {
            ehce ehceVar = (ehce) obj;
            if (this.a.equals(ehceVar.a()) && this.b.equals(ehceVar.b())) {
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
        ehcl ehclVar = this.b;
        return "CallbackResult{callbacks=" + this.a.toString() + ", result=" + ehclVar.toString() + "}";
    }
}
