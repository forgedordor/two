package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class esmc extends esmu {
    private final String a;
    private final esmt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public esmc(String str, esmt esmtVar) {
        this.a = str;
        this.b = esmtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esmu
    public final esmt a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esmu
    public final String b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof esmu) {
            esmu esmuVar = (esmu) obj;
            if (this.a.equals(esmuVar.b())) {
                esmuVar.c();
                esmt esmtVar = this.b;
                if (esmtVar != null ? esmtVar.equals(esmuVar.a()) : esmuVar.a() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 1000003;
        esmt esmtVar = this.b;
        return (iHashCode * (-721379959)) ^ (esmtVar == null ? 0 : esmtVar.hashCode());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "GrpcMethodConfig{service=" + this.a + ", method=null, grpcRetryConfig=" + String.valueOf(this.b) + "}";
    }

    @Override // defpackage.esmu
    public final void c() {
    }
}
