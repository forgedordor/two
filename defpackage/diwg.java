package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class diwg extends fcyz implements fdat {
    int a;
    final /* synthetic */ diwl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public diwg(diwl diwlVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = diwlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((diwg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            final diwl diwlVar = this.b;
            dfu dfuVarA = dea.a(new fdap() { // from class: diwf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    dft dftVar = (dft) obj2;
                    dftVar.a = 1700;
                    Float fValueOf = Float.valueOf(0.0f);
                    dfs dfsVarA = dftVar.a(fValueOf, 0);
                    des desVar = dev.a;
                    dfsVarA.b = desVar;
                    dftVar.a(Float.valueOf(diwlVar.g), 500).b = desVar;
                    dftVar.a(fValueOf, 700);
                    return fctx.a;
                }
            });
            Float f = new Float(0.0f);
            dgf dgfVar = new dgf(2, dfuVarA, dgm.b(diwlVar.f));
            this.a = 1;
            if (ddp.k(diwlVar.d, f, dgfVar, null, this, 12) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new diwg(this.b, fcxyVar);
    }
}
