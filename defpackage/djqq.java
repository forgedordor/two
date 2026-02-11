package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djqq implements djqd {
    private final fdae a;
    private final fctc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public djqq(fdae fdaeVar) {
        this.a = fdaeVar;
        this.b = fctd.b(3, fdaeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.djqd
    public final djqp a() {
        return (djqp) this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof djqq) && fdbq.f(this.a, ((djqq) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "LazyFavoriteUiData(initializer=" + this.a + ")";
    }
}
