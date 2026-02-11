package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cqek extends cqgg {
    private final int a;
    private final cqex b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqek(int i, cqex cqexVar) {
        this.a = i;
        if (cqexVar == null) {
            throw new NullPointerException("Null networkTransport");
        }
        this.b = cqexVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqgg
    public final int a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqgg
    public final cqex b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cqgg) {
            cqgg cqggVar = (cqgg) obj;
            if (this.a == cqggVar.a() && this.b.equals(cqggVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "NetworkTypePair{networkCapabilities=" + this.a + ", networkTransport=" + this.b.toString() + "}";
    }
}
