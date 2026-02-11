package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chdm extends chdq {
    public final aufh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chdm(aufh aufhVar) {
        aufhVar.getClass();
        this.a = aufhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof chdm) && fdbq.f(this.a, ((chdm) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "IncomingChatApiRequest(incomingChatMessageRequest=" + this.a + ")";
    }
}
