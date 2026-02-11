package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzvp {
    private final cpmc a;
    private final fcsu b;
    private final fdjx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        cdag.f(cdag.b, "cms_settings_data_storage_info_outdate_threshold_millis", 86400000L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzvp(cpmc cpmcVar, aurx aurxVar, cogw cogwVar, fcsu fcsuVar, fdjx fdjxVar) {
        cpmcVar.getClass();
        aurxVar.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.a = cpmcVar;
        this.b = fcsuVar;
        this.c = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, fcxy fcxyVar) {
        bzvn bzvnVar;
        if (fcxyVar instanceof bzvn) {
            bzvnVar = (bzvn) fcxyVar;
            int i2 = bzvnVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzvnVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bzvnVar = new bzvn(this, fcxyVar);
            }
        }
        Object objC = bzvnVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = bzvnVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            if (!((Boolean) ((cczi) cpyl.x.get()).e()).booleanValue()) {
                return true;
            }
            eiju eijuVarAh = this.a.ah(i);
            bzvnVar.c = 1;
            objC = fdxs.c(eijuVarAh, bzvnVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        eqoq eqoqVar = (eqoq) objC;
        boolean z = ((double) eqoqVar.b) / ((double) eqoqVar.c) <= ((Number) cpyl.B.e()).doubleValue();
        Boolean boolValueOf = Boolean.valueOf(z);
        boolValueOf.getClass();
        ((ains) this.b.b()).e("Bugle.Sqs.UserStorageInfoUtil.OutCome", true != z ? 3 : 2);
        return boolValueOf;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new bzvo(this, null));
    }
}
