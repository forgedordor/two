package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dkrz extends fcyz implements fdat {
    int a;
    final /* synthetic */ ddp b;
    final /* synthetic */ hox c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dkrz(ddp ddpVar, hox hoxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ddpVar;
        this.c = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dkrz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (defpackage.ddp.k(r6, r7, r8, null, r12, 12) != r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ddp ddpVar = this.b;
            this.a = 1;
            if (ddpVar.f(this) != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            return fctx.a;
        }
        ddp ddpVar2 = this.b;
        Float f = new Float(true != dksh.e(this.c) ? 0.0f : -180.0f);
        dia diaVarC = dea.c(300, 0, dev.a, 2);
        this.a = 3;
        ddp ddpVar3 = this.b;
        Float f2 = new Float(true != dksh.e(this.c) ? -180.0f : 0.0f);
        this.a = 2;
        if (ddpVar3.e(f2, this) != fcylVar) {
            ddp ddpVar22 = this.b;
            Float f3 = new Float(true != dksh.e(this.c) ? 0.0f : -180.0f);
            dia diaVarC2 = dea.c(300, 0, dev.a, 2);
            this.a = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dkrz(this.b, this.c, fcxyVar);
    }
}
