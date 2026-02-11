package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqes implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqes(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dqer dqerVar;
        if (fcxyVar instanceof dqer) {
            dqerVar = (dqer) fcxyVar;
            int i = dqerVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqerVar.b = i - Integer.MIN_VALUE;
            } else {
                dqerVar = new dqer(this, fcxyVar);
            }
        }
        Object obj2 = dqerVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dqerVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dqdp dqdpVar = (dqdp) obj;
            dqdl dqdlVar = dqdpVar instanceof dqdl ? (dqdl) dqdpVar : null;
            Integer num = dqdlVar != null ? new Integer(dqdlVar.a) : null;
            dqerVar.b = 1;
            if (fdpmVar.fO(num, dqerVar) == fcylVar) {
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
