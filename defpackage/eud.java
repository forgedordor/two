package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class eud implements dvj {
    public final etv a;
    private final dzo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eud(dzo dzoVar, etv etvVar) {
        this.b = dzoVar;
        this.a = etvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dvj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(dwy dwyVar, float f, fcxy fcxyVar) throws Throwable {
        euc eucVar;
        if (fcxyVar instanceof euc) {
            eucVar = (euc) fcxyVar;
            int i = eucVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eucVar.c = i - Integer.MIN_VALUE;
            } else {
                eucVar = new euc(this, fcxyVar);
            }
        }
        Object objB = eucVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eucVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            dzo dzoVar = this.b;
            fdap fdapVar = new fdap() { // from class: eub
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    float fFloatValue = ((Float) obj).floatValue();
                    etv etvVar = this.a.a;
                    etvVar.A(fdcu.b(etvVar.l() != 0 ? fFloatValue / etvVar.l() : 0.0f) + etvVar.j());
                    return fctx.a;
                }
            };
            eucVar.c = 1;
            objB = dzoVar.b(dwyVar, f, fdapVar, eucVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        float fFloatValue = ((Number) objB).floatValue();
        etv etvVar = this.a;
        if (etvVar.c() != 0.0f && Math.abs(etvVar.c()) < 0.001d) {
            int iJ = etvVar.j();
            if (etvVar.i()) {
                fdil.d(((etd) etvVar.n.a()).o, null, null, new ets(etvVar, null), 3);
            }
            etvVar.u(iJ, 0.0f, false);
        } else {
            new Float(etvVar.c());
        }
        return new Float(fFloatValue);
    }
}
