package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final /* synthetic */ class asxw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(asxy asxyVar, Iterable iterable, fcxy fcxyVar) throws Throwable {
        asxx asxxVar;
        if (fcxyVar instanceof asxx) {
            asxxVar = (asxx) fcxyVar;
            int i = asxxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                asxxVar.c = i - Integer.MIN_VALUE;
            } else {
                asxxVar = new asxx(asxyVar, fcxyVar);
            }
        }
        Object objC = asxxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = asxxVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = asxyVar.a(iterable);
            asxxVar.c = 1;
            objC = fdxs.c(eijuVarA, asxxVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
