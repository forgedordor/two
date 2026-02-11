package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csjm {
    public final cmfo a;
    private final fcsu b;
    private final fcyh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csjm(fcsu fcsuVar, fcsu fcsuVar2, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcyhVar.getClass();
        this.b = fcsuVar2;
        this.c = fcyhVar;
        cmgk cmgkVar = (cmgk) fcsuVar.b();
        cmgg cmggVarC = cmgh.c();
        cmggVarC.d(cmfn.CROSS_COUNTRY_HIDING_SETTINGS);
        cmggVarC.f(csjo.a);
        this.a = cmgkVar.a(cmggVarC.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.c), new csji(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(boolean z, boolean z2, fcxy fcxyVar) throws Throwable {
        csjk csjkVar;
        if (fcxyVar instanceof csjk) {
            csjkVar = (csjk) fcxyVar;
            int i = csjkVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                csjkVar.e = i - Integer.MIN_VALUE;
            } else {
                csjkVar = new csjk(this, fcxyVar);
            }
        }
        Object obj = csjkVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = csjkVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            fcyh fcyhVarA = eicg.a(this.c);
            csjj csjjVar = new csjj(null, this, z);
            csjkVar.a = z;
            csjkVar.b = z2;
            csjkVar.e = 1;
            if (fdin.a(fcyhVarA, csjjVar, csjkVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = csjkVar.b;
            z = csjkVar.a;
            fctl.b(obj);
        }
        if (z2) {
            csjh csjhVar = (csjh) this.b.b();
            auvw.m(csjhVar.b, null, new csjg(csjhVar, z, null), 3);
        }
        return fctx.a;
    }
}
