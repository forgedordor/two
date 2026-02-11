package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jbj {
    private final jgb a = new jgb(jbl.a);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jcr a() {
        jcr jcrVar = (jcr) this.a.first();
        e(jcrVar);
        return jcrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(jcr jcrVar) {
        if (!jcrVar.d()) {
            itw.d("DepthSortedSet.add called on an unattached node");
        }
        this.a.add(jcrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(jcr jcrVar) {
        return this.a.contains(jcrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        return this.a.isEmpty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(jcr jcrVar) {
        if (!jcrVar.d()) {
            itw.d("DepthSortedSet.remove called on an unattached node");
        }
        this.a.remove(jcrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a.toString();
    }
}
