package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctre extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ctrg c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctre(ctrg ctrgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ctrgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctre) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0078, code lost:
    
        if (r8.fO(r1, r7) != r0) goto L23;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        Object obj2;
        fdpm fdpmVar2;
        ekgb ekgbVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.d;
            if (!((Boolean) ctif.j.e()).booleanValue()) {
                ctrg ctrgVar = this.c;
                dzub dzubVarD = ctrgVar.c.d();
                try {
                    eiju eijuVarE = ctrgVar.b.e();
                    eijuVarE.getClass();
                    this.d = fdpmVar;
                    this.a = dzubVarD;
                    this.b = 1;
                    Object objC = fdxs.c(eijuVarE, this);
                    if (objC != fcylVar) {
                        fdpmVar2 = fdpmVar;
                        obj = objC;
                        obj2 = dzubVarD;
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    th = th;
                    obj2 = dzubVarD;
                    this.c.c.f((dzub) obj2, cqjd.g, null, dzua.SUCCESS);
                    throw th;
                }
            }
            int i2 = ekgb.d;
            ekgbVar = ekoe.a;
            ekgbVar.getClass();
            this.d = ekgbVar;
            this.a = null;
            this.b = 2;
        } else {
            if (i != 1) {
                fctl.b(obj);
                return fctx.a;
            }
            obj2 = this.a;
            fdpmVar2 = (fdpm) this.d;
            try {
                fctl.b(obj);
            } catch (Throwable th2) {
                th = th2;
                this.c.c.f((dzub) obj2, cqjd.g, null, dzua.SUCCESS);
                throw th;
            }
        }
        ekgb ekgbVar2 = (ekgb) obj;
        this.c.c.f((dzub) obj2, cqjd.g, null, dzua.SUCCESS);
        ekgbVar = ekgbVar2;
        fdpmVar = fdpmVar2;
        ekgbVar.getClass();
        this.d = ekgbVar;
        this.a = null;
        this.b = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ctre ctreVar = new ctre(this.c, fcxyVar);
        ctreVar.d = obj;
        return ctreVar;
    }
}
