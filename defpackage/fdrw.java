package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdrw implements fdpl {
    final /* synthetic */ fdpl a;
    final /* synthetic */ fdat b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdrw(fdpl fdplVar, fdat fdatVar) {
        this.a = fdplVar;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdrv fdrvVar;
        fdvn e;
        fdry fdryVar;
        if (fcxyVar instanceof fdrv) {
            fdrvVar = (fdrv) fcxyVar;
            int i = fdrvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdrvVar.b = i - Integer.MIN_VALUE;
            } else {
                fdrvVar = new fdrv(this, fcxyVar);
            }
        }
        Object obj = fdrvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdrvVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdpl fdplVar = this.a;
            fdry fdryVar2 = new fdry(this.b, fdpmVar);
            try {
                fdrvVar.d = fdryVar2;
                fdrvVar.b = 1;
                if (fdplVar.a(fdryVar2, fdrvVar) == fcylVar) {
                    return fcylVar;
                }
            } catch (fdvn e2) {
                e = e2;
                fdryVar = fdryVar2;
                fdwu.a(e, fdryVar);
                fdlw.f(fdrvVar.u());
                return fctx.a;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdryVar = fdrvVar.d;
            try {
                fctl.b(obj);
            } catch (fdvn e3) {
                e = e3;
                fdwu.a(e, fdryVar);
                fdlw.f(fdrvVar.u());
                return fctx.a;
            }
        }
        return fctx.a;
    }
}
