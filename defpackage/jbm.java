package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jbm {
    public final jbj a = new jbj();
    public final jbj b = new jbj();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(jcr jcrVar, boolean z) {
        if (z) {
            this.a.b(jcrVar);
            this.b.b(jcrVar);
        } else {
            if (this.a.c(jcrVar)) {
                return;
            }
            this.b.b(jcrVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        return (this.b.d() && this.a.d()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c(jcr jcrVar) {
        return this.a.c(jcrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(jcr jcrVar) {
        this.a.e(jcrVar);
        this.b.e(jcrVar);
    }
}
