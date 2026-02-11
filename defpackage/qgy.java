package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class qgy implements qhb {
    public final qhp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qgy(qhp qhpVar) {
        this.a = qhpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qhb
    public final fdpl a(pzj pzjVar) {
        pzjVar.getClass();
        return new fdpb(new qgx(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qhb
    public final boolean c(qjn qjnVar) {
        return b(qjnVar) && e(this.a.b());
    }

    protected abstract int d();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean e(Object obj) {
        throw null;
    }
}
