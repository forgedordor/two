package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egya extends egzp {
    private final ekhx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egya(ekhx ekhxVar) {
        if (ekhxVar == null) {
            throw new NullPointerException("Null notificationKeys");
        }
        this.a = ekhxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egzp, defpackage.egyk
    public final ekhx a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof egzp) {
            return this.a.equals(((egzp) obj).a());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SetKey{notificationKeys=" + this.a.toString() + "}";
    }
}
