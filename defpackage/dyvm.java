package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dyvm extends dyvv {
    private final dyvl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyvm(dyvl dyvlVar) {
        this.b = dyvlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyvv
    public final dyvl b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.res
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dyvv) {
            return this.b.equals(((dyvv) obj).b());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.res
    public final int hashCode() {
        return this.b.hashCode() ^ 1000003;
    }
}
