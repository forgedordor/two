package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akzq implements cqto {
    final /* synthetic */ akzt a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akzq(akzt akztVar) {
        this.a = akztVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fJ() {
        final akzt akztVar = this.a;
        akztVar.d = akztVar.b.a(akzt.d(akztVar.c.a), "MessageAnnotationSuggestionObservableSupplier#suggestionsQueryMessageAnnotations").f(new cqtk() { // from class: akzo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                akzt akztVar2 = akztVar;
                return auvw.c(akztVar2.a, fcyi.a, fdjz.a, new akzs(akztVar2, null));
            }
        }, "MessageAnnotationSuggestionObservableSupplier::register", "MessageAnnotationSuggestionObservableSupplier::callback", "MessageAnnotationSuggestionObservableSupplier::unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqto
    public final void fK() {
        akzt akztVar = this.a;
        cquc cqucVar = akztVar.d;
        if (cqucVar != null) {
            cqucVar.a();
        }
        akztVar.d = null;
    }
}
