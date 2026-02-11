package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdrf implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ fdci b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdrf(fdpm fdpmVar, fdci fdciVar) {
        this.a = fdpmVar;
        this.b = fdciVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdre fdreVar;
        if (fcxyVar instanceof fdre) {
            fdreVar = (fdre) fcxyVar;
            int i = fdreVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdreVar.c = i - Integer.MIN_VALUE;
            } else {
                fdreVar = new fdre(this, fcxyVar);
            }
        }
        Object obj2 = fdreVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdreVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj2);
                fdpm fdpmVar = this.a;
                fdreVar.c = 1;
                if (fdpmVar.fO(obj, fdreVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
            }
            return fctx.a;
        } catch (Throwable th) {
            this.b.a = th;
            throw th;
        }
    }
}
