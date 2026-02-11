package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dvby extends fcyz implements fdat {
    int a;
    final /* synthetic */ dvca b;
    final /* synthetic */ dvbn c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dvby(dvca dvcaVar, dvbn dvbnVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dvcaVar;
        this.c = dvbnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dvby) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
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
        dvca dvcaVar = this.b;
        dvbn dvbnVar = this.c;
        this.a = 1;
        Object objF = dvcaVar.f(dvbnVar, this);
        return objF == fcylVar ? fcylVar : objF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dvby(this.b, this.c, fcxyVar);
    }
}
