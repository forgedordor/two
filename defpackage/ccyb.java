package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccyb implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccyb(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ccya ccyaVar;
        if (fcxyVar instanceof ccya) {
            ccyaVar = (ccya) fcxyVar;
            int i = ccyaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccyaVar.b = i - Integer.MIN_VALUE;
            } else {
                ccyaVar = new ccya(this, fcxyVar);
            }
        }
        Object obj2 = ccyaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccyaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((ccxy) obj).c);
            ccyaVar.b = 1;
            if (fdpmVar.fO(boolValueOf, ccyaVar) == fcylVar) {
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
