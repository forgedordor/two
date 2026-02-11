package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cezp implements cezt {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/executor/PhoneRegistrationRpcExecutor");
    private final cejj b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cezp(cejj cejjVar) {
        cejjVar.getClass();
        this.b = cejjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b2, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c6, code lost:
    
        if (r11 != r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cezt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cfrh cfrhVar, boolean z, fcxy fcxyVar) throws Throwable {
        cezo cezoVar;
        if (fcxyVar instanceof cezo) {
            cezoVar = (cezo) fcxyVar;
            int i = cezoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cezoVar.d = i - Integer.MIN_VALUE;
            } else {
                cezoVar = new cezo(this, fcxyVar);
            }
        }
        Object objC = cezoVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cezoVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            cejj cejjVar = this.b;
            cfre cfreVar = (cfre) cfrhVar;
            cfrg cfrgVar = cfreVar.a;
            int iOrdinal = cfrgVar.ordinal();
            if (iOrdinal != 2) {
                if (iOrdinal != 4) {
                    throw new UnsupportedOperationException("Unsupported registration type ".concat(String.valueOf(String.valueOf(cfrgVar))));
                }
                throw null;
            }
            eiju eijuVarB = cejjVar.b(cfreVar.b);
            eijuVarB.getClass();
            cezoVar.a = z;
            cezoVar.d = 1;
            objC = fdxs.c(eijuVarB, cezoVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(objC);
                objC.getClass();
                return objC;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            return objC;
        }
        z = cezoVar.a;
        fctl.b(objC);
        cejg cejgVar = (cejg) objC;
        if (z) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleNetwork");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/net/executor/PhoneRegistrationRpcExecutor", "getAuthToken", 28, "PhoneRegistrationRpcExecutor.kt")).q("Get authtoken for phone registration with forced refresh to execute RPC.");
            eiju eijuVarM = cejgVar.m(cedo.FORCE_REFRESH);
            eijuVarM.getClass();
            cezoVar.d = 2;
            objC = fdxs.c(eijuVarM, cezoVar);
        } else {
            eiju eijuVarL = cejgVar.l();
            eijuVarL.getClass();
            cezoVar.d = 3;
            objC = fdxs.c(eijuVarL, cezoVar);
        }
        return fcylVar;
    }
}
