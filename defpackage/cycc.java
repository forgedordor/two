package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cycc implements fdat {
    final /* synthetic */ cyci a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cycc(cyci cyciVar) {
        this.a = cyciVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            hmlVar.v(5004770);
            final cyci cyciVar = this.a;
            boolean zF = hmlVar.F(cyciVar);
            Object objF = hmlVar.f();
            if (zF || objF == hmk.a) {
                objF = new fdae() { // from class: cycb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        eg egVarG = ((cybv) cyciVar.a.b()).G();
                        if (egVarG != null) {
                            egVarG.finish();
                        }
                        return fctx.a;
                    }
                };
                hmlVar.y(objF);
            }
            hmlVar.o();
            dtfk.b((fdae) objF, null, false, null, null, cybq.b, hmlVar, 1572864, 62);
        }
        return fctx.a;
    }
}
