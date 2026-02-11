package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
abstract class fbry extends fbnh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public void c(String str, Throwable th) {
        g().c(str, th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public void d() {
        g().d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public void e(int i) {
        g().e(i);
    }

    protected abstract fbnh g();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnh
    public final boolean k() {
        return g().k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ejwf ejwfVarB = ejwg.b(this);
        ejwfVarB.b("delegate", g());
        return ejwfVarB.toString();
    }
}
