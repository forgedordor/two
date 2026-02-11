package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bwni extends fcyz implements fdat {
    final /* synthetic */ bwnn a;
    final /* synthetic */ aubq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwni(bwnn bwnnVar, aubq aubqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = bwnnVar;
        this.b = aubqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bwni) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        bwnn bwnnVar = this.a;
        dggw dggwVar = (dggw) bwnnVar.b.b();
        dggl dgglVar = (dggl) bwnnVar.c.b();
        String str = this.b.d;
        str.getClass();
        return Boolean.valueOf(dggwVar.u(dgglVar.a(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bwni(this.a, this.b, fcxyVar);
    }
}
