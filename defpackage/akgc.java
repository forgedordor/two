package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akgc implements cqto {
    final /* synthetic */ akgi a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akgc(akgi akgiVar) {
        this.a = akgiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fJ() {
        final akgi akgiVar = this.a;
        akgiVar.e = cqty.b(akgiVar.b.a(akgi.j(akgiVar.c.a), "PenpalObservableSupplier#penpalQuery").f(new cqtk() { // from class: akfw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                return akgiVar.d();
            }
        }, "PenpalObservableSupplier::register", "PenpalObservableSupplier::callback", "PenpalObservableSupplier::unregister"), akgiVar.d.a(new anpi() { // from class: akgb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.anpi
            public final eiju a() {
                return akgiVar.d();
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fK() {
        akgi akgiVar = this.a;
        cquc cqucVar = akgiVar.e;
        if (cqucVar != null) {
            cqucVar.a();
        }
        akgiVar.e = null;
    }
}
