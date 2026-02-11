package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lkz extends fcyz implements fdat {
    int a;
    final /* synthetic */ llo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lkz(llo lloVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = lloVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((lkz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        if (r1.a(r2, r3) == r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        llo lloVar = this.b;
        this.a = 1;
        Object objHJ = ((fdme) lloVar.d.c).hJ(this);
        if (objHJ != fcylVar) {
            objHJ = fctx.a;
        }
        if (objHJ != fcylVar) {
        }
        return fcylVar;
        llo lloVar2 = this.b;
        fdpl fdplVarA = fdqc.a(lloVar2.c().c());
        lky lkyVar = new lky(lloVar2);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new lkz(this.b, fcxyVar);
    }
}
