package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class ckax extends fcyz implements fdat {
    int a;
    final /* synthetic */ ckbk b;
    final /* synthetic */ dggn c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckax(ckbk ckbkVar, dggn dggnVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ckbkVar;
        this.c = dggnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ckax) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        if (r7 != r0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ckbk ckbkVar = this.b;
            dggn dggnVar = this.c;
            this.a = 1;
            obj = ckbkVar.s(dggnVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            this.b.l();
            return null;
        }
        ckbk ckbkVar2 = this.b;
        dggn dggnVar2 = this.c;
        evvp evvpVarC = evxc.c(((cogw) ckbkVar2.j.b()).f().toEpochMilli());
        evvpVarC.getClass();
        this.a = 3;
        objA = fdin.a(eicg.a(ckbkVar2.d), new ckbb(null, ckbkVar2, dggnVar2, evvpVarC), this);
        if (objA != fcylVar) {
            objA = fctx.a;
        }
        int iIntValue = ((Number) obj).intValue();
        ckbk ckbkVar3 = this.b;
        this.a = 2;
        Object objA2 = fdin.a(eicg.a(ckbkVar3.d), new ckaz(null, ckbkVar3, this.c, iIntValue + 1), this);
        if (objA2 != fcylVar) {
            objA2 = fctx.a;
        }
        if (objA2 != fcylVar) {
            ckbk ckbkVar22 = this.b;
            dggn dggnVar22 = this.c;
            evvp evvpVarC2 = evxc.c(((cogw) ckbkVar22.j.b()).f().toEpochMilli());
            evvpVarC2.getClass();
            this.a = 3;
            objA = fdin.a(eicg.a(ckbkVar22.d), new ckbb(null, ckbkVar22, dggnVar22, evvpVarC2), this);
            if (objA != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ckax(this.b, this.c, fcxyVar);
    }
}
