package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chqg implements chpz {
    public final fcyh a;
    public final fcsu b;
    public final fdap c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chqg(fcyh fcyhVar, fcsu fcsuVar) {
        fcyhVar.getClass();
        fcsuVar.getClass();
        this.a = fcyhVar;
        this.b = fcsuVar;
        this.c = new elge(new chqf(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) {
        chqe chqeVar;
        if (fcxyVar instanceof chqe) {
            chqeVar = (chqe) fcxyVar;
            int i = chqeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chqeVar.c = i - Integer.MIN_VALUE;
            } else {
                chqeVar = new chqe(this, fcxyVar);
            }
        }
        Object objA = chqeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chqeVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.a);
            chqd chqdVar = new chqd(null);
            chqeVar.c = 1;
            objA = fdin.a(fcyhVarA, chqdVar, chqeVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }
}
