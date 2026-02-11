package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afqu implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afqu(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afqt afqtVar;
        if (fcxyVar instanceof afqt) {
            afqtVar = (afqt) fcxyVar;
            int i = afqtVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afqtVar.b = i - Integer.MIN_VALUE;
            } else {
                afqtVar = new afqt(this, fcxyVar);
            }
        }
        Object obj2 = afqtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afqtVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            String str = ((vvw) obj).a;
            afqtVar.b = 1;
            if (fdpmVar.fO(str, afqtVar) == fcylVar) {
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
