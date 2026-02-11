package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dath {
    private final cmfo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dath(fdjx fdjxVar, dhkw dhkwVar, cmfo cmfoVar, egbf egbfVar, egyt egytVar) {
        fdjxVar.getClass();
        dhkwVar.getClass();
        egbfVar.getClass();
        egytVar.getClass();
        this.a = cmfoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        datg datgVar;
        if (fcxyVar instanceof datg) {
            datgVar = (datg) fcxyVar;
            int i = datgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                datgVar.c = i - Integer.MIN_VALUE;
            } else {
                datgVar = new datg(this, fcxyVar);
            }
        }
        Object objC = datgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = datgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cmfo cmfoVar = this.a;
            datgVar.c = 1;
            objC = cmfoVar.c(datgVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return Boolean.valueOf(((datf) objC).b > 0);
    }
}
