package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqcs {
    public static final eqcs a = new eqcs(eqcp.q, eqcr.a);
    public final eqcp b;
    public final eqcr c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqcs(eqcp eqcpVar, eqcr eqcrVar) {
        eqcpVar.getClass();
        eqcrVar.getClass();
        this.b = eqcpVar;
        this.c = eqcrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eqcs)) {
            return false;
        }
        eqcs eqcsVar = (eqcs) obj;
        return this.b == eqcsVar.b && this.c == eqcsVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TachygramErrorReason(tachygramError=" + this.b + ", recoveryType=" + this.c + ")";
    }
}
