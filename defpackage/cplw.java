package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cplw extends cptk {
    private final evqs a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cplw(evqs evqsVar) {
        this.a = evqsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cptk
    public final evqs a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cptk)) {
            return false;
        }
        cptk cptkVar = (cptk) obj;
        evqs evqsVar = this.a;
        return evqsVar == null ? cptkVar.a() == null : evqsVar.equals(cptkVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        evqs evqsVar = this.a;
        return (evqsVar == null ? 0 : evqsVar.hashCode()) ^ 1000003;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CmsMessageCalculatedPartData{thumbnailData=" + String.valueOf(this.a) + "}";
    }
}
