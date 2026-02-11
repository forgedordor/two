package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqdh extends eqea {
    private final ezol a;
    private final eqdz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqdh(ezol ezolVar, eqdz eqdzVar) {
        this.a = ezolVar;
        this.b = eqdzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqea
    public final eqdz a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqea
    public final ezol b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eqea) {
            eqea eqeaVar = (eqea) obj;
            if (this.a.equals(eqeaVar.b()) && this.b.equals(eqeaVar.a())) {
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
        eqdz eqdzVar = this.b;
        return "GroupMember{id=" + this.a.toString() + ", role=" + eqdzVar.toString() + "}";
    }
}
