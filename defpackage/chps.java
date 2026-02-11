package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chps {
    public final chpr a;
    public final chpt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chps(chpr chprVar, chpt chptVar) {
        chprVar.getClass();
        this.a = chprVar;
        this.b = chptVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof chps)) {
            return false;
        }
        chps chpsVar = (chps) obj;
        return this.a == chpsVar.a && fdbq.f(this.b, chpsVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        chpt chptVar = this.b;
        return iHashCode + (chptVar == null ? 0 : chptVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SelfProfileSharingConstraints(sharingAbility=" + this.a + ", sharingData=" + this.b + ")";
    }
}
