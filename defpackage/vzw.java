package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vzw implements wac {
    public final ajli a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vzw(ajli ajliVar) {
        this.a = ajliVar;
        if (ajliVar == ajli.NONE) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vzw) && this.a == ((vzw) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DisabledTransportCapabilityData(composeDisabledReason=" + this.a + ")";
    }
}
