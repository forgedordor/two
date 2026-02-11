package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqev implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqev(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dqeu dqeuVar;
        if (fcxyVar instanceof dqeu) {
            dqeuVar = (dqeu) fcxyVar;
            int i = dqeuVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqeuVar.b = i - Integer.MIN_VALUE;
            } else {
                dqeuVar = new dqeu(this, fcxyVar);
            }
        }
        Object obj2 = dqeuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dqeuVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dqgo dqgoVarE = dqex.e((dqdp) obj);
            dqeuVar.b = 1;
            if (fdpmVar.fO(dqgoVarE, dqeuVar) == fcylVar) {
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
