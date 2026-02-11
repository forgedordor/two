package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lko extends fcyz implements fdat {
    /* synthetic */ Object a;
    final /* synthetic */ lmv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lko(lmv lmvVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = lmvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((lko) c((lmv) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        lmv lmvVar = (lmv) this.a;
        boolean z = false;
        if ((lmvVar instanceof ljt) && ((ljt) lmvVar).c <= ((ljt) this.b).c) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        lko lkoVar = new lko(this.b, fcxyVar);
        lkoVar.a = obj;
        return lkoVar;
    }
}
