package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afgr implements afgn {
    private final fcsu a;
    private final fcsu b;
    private final fdjx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afgr(fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar, cogw cogwVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        cogwVar.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afgn
    public final eiju a(efwo efwoVar) {
        return auvw.c(this.c, fcyi.a, fdjz.a, new afgp(this, efwoVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(efwo efwoVar, fcxy fcxyVar) throws Throwable {
        afgo afgoVar;
        if (fcxyVar instanceof afgo) {
            afgoVar = (afgo) fcxyVar;
            int i = afgoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                afgoVar.c = i - Integer.MIN_VALUE;
            } else {
                afgoVar = new afgo(this, fcxyVar);
            }
        }
        Object objC = afgoVar.a;
        Object obj = fcyl.a;
        int i2 = afgoVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            if (efwoVar != null) {
                afgoVar.c = 1;
                objC = c(efwoVar, afgoVar);
                if (objC == obj) {
                    return obj;
                }
            }
            if (((crqx) this.b.b()).e()) {
                z = true;
            }
            return Boolean.valueOf(((crqx) this.b.b()).i(z));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            if (((crqx) this.b.b()).e()) {
            }
        }
        return Boolean.valueOf(((crqx) this.b.b()).i(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(efwo efwoVar, fcxy fcxyVar) throws Throwable {
        afgq afgqVar;
        if (fcxyVar instanceof afgq) {
            afgqVar = (afgq) fcxyVar;
            int i = afgqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                afgqVar.c = i - Integer.MIN_VALUE;
            } else {
                afgqVar = new afgq(this, fcxyVar);
            }
        }
        Object objC = afgqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afgqVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = ((abzv) this.a.b()).a(efwoVar, etfx.a.a);
            afgqVar.c = 1;
            objC = fdxs.c(eijuVarA, afgqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        abzu abzuVar = (abzu) objC;
        if (abzuVar != abzu.YES && abzuVar != abzu.SKIPPED_PSEUDONYMOUS_ACCOUNT) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
