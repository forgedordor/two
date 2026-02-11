package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class elbc extends elbb implements elbo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.elbb, defpackage.elca
    public /* bridge */ /* synthetic */ Iterable b(Object obj) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof elbo)) {
            return false;
        }
        elbo elboVar = (elbo) obj;
        elboVar.g();
        return d().equals(elboVar.d()) && new elba(this).equals(elboVar.c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return new elba(this).hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "isDirected: true, allowsSelfLoops: false, nodes: " + d().toString() + ", edges: " + new elba(this).toString();
    }
}
