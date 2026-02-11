package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvry extends fcyz implements fdat {
    int a;
    final /* synthetic */ bvsb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvry(bvsb bvsbVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bvsbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvry) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            return obj;
        }
        cmfo cmfoVarN = this.b.n();
        fdap fdapVar = new fdap() { // from class: bvrx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                bvqr bvqrVar = (bvqr) obj2;
                bvqrVar.getClass();
                bvqp bvqpVar = (bvqp) bvqrVar.toBuilder();
                bvqpVar.getClass();
                boolean z = !((bvqr) bvqpVar.instance).l;
                bvqpVar.copyOnWrite();
                ((bvqr) bvqpVar.instance).l = z;
                return bvqs.b(bvqpVar);
            }
        };
        this.a = 1;
        Object objD = cmfoVarN.d(fdapVar, this);
        return objD == fcylVar ? fcylVar : objD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvry(this.b, fcxyVar);
    }
}
