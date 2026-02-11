package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amph implements cqto {
    final /* synthetic */ ampk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amph(ampk ampkVar) {
        this.a = ampkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fJ() {
        final ampk ampkVar = this.a;
        ampkVar.d = ampkVar.b.a(new anpi() { // from class: ampg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.anpi
            public final eiju a() {
                ampk ampkVar2 = ampkVar;
                return auvw.c(ampkVar2.a, fcyi.a, fdjz.a, new ampj(ampkVar2, null));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fK() {
        ampk ampkVar = this.a;
        cquc cqucVar = ampkVar.d;
        if (cqucVar != null) {
            cqucVar.a();
        }
        ampkVar.d = null;
    }
}
