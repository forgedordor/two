package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnfg extends fcyz implements fdap {
    int a;
    final /* synthetic */ dnfr b;
    final /* synthetic */ dneb c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnfg(dnfr dnfrVar, dneb dnebVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = dnfrVar;
        this.c = dnebVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            dnfr dnfrVar = this.b;
            dneb dnebVar = this.c;
            this.a = 1;
            if (dnfrVar.g.fO(dnebVar, this) != fcylVar) {
            }
        }
        fctl.b(obj);
        if (i != 1) {
            if (i != 2) {
                return obj;
            }
        }
        dnfr dnfrVar2 = this.b;
        dneb dnebVar2 = this.c;
        fcyh fcyhVarHE = dnfrVar2.c.hE();
        dnff dnffVar = new dnff(dnfrVar2, dnebVar2, null);
        this.a = 3;
        Object objA = fdin.a(fcyhVarHE, dnffVar, this);
        return objA != fcylVar ? fcylVar : objA;
        dnfr dnfrVar3 = this.b;
        if (dnfrVar3.h.b()) {
            fdue fdueVarD = dnfrVar3.d();
            dneb dnebVar3 = this.c;
            this.a = 2;
            if (fdueVarD.fO(dnebVar3, this) != fcylVar) {
                dnfr dnfrVar22 = this.b;
                dneb dnebVar22 = this.c;
                fcyh fcyhVarHE2 = dnfrVar22.c.hE();
                dnff dnffVar2 = new dnff(dnfrVar22, dnebVar22, null);
                this.a = 3;
                Object objA2 = fdin.a(fcyhVarHE2, dnffVar2, this);
                if (objA2 != fcylVar) {
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new dnfg(this.b, this.c, (fcxy) obj).b(fctx.a);
    }
}
