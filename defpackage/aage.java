package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aage extends fcyz implements fdat {
    int a;
    final /* synthetic */ aagf b;
    final /* synthetic */ fdpl c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aage(aagf aagfVar, fdpl fdplVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = aagfVar;
        this.c = fdplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aage) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0049, code lost:
    
        if (r8 == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdkf fdkfVarC;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.d;
            fdkf fdkfVarC2 = fdil.c(fdjxVar, null, new aagd(this.c, null), 3);
            fdkfVarC = fdil.c(fdjxVar, null, new aagc(this.b, null), 3);
            this.d = fdkfVarC;
            this.a = 1;
            obj = fdkfVarC2.c(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (((Boolean) obj).booleanValue()) {
                this.b.e.a(false);
            } else {
                this.b.e.a(true);
            }
            return fctx.a;
        }
        fdkfVarC = (fdkf) this.d;
        fctl.b(obj);
        if (obj != null) {
            this.d = null;
            this.a = 2;
            obj = fdkfVarC.c(this);
        }
        this.b.e.a(true);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aage aageVar = new aage(this.b, this.c, fcxyVar);
        aageVar.d = obj;
        return aageVar;
    }
}
