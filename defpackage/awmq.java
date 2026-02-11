package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awmq {
    public final awmp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awmq(awmp awmpVar) {
        awmpVar.getClass();
        this.a = awmpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof awmq) && fdbq.f(this.a, ((awmq) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "GroupCacheEntry(group=" + this.a + ")";
    }
}
