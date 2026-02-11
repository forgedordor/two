package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cnqm extends cnrw {
    private final long a;
    private final cmtz b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cnqm(long j, cmtz cmtzVar) {
        this.a = j;
        this.b = cmtzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnrw
    public final long a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnrw
    public final cmtz b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cnrw) {
            cnrw cnrwVar = (cnrw) obj;
            if (this.a == cnrwVar.a() && this.b.equals(cnrwVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        long j = this.a;
        return ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ThreadMergeData{oldThreadId=" + this.a + ", newThreadData=" + this.b.toString() + "}";
    }
}
