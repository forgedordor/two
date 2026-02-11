package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class drm implements fdpm {
    final /* synthetic */ fdci a;
    final /* synthetic */ fdjx b;
    final /* synthetic */ fdat c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drm(fdci fdciVar, fdjx fdjxVar, fdat fdatVar) {
        this.a = fdciVar;
        this.b = fdjxVar;
        this.c = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        drl drlVar;
        if (fcxyVar instanceof drl) {
            drlVar = (drl) fcxyVar;
            int i = drlVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                drlVar.e = i - Integer.MIN_VALUE;
            } else {
                drlVar = new drl(this, fcxyVar);
            }
        }
        Object obj2 = drlVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = drlVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            fdlr fdlrVar = (fdlr) this.a.a;
            if (fdlrVar != null) {
                fdlrVar.t(new dra());
                drlVar.a = obj;
                drlVar.b = fdlrVar;
                drlVar.e = 1;
                if (fdlrVar.o(drlVar) == fcylVar) {
                    return fcylVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = drlVar.b;
            obj = drlVar.a;
            fctl.b(obj2);
        }
        fdci fdciVar = this.a;
        fdjx fdjxVar = this.b;
        fdciVar.a = fdil.d(fdjxVar, null, fdjz.d, new drk(this.c, obj, fdjxVar, null), 1);
        return fctx.a;
    }
}
