package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmct extends fcyz implements fdat {
    int a;
    final /* synthetic */ dmdo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmct(dmdo dmdoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dmdoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmct) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            dmdo dmdoVar = this.b;
            fduj fdujVarI = dmdoVar.a().i();
            dmcs dmcsVar = new dmcs(dmdoVar);
            this.a = 1;
            if (fdujVarI.a(dmcsVar, this) == fcylVar) {
                return fcylVar;
            }
        }
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmct(this.b, fcxyVar);
    }
}
