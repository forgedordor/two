package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class owd {
    private final oqp a = new oqp(new fdap() { // from class: ovt
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            fdae fdaeVar = (fdae) obj;
            fdaeVar.getClass();
            fdaeVar.invoke();
            return fctx.a;
        }
    }, null);

    public abstract Object b(owe oweVar);

    public abstract Object c(ovx ovxVar, fcxy fcxyVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean d() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        if (this.a.c() && ovs.a(3)) {
            toString();
            ovs.b(3, "Invalidated PagingSource ".concat(toString()));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(fdae fdaeVar) {
        fdaeVar.getClass();
        this.a.a(fdaeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(fdae fdaeVar) {
        fdaeVar.getClass();
        this.a.b(fdaeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h() {
        return this.a.a;
    }
}
