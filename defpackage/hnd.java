package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hnd implements ibh {
    private final hna a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hnd(hna hnaVar) {
        this.a = hnaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof hnd) && fdbq.f(this.a, ((hnd) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
