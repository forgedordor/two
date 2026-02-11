package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eazc extends eazd {
    private final ekik a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eazc(ekik ekikVar) {
        this.a = ekikVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eazh
    public final int a() {
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eazd, defpackage.eazh
    public final ekik b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof eazh) {
            eazh eazhVar = (eazh) obj;
            if (eazhVar.a() == 1 && this.a.equals(eazhVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ekpg.a(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ExperimentIdsOrError{experimentIds=" + this.a.toString() + "}";
    }
}
