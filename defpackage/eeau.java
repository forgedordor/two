package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eeau implements fdat {
    final /* synthetic */ hox a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eeau(hox hoxVar) {
        this.a = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            hmlVar.v(5004770);
            final hox hoxVar = this.a;
            boolean zD = hmlVar.D(hoxVar);
            Object objF = hmlVar.f();
            if (zD || objF == hmk.a) {
                objF = new fdae() { // from class: eeat
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        eeaw.c(hoxVar, false);
                        return fctx.a;
                    }
                };
                hmlVar.y(objF);
            }
            hmlVar.o();
            dtdi.e((fdae) objF, null, false, null, null, null, edxr.c, hmlVar, 805306368, 510);
        }
        return fctx.a;
    }
}
