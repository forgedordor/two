package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amop implements cqto {
    final /* synthetic */ amos a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amop(amos amosVar) {
        this.a = amosVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fJ() {
        final amos amosVar = this.a;
        amosVar.d = cqty.a(fcva.b(amosVar.c.a(new anpi() { // from class: amoo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.anpi
            public final eiju a() {
                amos amosVar2 = amosVar;
                return auvw.c(amosVar2.b, fcyi.a, fdjz.a, new amor(amosVar2, null));
            }
        })));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fK() {
        amos amosVar = this.a;
        cquc cqucVar = amosVar.d;
        if (cqucVar != null) {
            cqucVar.a();
        }
        amosVar.d = null;
    }
}
