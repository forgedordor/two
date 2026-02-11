package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class adhb implements dose {
    public final adhu a;
    public final fcyh b;
    private final addt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adhb(addt addtVar, adhu adhuVar, fcyh fcyhVar) {
        addtVar.getClass();
        adhuVar.getClass();
        fcyhVar.getClass();
        this.c = addtVar;
        this.a = adhuVar;
        this.b = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(dorb dorbVar, adik adikVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.b), new adgw(null, dorbVar, this, adikVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r8 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (((java.lang.Boolean) r8).booleanValue() != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0073, code lost:
    
        if (r8 != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0080, code lost:
    
        if (r7 != 2) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        return defpackage.dosh.b;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dose
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dorb dorbVar, fcxy fcxyVar) throws Throwable {
        adha adhaVar;
        if (fcxyVar instanceof adha) {
            adhaVar = (adha) fcxyVar;
            int i = adhaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                adhaVar.c = i - Integer.MIN_VALUE;
            } else {
                adhaVar = new adha(this, fcxyVar);
            }
        }
        Object objC = adhaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = adhaVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cczv cczvVar = cgwx.a;
            if (((Boolean) cgwx.h.e()).booleanValue()) {
                fcyh fcyhVarA = eicg.a(this.b);
                adgz adgzVar = new adgz(null, dorbVar, this);
                adhaVar.d = null;
                adhaVar.c = 2;
                objC = fdin.a(fcyhVarA, adgzVar, adhaVar);
            } else {
                addt addtVar = this.c;
                adhaVar.d = dorbVar;
                adhaVar.c = 1;
                objC = addtVar.c(adhaVar);
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            adik adikVar = (adik) objC;
            if (adikVar != null) {
                int iOrdinal = adikVar.ordinal();
                if (iOrdinal == 1) {
                    return dosh.a;
                }
            }
            return null;
        }
        dorbVar = adhaVar.d;
        fctl.b(objC);
    }
}
