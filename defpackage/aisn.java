package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aisn {
    public final fdjx a;
    public final dejx b;
    private final fcyh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aisn(fdjx fdjxVar, fcyh fcyhVar, dejx dejxVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        dejxVar.getClass();
        this.a = fdjxVar;
        this.c = fcyhVar;
        this.b = dejxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a() {
        return auvw.c(this.a, fcyi.a, fdjz.a, new aism(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        aisl aislVar;
        if (fcxyVar instanceof aisl) {
            aislVar = (aisl) fcxyVar;
            int i = aislVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aislVar.c = i - Integer.MIN_VALUE;
            } else {
                aislVar = new aisl(this, fcxyVar);
            }
        }
        Object obj = aislVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aislVar.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return obj;
            }
            fctl.b(obj);
            fcyh fcyhVarA = eicg.a(this.c);
            aisk aiskVar = new aisk(null, this);
            aislVar.c = 1;
            Object objA = fdin.a(fcyhVarA, aiskVar, aislVar);
            return objA == fcylVar ? fcylVar : objA;
        } catch (Exception unused) {
            return false;
        }
    }
}
