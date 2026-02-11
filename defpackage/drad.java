package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class drad extends drah {
    public final ewun a;
    public final ewur b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drad(ewun ewunVar, ewur ewurVar) {
        if (ewunVar == null) {
            throw new NullPointerException("Null batchSyncRequest");
        }
        this.a = ewunVar;
        if (ewurVar == null) {
            throw new NullPointerException("Null batchSyncResponse");
        }
        this.b = ewurVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.drah
    public final ewun a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.drah
    public final ewur b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof drah) {
            drah drahVar = (drah) obj;
            if (this.a.equals(drahVar.a()) && this.b.equals(drahVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ewur ewurVar = this.b;
        return "BatchSyncResult{batchSyncRequest=" + this.a.toString() + ", batchSyncResponse=" + ewurVar.toString() + "}";
    }
}
