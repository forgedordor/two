package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cxxv extends fcyz implements fdap {
    int a;
    final /* synthetic */ cxyh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxxv(cxyh cxyhVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = cxyhVar;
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
        cxyh cxyhVar = this.b;
        this.a = 1;
        cxze cxzeVar = cxyhVar.a;
        Object objA = fdin.a(eicg.a(cxzeVar.d), new cxzg(null, cxzeVar), this);
        return objA == fcylVar ? fcylVar : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new cxxv(this.b, (fcxy) obj).b(fctx.a);
    }
}
