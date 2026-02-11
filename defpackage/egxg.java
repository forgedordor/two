package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egxg extends egxh {
    public final Object a;
    public final egxi b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egxg(Object obj, egxi egxiVar) {
        this.a = obj;
        this.b = egxiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof egxg)) {
            return false;
        }
        egxg egxgVar = (egxg) obj;
        return fdbq.f(this.a, egxgVar.a) && fdbq.f(this.b, egxgVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Object obj = this.a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "StaleRead(staleResponse=" + this.a + ", cause=" + this.b + ")";
    }
}
