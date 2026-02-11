package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cspo {
    public final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cspo(String str) {
        str.getClass();
        this.a = str;
        if (fdgn.H(str)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cspo) && fdbq.f(this.a, ((cspo) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BugleParticipantIdWrapper(participantId=" + this.a + ")";
    }
}
