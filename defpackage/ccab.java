package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccab extends ccad {
    public final ccar a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccab(ccar ccarVar) {
        this.a = ccarVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ccab) && fdbq.f(this.a, ((ccab) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "OutgoingMessage(outgoingMlsRcsMessage=" + this.a + ")";
    }
}
