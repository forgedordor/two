package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cihj implements ccyz {
    public final fcsu a;
    private final fdjx b;
    private final fcsu c;
    private final fcsu d;
    private final lkb e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cihj(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, lkb lkbVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        lkbVar.getClass();
        this.b = fdjxVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.a = fcsuVar3;
        this.e = lkbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccyz
    public final void a() {
        if (((Boolean) this.c.b()).booleanValue()) {
            auvw.m(this.b, null, new cihi(this, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) {
        cihh cihhVar;
        if (fcxyVar instanceof cihh) {
            cihhVar = (cihh) fcxyVar;
            int i = cihhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cihhVar.c = i - Integer.MIN_VALUE;
            } else {
                cihhVar = new cihh(this, fcxyVar);
            }
        }
        Object objC = cihhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cihhVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fdpl fdplVarB = this.e.b();
            cihhVar.c = 1;
            objC = fdtc.c(fdplVarB, cihhVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return Boolean.valueOf(!fdbq.f(((cihw) objC) != null ? Boolean.valueOf(r5.c) : null, this.d.b()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccyz
    public final boolean gd() {
        return true;
    }
}
