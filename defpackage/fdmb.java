package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdmb extends fdlx {
    final /* synthetic */ fdme a;
    private final fear b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdmb(fdme fdmeVar, fear fearVar) {
        this.a = fdmeVar;
        this.b = fearVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlx
    public final void a(Throwable th) {
        fdme fdmeVar = this.a;
        Object objE = fdmeVar.E();
        if (!(objE instanceof fdjg)) {
            objE = fdmf.b(objE);
        }
        this.b.j(fdmeVar, objE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdlx
    public final boolean b() {
        return false;
    }
}
