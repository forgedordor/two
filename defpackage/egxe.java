package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egxe extends egxh {
    public final egxi a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egxe(egxi egxiVar) {
        this.a = egxiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof egxe) && fdbq.f(this.a, ((egxe) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        egxi egxiVar = this.a;
        if (egxiVar == null) {
            return 0;
        }
        return egxiVar.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Reading(cause=" + this.a + ")";
    }
}
