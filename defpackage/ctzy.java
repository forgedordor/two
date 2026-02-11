package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctzy implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctzy(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctzx ctzxVar;
        if (fcxyVar instanceof ctzx) {
            ctzxVar = (ctzx) fcxyVar;
            int i = ctzxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctzxVar.b = i - Integer.MIN_VALUE;
            } else {
                ctzxVar = new ctzx(this, fcxyVar);
            }
        }
        Object obj2 = ctzxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctzxVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                ctzxVar.b = 1;
                if (fdpmVar.fO(obj, ctzxVar) == fcylVar) {
                    return fcylVar;
                }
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
