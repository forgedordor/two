package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crgq {
    public final fcyh a;
    public ejlu b;
    private final fdap c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crgq(eosc eoscVar, fcyh fcyhVar, fcsu fcsuVar) {
        eoscVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        this.a = fcyhVar;
        this.c = new elge(new crgp(this, fcsuVar, eoscVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        crgn crgnVar;
        if (fcxyVar instanceof crgn) {
            crgnVar = (crgn) fcxyVar;
            int i = crgnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crgnVar.c = i - Integer.MIN_VALUE;
            } else {
                crgnVar = new crgn(this, fcxyVar);
            }
        }
        Object objInvoke = crgnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = crgnVar.c;
        if (i2 == 0) {
            fctl.b(objInvoke);
            fdap fdapVar = this.c;
            crgnVar.c = 1;
            objInvoke = fdapVar.invoke(crgnVar);
            if (objInvoke == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objInvoke);
        }
        objInvoke.getClass();
        return objInvoke;
    }
}
