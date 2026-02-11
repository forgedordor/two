package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdve implements dnuy {
    public final fcsu a;
    public final ekrg b;
    private final fdjx c;
    private final ccyf d;
    private final dnvi e;
    private final fdkf f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdve(fcsu fcsuVar, fdjx fdjxVar, ccyf ccyfVar, dnvi dnviVar) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        dnviVar.getClass();
        this.a = fcsuVar;
        this.c = fdjxVar;
        this.d = ccyfVar;
        this.e = dnviVar;
        this.b = ekrg.c("com/google/android/apps/messaging/shared/mdd/geller/EmotifyControllerImpl");
        this.f = fdin.b(fdjxVar, eicg.a(fcyi.a), fdjz.b, new cdvd(null, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnuy
    public final Object a(fcxy fcxyVar) {
        return this.f.c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (r6 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dnuy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cdvc cdvcVar;
        if (fcxyVar instanceof cdvc) {
            cdvcVar = (cdvc) fcxyVar;
            int i = cdvcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdvcVar.c = i - Integer.MIN_VALUE;
            } else {
                cdvcVar = new cdvc(this, fcxyVar);
            }
        }
        Object objA = cdvcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cdvcVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objA);
            ccyf ccyfVar = this.d;
            cdvcVar.c = 1;
            objA = ccyfVar.a(cdvcVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            if (((Number) objA).intValue() != 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        fctl.b(objA);
        if (((Boolean) objA).booleanValue()) {
            dnvi dnviVar = this.e;
            cdvcVar.c = 2;
            objA = dnviVar.a(cdvcVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnuy
    public final void c() {
        ccyf ccyfVar = this.d;
        if (ccyfVar.d.b()) {
            return;
        }
        auvw.k(ccyfVar.b, null, null, new ccye(ccyfVar, null), 3);
    }
}
