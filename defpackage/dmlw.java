package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmlw implements dmlx {
    public final dojw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmlw(dojw dojwVar) {
        dojwVar.getClass();
        this.a = dojwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dmlw) && fdbq.f(this.a, ((dmlw) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Success(media=" + this.a + ")";
    }
}
