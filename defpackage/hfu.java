package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class hfu implements fdpm {
    final /* synthetic */ fdci a;
    final /* synthetic */ fdjx b;
    final /* synthetic */ fdat c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hfu(fdci fdciVar, fdjx fdjxVar, fdat fdatVar) {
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
        hft hftVar;
        if (fcxyVar instanceof hft) {
            hftVar = (hft) fcxyVar;
            int i = hftVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                hftVar.e = i - Integer.MIN_VALUE;
            } else {
                hftVar = new hft(this, fcxyVar);
            }
        }
        Object obj2 = hftVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = hftVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            fdlr fdlrVar = (fdlr) this.a.a;
            if (fdlrVar != null) {
                fdlrVar.t(new hfk());
                hftVar.a = obj;
                hftVar.b = fdlrVar;
                hftVar.e = 1;
                if (fdlrVar.o(hftVar) == fcylVar) {
                    return fcylVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = hftVar.b;
            obj = hftVar.a;
            fctl.b(obj2);
        }
        fdci fdciVar = this.a;
        fdjx fdjxVar = this.b;
        fdciVar.a = fdil.d(fdjxVar, null, fdjz.d, new hfs(this.c, obj, fdjxVar, null), 1);
        return fctx.a;
    }
}
