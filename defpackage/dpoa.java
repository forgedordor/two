package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpoa implements dpnt {
    private final fdjx a;
    private final fduf b;
    private final fdpl c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpoa(fdjx fdjxVar) {
        fdjxVar.getClass();
        this.a = fdjxVar;
        fduf fdufVarA = fdvf.a(null);
        this.b = fdufVarA;
        this.c = new dpnz(fdufVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(dpnu dpnuVar) {
        fduf fdufVar;
        Object objC;
        dpnu dpnuVar2;
        do {
            fdufVar = this.b;
            objC = fdufVar.c();
            dpnuVar2 = (dpnu) objC;
        } while (!fdufVar.g(objC, dpnuVar));
        if (dpnuVar2 != null) {
            dpnuVar2.b.t(null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpnt
    public final fdpl a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dpnt
    public final void b(dpmh dpmhVar) {
        fdjx fdjxVar = this.a;
        fdmt fdmtVar = new fdmt((fdlr) fdjxVar.hE().get(fdlr.c));
        d(new dpnu(new dpmg(dpmhVar.b(fdjy.b(fdjxVar.hE().plus(fdmtVar)), new dpnv(this)), dpmhVar.a(), new dpnw(dpmhVar, this)), fdmtVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        d(null);
    }
}
