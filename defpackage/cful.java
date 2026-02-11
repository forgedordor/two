package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cful implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cful(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cfuk cfukVar;
        if (fcxyVar instanceof cfuk) {
            cfukVar = (cfuk) fcxyVar;
            int i = cfukVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfukVar.b = i - Integer.MIN_VALUE;
            } else {
                cfukVar = new cfuk(this, fcxyVar);
            }
        }
        Object obj2 = cfukVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfukVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean boolValueOf = Boolean.valueOf(((Number) obj).intValue() > 0);
            cfukVar.b = 1;
            if (fdpmVar.fO(boolValueOf, cfukVar) == fcylVar) {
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
