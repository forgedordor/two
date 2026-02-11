package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnjc extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dnjd c;
    final /* synthetic */ String d;
    final /* synthetic */ fdat e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnjc(dnjd dnjdVar, String str, fdat fdatVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dnjdVar;
        this.d = str;
        this.e = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnjc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        Object obj2;
        dnmj dnmhVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar2 = (fdjx) this.f;
            dnjd dnjdVar = this.c;
            String str = this.d;
            this.f = fdjxVar2;
            this.b = 1;
            Object objD = dnjdVar.a.d(str, this);
            if (objD != fcylVar) {
                fdjxVar = fdjxVar2;
                obj = objD;
            }
            return fcylVar;
        }
        if (i != 1) {
            obj2 = this.a;
            fdjxVar = (fdjx) this.f;
            fctl.b(obj);
            dnmhVar = (dnmj) obj;
            if (dnmhVar == null) {
                dnmhVar = new dnmh(((dnkf) obj2).b());
            }
            dnnp dnnpVar = new dnnp(dnmhVar, (dnkf) obj2, null, dnnl.a, false, 20);
            if (fdjy.g(fdjxVar)) {
                this.e.a(this.c.b, dnnpVar);
            }
            return fctx.a;
        }
        fdjxVar = (fdjx) this.f;
        fctl.b(obj);
        dnkf dnjrVar = (dnkf) obj;
        if (dnjrVar == null) {
            dnjrVar = new dnjr(this.d);
        }
        dnjd dnjdVar2 = this.c;
        String str2 = this.d;
        this.f = fdjxVar;
        this.a = dnjrVar;
        this.b = 2;
        Object objE = dnjdVar2.a.e(str2, this);
        if (objE != fcylVar) {
            obj2 = dnjrVar;
            obj = objE;
            dnmhVar = (dnmj) obj;
            if (dnmhVar == null) {
            }
            dnnp dnnpVar2 = new dnnp(dnmhVar, (dnkf) obj2, null, dnnl.a, false, 20);
            if (fdjy.g(fdjxVar)) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dnjc dnjcVar = new dnjc(this.c, this.d, this.e, fcxyVar);
        dnjcVar.f = obj;
        return dnjcVar;
    }
}
