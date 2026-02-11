package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdrs implements fdpl {
    final /* synthetic */ fdpl a;
    final /* synthetic */ int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdrs(fdpl fdplVar, int i) {
        this.a = fdplVar;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdrr fdrrVar;
        fdvn e;
        Object obj;
        if (fcxyVar instanceof fdrr) {
            fdrrVar = (fdrr) fcxyVar;
            int i = fdrrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdrrVar.b = i - Integer.MIN_VALUE;
            } else {
                fdrrVar = new fdrr(this, fcxyVar);
            }
        }
        Object obj2 = fdrrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdrrVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            Object obj3 = new Object();
            fdcg fdcgVar = new fdcg();
            try {
                fdpl fdplVar = this.a;
                fdru fdruVar = new fdru(fdcgVar, this.b, fdpmVar, obj3);
                fdrrVar.d = obj3;
                fdrrVar.b = 1;
                if (fdplVar.a(fdruVar, fdrrVar) == fcylVar) {
                    return fcylVar;
                }
            } catch (fdvn e2) {
                e = e2;
                obj = obj3;
                fdwu.a(e, obj);
                return fctx.a;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = fdrrVar.d;
            try {
                fctl.b(obj2);
            } catch (fdvn e3) {
                e = e3;
                fdwu.a(e, obj);
                return fctx.a;
            }
        }
        return fctx.a;
    }
}
