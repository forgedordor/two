package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chct implements chda {
    private final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chct(int i) {
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof chct) && this.a == ((chct) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder("UnexpectedLinkState(error=");
        sb.append((Object) (this.a != 1 ? "VALID" : "DISABLED"));
        sb.append(")");
        return sb.toString();
    }
}
