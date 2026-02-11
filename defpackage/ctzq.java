package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctzq implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctzq(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctzp ctzpVar;
        if (fcxyVar instanceof ctzp) {
            ctzpVar = (ctzp) fcxyVar;
            int i = ctzpVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctzpVar.b = i - Integer.MIN_VALUE;
            } else {
                ctzpVar = new ctzp(this, fcxyVar);
            }
        }
        Object obj2 = ctzpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctzpVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                ctzpVar.b = 1;
                if (fdpmVar.fO(obj, ctzpVar) == fcylVar) {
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
