package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdpi implements fdpm {
    final /* synthetic */ fdpj a;
    final /* synthetic */ fdci b;
    final /* synthetic */ fdpm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdpi(fdpj fdpjVar, fdci fdciVar, fdpm fdpmVar) {
        this.a = fdpjVar;
        this.b = fdciVar;
        this.c = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdph fdphVar;
        if (fcxyVar instanceof fdph) {
            fdphVar = (fdph) fcxyVar;
            int i = fdphVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdphVar.c = i - Integer.MIN_VALUE;
            } else {
                fdphVar = new fdph(this, fcxyVar);
            }
        }
        Object obj2 = fdphVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdphVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpj fdpjVar = this.a;
            Object objInvoke = fdpjVar.a.invoke(obj);
            fdci fdciVar = this.b;
            Object obj3 = fdciVar.a;
            if (obj3 == fdwz.a || !((Boolean) fdpjVar.b.a(obj3, objInvoke)).booleanValue()) {
                fdciVar.a = objInvoke;
                fdpm fdpmVar = this.c;
                fdphVar.c = 1;
                if (fdpmVar.fO(obj, fdphVar) == fcylVar) {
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
