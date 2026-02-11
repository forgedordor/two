package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zpy {
    public final fcsu a;
    public final ascy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zpy(fcsu fcsuVar, fdjx fdjxVar, fcsu fcsuVar2, ascy ascyVar) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        fcsuVar2.getClass();
        this.a = fcsuVar2;
        this.b = ascyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(zph zphVar, fcxy fcxyVar) throws Throwable {
        zpx zpxVar;
        String str;
        Object objB;
        if (fcxyVar instanceof zpx) {
            zpxVar = (zpx) fcxyVar;
            int i = zpxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zpxVar.c = i - Integer.MIN_VALUE;
            } else {
                zpxVar = new zpx(this, fcxyVar);
            }
        }
        Object obj = zpxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zpxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            str = zphVar.c;
            zpe zpeVar = (zpe) this.a.b();
            zpxVar.d = zphVar;
            zpxVar.e = str;
            zpxVar.c = 1;
            objB = zpeVar.b(str, zpxVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = zpxVar.e;
            zph zphVar2 = zpxVar.d;
            fctl.b(obj);
            str = str2;
            zphVar = zphVar2;
            objB = obj;
        }
        evxw evxwVar = (evxw) objB;
        return evxwVar == null ? new zpa(null) : new zpa(zphVar.b, zphVar.a, evxwVar, str);
    }
}
