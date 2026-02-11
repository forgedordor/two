package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnrm extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dnro c;
    final /* synthetic */ String d;
    final /* synthetic */ boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnrm(dnro dnroVar, String str, boolean z, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dnroVar;
        this.d = str;
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnrm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        dnmj dnmhVar;
        String str;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            dnro dnroVar = this.c;
            String str2 = this.d;
            dnkk dnkkVarA = dnroVar.a();
            this.b = 1;
            obj = dnkkVarA.d(str2, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            obj2 = this.a;
            fctl.b(obj);
            dnmhVar = (dnmj) obj;
            if (dnmhVar == null) {
                dnmhVar = new dnmh(((dnkf) obj2).b());
            }
            dnmj dnmjVar = dnmhVar;
            dnro dnroVar2 = this.c;
            dnih dnihVar = ((dnhl) dnroVar2.bG().invoke()).a;
            dnsj dnsjVar = dnroVar2.ah;
            dnihVar.f(new dnnp(dnmjVar, (dnkf) obj2, null, (dnsjVar != null || (str = dnsjVar.i) == null) ? dnnk.a : new dnnn(str), this.e, 4));
            return fctx.a;
        }
        fctl.b(obj);
        dnkf dnjrVar = (dnkf) obj;
        if (dnjrVar == null) {
            dnjrVar = new dnjr(this.d);
        }
        dnro dnroVar3 = this.c;
        String str3 = this.d;
        dnkk dnkkVarA2 = dnroVar3.a();
        this.a = dnjrVar;
        this.b = 2;
        Object objE = dnkkVarA2.e(str3, this);
        if (objE != fcylVar) {
            obj2 = dnjrVar;
            obj = objE;
            dnmhVar = (dnmj) obj;
            if (dnmhVar == null) {
            }
            dnmj dnmjVar2 = dnmhVar;
            dnro dnroVar22 = this.c;
            dnih dnihVar2 = ((dnhl) dnroVar22.bG().invoke()).a;
            dnsj dnsjVar2 = dnroVar22.ah;
            dnihVar2.f(new dnnp(dnmjVar2, (dnkf) obj2, null, (dnsjVar2 != null || (str = dnsjVar2.i) == null) ? dnnk.a : new dnnn(str), this.e, 4));
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnrm(this.c, this.d, this.e, fcxyVar);
    }
}
