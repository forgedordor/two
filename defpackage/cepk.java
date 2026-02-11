package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cepk implements cepf {
    private final cepc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cepk(cepc cepcVar) {
        this.a = cepcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final eywc g() {
        cepc cepcVar = this.a;
        return (eywc) ceqb.c(eywe.a(cepcVar.a()), cepcVar.b(), false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cepf
    public final eiju a(ezho ezhoVar) {
        return eiju.g(g().b(ezhoVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cepf
    public final eiju b(ezim ezimVar) {
        return eiju.g(g().c(ezimVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cepf
    public final eiju c(ezkf ezkfVar) {
        return eiju.g(g().d(ezkfVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cepf
    public final eiju d(ezlz ezlzVar) {
        return eiju.g(g().e(ezlzVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cepf
    public final eiju e(ezjl ezjlVar) {
        return eiju.g(g().f(ezjlVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cepf
    public final void f(ezkl ezklVar, fcsf fcsfVar) {
        ejwl.m(!ecem.g(), "Method must not be called on MainThread");
        cepc cepcVar = this.a;
        ((eywd) ceqb.c(eywe.b(cepcVar.a()), cepcVar.b(), true)).b(ezklVar, fcsfVar);
    }
}
