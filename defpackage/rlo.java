package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rlo {
    public final rvf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rlo() {
        this(250L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(Object obj, int i, int i2) {
        rvf rvfVar = this.a;
        rln rlnVarA = rln.a(obj, i, i2);
        Object objH = rvfVar.h(rlnVarA);
        rlnVarA.b();
        return objH;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Object obj, int i, int i2, Object obj2) {
        this.a.i(rln.a(obj, i, i2), obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public rlo(long j) {
        this.a = new rlm(j);
    }
}
