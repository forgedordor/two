package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class doeg implements fdpm {
    final /* synthetic */ doem a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public doeg(doem doemVar) {
        this.a = doemVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        dnes dnesVar = (dnes) fdey.f((fdev) obj);
        epiv epivVar = dnesVar != null ? (epiv) dnesVar.a : null;
        doem doemVar = this.a;
        if (doemVar.bD() != null) {
            doemVar.q(epivVar);
        } else {
            doemVar.e = epivVar;
        }
        doemVar.bL();
        return fctx.a;
    }
}
