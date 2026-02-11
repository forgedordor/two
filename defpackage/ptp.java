package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ptp {
    public final pta a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ptp() {
        this(pta.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ptp) {
            return fdbq.f(this.a, ((ptp) obj).a);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ptp: {bounds=" + this.a + '}';
    }

    public ptp(pta ptaVar) {
        ptaVar.getClass();
        this.a = ptaVar;
    }
}
