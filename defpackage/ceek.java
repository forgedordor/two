package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class ceek extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ cfdv d;
    final /* synthetic */ ceel e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ceek(cfdv cfdvVar, ceel ceelVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = cfdvVar;
        this.e = ceelVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ceek) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0071, code lost:
    
        if (r8 == r0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005f A[PHI: r8
      0x005f: PHI (r8v10 java.lang.Object) = (r8v6 java.lang.Object), (r8v0 java.lang.Object) binds: [B:13:0x005d, B:6:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            cfdv cfdvVar = this.d;
            ceel ceelVar = this.e;
            evsn evsnVarBuild = ceelVar.c.a(ceelVar.b).build();
            evsnVarBuild.getClass();
            eiju eijuVarM = cfdvVar.c((ezpp) evsnVarBuild);
            this.a = cfdvVar;
            obj2 = ceelVar.d;
            this.b = obj2;
            this.c = 1;
            Object objC = fdxs.c(eijuVarM, this);
            if (objC != fcylVar) {
                obj3 = cfdvVar;
                obj = objC;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (i == 2) {
                cfdv cfdvVar2 = this.d;
                eziw eziwVar = (eziw) obj;
                eziwVar.getClass();
                eiju eijuVarO = cfdvVar2.e(eziwVar);
                this.c = 3;
                obj = fdxs.c(eijuVarO, this);
            }
            ekrw ekrwVarE = ceel.a.e();
            ekrwVarE.X(eksq.a, "BugleNetwork");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/net/GaiaDeviceInfoProviderV2$getRegisteredGaiaDeviceInfo$1", "invokeSuspend", 72, "GaiaDeviceInfoProviderV2.kt")).t("Received registered Gaia device information for app: %s", this.e.b);
            evtg evtgVar = ((eziw) obj).c;
            evtgVar.getClass();
            return evtgVar;
        }
        obj2 = this.b;
        obj3 = this.a;
        fctl.b(obj);
        obj.getClass();
        eiju eijuVarN = ((cfdv) obj3).d((cezv) obj2, (eziu) obj);
        this.a = null;
        this.b = null;
        this.c = 2;
        obj = fdxs.c(eijuVarN, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ceek(this.d, this.e, fcxyVar);
    }
}
