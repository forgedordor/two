package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class eabl extends eaex {
    public final eaar a;
    public final eaey b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eabl(eaar eaarVar, eaey eaeyVar) {
        this.a = eaarVar;
        this.b = eaeyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eaex
    public final eaar a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eaex
    public final eaey b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eaex) {
            eaex eaexVar = (eaex) obj;
            eaar eaarVar = this.a;
            if (eaarVar != null ? eaarVar.equals(eaexVar.a()) : eaexVar.a() == null) {
                if (this.b.equals(eaexVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        eaar eaarVar = this.a;
        return (((eaarVar == null ? 0 : eaarVar.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        eaey eaeyVar = this.b;
        return "SnapshotBlobAndResult{snapshotBlob=" + String.valueOf(this.a) + ", snapshotResult=" + eaeyVar.toString() + "}";
    }
}
