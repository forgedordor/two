package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqem implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqem(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dqel dqelVar;
        if (fcxyVar instanceof dqel) {
            dqelVar = (dqel) fcxyVar;
            int i = dqelVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqelVar.b = i - Integer.MIN_VALUE;
            } else {
                dqelVar = new dqel(this, fcxyVar);
            }
        }
        Object obj2 = dqelVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dqelVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dqdp dqdpVar = (dqdp) obj;
            dqdo dqdoVar = dqdpVar instanceof dqdo ? (dqdo) dqdpVar : null;
            dojp dojpVar = dqdoVar != null ? dqdoVar.a : null;
            dqelVar.b = 1;
            if (fdpmVar.fO(dojpVar, dqelVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
