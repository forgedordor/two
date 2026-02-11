package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egdc extends egbv {
    public final efwo a;
    public final egbs b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egdc(efwo efwoVar, egbs egbsVar) {
        if (efwoVar == null) {
            throw new NullPointerException("Null id");
        }
        this.a = efwoVar;
        this.b = egbsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egbv
    public final efwo a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egbv
    public final egbs b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof egbv) {
            egbv egbvVar = (egbv) obj;
            if (this.a.equals(egbvVar.a()) && this.b.equals(egbvVar.b())) {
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
        egbs egbsVar = this.b;
        return "AccountContext{id=" + this.a.toString() + ", info=" + egbsVar.toString() + "}";
    }
}
