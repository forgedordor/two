package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajmj implements ajmz {
    public final amvr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajmj(amvr amvrVar) {
        amvrVar.getClass();
        this.a = amvrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ajmj) && fdbq.f(this.a, ((ajmj) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "MessageSummary(content=" + this.a + ")";
    }
}
