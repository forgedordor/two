package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tbt {
    public final fcyh a;
    private final fctc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tbt(final fcsu fcsuVar, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcyhVar.getClass();
        this.a = fcyhVar;
        this.b = fctd.a(new fdae() { // from class: tbp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                cmgg cmggVarC = cmgh.c();
                cmggVarC.d(cmfn.D2D_SOURCE_SESSION_DATA);
                cmggVarC.f(tci.a);
                return ((cmgk) fcsuVar.b()).a(cmggVarC.a());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cmfo a() {
        return (cmfo) this.b.a();
    }
}
