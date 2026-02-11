package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnem extends fcyz implements fdat {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fdue c;
    final /* synthetic */ dneq d;
    final /* synthetic */ dnce e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnem(fdue fdueVar, dneq dneqVar, dnce dnceVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdueVar;
        this.d = dneqVar;
        this.e = dnceVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnem) c((dneb) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        if (r1.fO(r6, r5) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdue fdueVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            dneb dnebVar = (dneb) this.b;
            fdueVar = this.c;
            dneq dneqVar = this.d;
            dnce dnceVar = this.e;
            this.b = fdueVar;
            this.a = 1;
            dnfa dnfaVar = dneqVar.f;
            obj = dnfaVar.d(dnebVar, dnfaVar.b.a(), dnceVar, 50, this);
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
        this.b = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dnem dnemVar = new dnem(this.c, this.d, this.e, fcxyVar);
        dnemVar.b = obj;
        return dnemVar;
    }
}
