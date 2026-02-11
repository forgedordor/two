package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvvm extends fcyz implements fdat {
    int a;
    final /* synthetic */ bvvn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvvm(bvvn bvvnVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bvvnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvvm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            bvvn bvvnVar = this.b;
            eiju eijuVarE = ((bvut) bvvnVar.d.b()).e(bvvnVar.f.d);
            eijuVarE.getClass();
            this.a = 1;
            obj = fdxs.c(eijuVarE, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (i == 2) {
                bvvn bvvnVar2 = this.b;
                fcyh fcyhVarA = eicg.a(bvvnVar2.c);
                bvvl bvvlVar = new bvvl(null, bvvnVar2);
                this.a = 3;
                if (fdin.a(fcyhVarA, bvvlVar, this) == fcylVar) {
                    return fcylVar;
                }
            }
            return null;
        }
        fctl.b(obj);
        if (((Boolean) obj).booleanValue()) {
            bvvn bvvnVar3 = this.b;
            this.a = 2;
            if (bvvnVar3.f(this) != fcylVar) {
            }
        } else {
            bvvn bvvnVar4 = this.b;
            bwvi bwviVar = bwvi.DOWNGRADE_E2EE_NOT_PROVISIONED;
            this.a = 4;
            if (bvvnVar4.j(bwviVar, this) != fcylVar) {
                return null;
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvvm(this.b, fcxyVar);
    }
}
