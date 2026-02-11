package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class drer extends dret {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dret)) {
            return false;
        }
        dret dretVar = (dret) obj;
        dretVar.b();
        dretVar.a();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return 385623363;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "DeleteStatusUpdateParams{markAsUndeleted=false, deleteStatus=PENDING_DELETE}";
    }

    @Override // defpackage.dret
    public final void a() {
    }

    @Override // defpackage.dret
    public final void b() {
    }
}
