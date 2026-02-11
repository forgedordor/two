package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amog implements cqto {
    final /* synthetic */ amok a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amog(amok amokVar) {
        this.a = amokVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fJ() {
        final amok amokVar = this.a;
        amokVar.c = amokVar.b.a(new anpi() { // from class: amof
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.anpi
            public final eiju a() {
                amok amokVar2 = amokVar;
                return auvw.c(amokVar2.a, fcyi.a, fdjz.a, new amoj(amokVar2, null));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fK() {
        amok amokVar = this.a;
        cquc cqucVar = amokVar.c;
        if (cqucVar != null) {
            cqucVar.a();
        }
        amokVar.c = null;
    }
}
