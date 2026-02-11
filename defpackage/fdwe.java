package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdwe implements fdpm {
    final /* synthetic */ fdci a;
    final /* synthetic */ fdjx b;
    final /* synthetic */ fdwg c;
    final /* synthetic */ fdpm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdwe(fdci fdciVar, fdjx fdjxVar, fdwg fdwgVar, fdpm fdpmVar) {
        this.a = fdciVar;
        this.b = fdjxVar;
        this.c = fdwgVar;
        this.d = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        fdwd fdwdVar;
        if (fcxyVar instanceof fdwd) {
            fdwdVar = (fdwd) fcxyVar;
            int i = fdwdVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdwdVar.e = i - Integer.MIN_VALUE;
            } else {
                fdwdVar = new fdwd(this, fcxyVar);
            }
        }
        Object obj2 = fdwdVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = fdwdVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            fdlr fdlrVar = (fdlr) this.a.a;
            if (fdlrVar != null) {
                fdlrVar.t(new fdwj());
                fdwdVar.a = obj;
                fdwdVar.b = fdlrVar;
                fdwdVar.e = 1;
                if (fdlrVar.o(fdwdVar) == fcylVar) {
                    return fcylVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = fdwdVar.b;
            obj = fdwdVar.a;
            fctl.b(obj2);
        }
        this.a.a = fdil.d(this.b, null, fdjz.d, new fdwc(this.c, this.d, obj, null), 1);
        return fctx.a;
    }
}
