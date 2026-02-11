package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnel extends fcyz implements fdat {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fdue c;
    final /* synthetic */ dneq d;
    final /* synthetic */ dnce e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnel(fdue fdueVar, dneq dneqVar, dnce dnceVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdueVar;
        this.d = dneqVar;
        this.e = dnceVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnel) c(obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (r1.fO(r9, r8) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdue fdueVar;
        dnel dnelVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Object obj2 = this.b;
            fdueVar = this.c;
            dneq dneqVar = this.d;
            dnce dnceVar = this.e;
            this.b = fdueVar;
            this.a = 1;
            dnfa dnfaVar = dneqVar.f;
            dnelVar = this;
            obj = dnfaVar.c(obj2, dnceVar, dnfaVar.b.a(), 50, dnelVar);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdueVar = (fdue) this.b;
        fctl.b(obj);
        dnelVar = this;
        dnelVar.b = null;
        dnelVar.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dnel dnelVar = new dnel(this.c, this.d, this.e, fcxyVar);
        dnelVar.b = obj;
        return dnelVar;
    }
}
