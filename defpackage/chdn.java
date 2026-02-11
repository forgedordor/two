package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chdn extends chdq {
    public final ezjj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chdn(ezjj ezjjVar) {
        this.a = ezjjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof chdn) && fdbq.f(this.a, ((chdn) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "IncomingInboxMessage(inboxMessage=" + this.a + ")";
    }
}
