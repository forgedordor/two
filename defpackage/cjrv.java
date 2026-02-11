package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjrv {
    public static final egyj a = new egyb("phone_number_input_ui_sim_info_data_source_key");
    public final fdjx b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjrv(fdjx fdjxVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.b = fdjxVar;
        this.c = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) throws Throwable {
        cjrs cjrsVar;
        if (fcxyVar instanceof cjrs) {
            cjrsVar = (cjrs) fcxyVar;
            int i = cjrsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjrsVar.c = i - Integer.MIN_VALUE;
            } else {
                cjrsVar = new cjrs(this, fcxyVar);
            }
        }
        Object objW = cjrsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cjrsVar.c;
        if (i2 == 0) {
            fctl.b(objW);
            cmlb cmlbVar = (cmlb) this.c.b();
            dggp dggpVar = new dggp(str);
            cjrsVar.d = str;
            cjrsVar.c = 1;
            objW = cmlbVar.w(dggpVar);
            if (objW == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = cjrsVar.d;
            fctl.b(objW);
        }
        cmmh cmmhVar = (cmmh) objW;
        cmmb cmmbVarA = ((cmlb) this.c.b()).a();
        if (cmmhVar == null) {
            return null;
        }
        int i3 = cmmhVar.e;
        String str2 = cmmhVar.u;
        str2.getClass();
        return new cjrr(i3, str2, fdbq.f(cmmbVarA.c, str), fdbq.f(cmmbVarA.d, str));
    }
}
