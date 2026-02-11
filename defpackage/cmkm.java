package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmkm extends cayv {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/simstatetracker/SimStateUpdateHandler");
    public final fcsu b;
    private final fdjx c;
    private final fcsu d;
    private final long e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmkm(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, long j) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.c = fdjxVar;
        this.b = fcsuVar;
        this.d = fcsuVar2;
        this.e = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.b(caze.WORKMANAGER_ONLY);
        caxzVarL.c((int) this.e);
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("SimStateUpdateHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = cmko.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final String f() {
        return "sim_state_update_queue";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        cmko cmkoVar = (cmko) evuhVar;
        cmkoVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new cmkl(this, cmkoVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(eoaz eoazVar, fcxy fcxyVar) {
        cmkk cmkkVar;
        if (fcxyVar instanceof cmkk) {
            cmkkVar = (cmkk) fcxyVar;
            int i = cmkkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmkkVar.c = i - Integer.MIN_VALUE;
            } else {
                cmkkVar = new cmkk(this, fcxyVar);
            }
        }
        Object objA = cmkkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmkkVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ((ekrd) a.h().h("com/google/android/apps/messaging/shared/simstatetracker/SimStateUpdateHandler", "handleUpdatePhoneSimsState", 114, "SimStateUpdateHandler.kt")).q("Handling update phone SIM state.");
            cmjl cmjlVar = (cmjl) this.b.b();
            cmkkVar.c = 1;
            objA = cmjlVar.a(eoazVar, cmkkVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        l(cmky.WORK_TYPE_UPDATE_PHONE_SIMS_STATE);
        return cbcw.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(cmky cmkyVar) {
        cmlp cmlpVar = (cmlp) this.d.b();
        cmkyVar.getClass();
        ((ains) cmlpVar.a.b()).e("Bugle.Dsdr.SimStateUpdateHandler", cmkyVar.ordinal());
    }
}
