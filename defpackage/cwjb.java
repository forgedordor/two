package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwjb implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwjb(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cwja cwjaVar;
        fdpm fdpmVar;
        eyyv eyyvVar;
        if (fcxyVar instanceof cwja) {
            cwjaVar = (cwja) fcxyVar;
            int i = cwjaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cwjaVar.b = i - Integer.MIN_VALUE;
            } else {
                cwjaVar = new cwja(this, fcxyVar);
            }
        }
        Object obj2 = cwjaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cwjaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpmVar = this.a;
            ((Boolean) obj).booleanValue();
            eyyvVar = null;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return fctx.a;
            }
            Object obj3 = cwjaVar.c;
            fctl.b(obj2);
            eyyvVar = (eyyv) obj2;
            fdpmVar = null;
        }
        cwjaVar.c = null;
        cwjaVar.b = 2;
        if (fdpmVar.fO(eyyvVar, cwjaVar) == fcylVar) {
            return fcylVar;
        }
        return fctx.a;
    }
}
