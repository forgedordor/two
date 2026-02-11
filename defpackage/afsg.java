package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afsg implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afsg(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afsf afsfVar;
        if (fcxyVar instanceof afsf) {
            afsfVar = (afsf) fcxyVar;
            int i = afsfVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afsfVar.b = i - Integer.MIN_VALUE;
            } else {
                afsfVar = new afsf(this, fcxyVar);
            }
        }
        Object obj2 = afsfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afsfVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (((Boolean) obj).booleanValue()) {
                afsfVar.b = 1;
                if (fdpmVar.fO(obj, afsfVar) == fcylVar) {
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
