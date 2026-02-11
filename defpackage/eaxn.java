package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eaxn extends eayw {
    private final long a;
    private final ebba b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eaxn(long j, ebba ebbaVar) {
        this.a = j;
        if (ebbaVar == null) {
            throw new NullPointerException("Null observations");
        }
        this.b = ebbaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eayw
    public final long a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eayw
    public final ebba b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eayw) {
            eayw eaywVar = (eayw) obj;
            if (this.a == eaywVar.a() && this.b.equals(eaywVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = this.a;
        return ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ObservationStoreData{observationStoreId=" + this.a + ", observations=" + this.b.toString() + "}";
    }
}
