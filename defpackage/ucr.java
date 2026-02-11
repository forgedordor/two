package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ucr implements uck {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/bnroptout/BnrOptOutSyncletTask");
    public final cpmi b;
    public final fcsu c;
    private final fcsu d;
    private final fdjx e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ucr(cpmi cpmiVar, fcsu fcsuVar, efwo efwoVar, fcsu fcsuVar2, fdjx fdjxVar) {
        cpmiVar.getClass();
        fcsuVar.getClass();
        efwoVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        this.b = cpmiVar;
        this.d = fcsuVar;
        this.c = fcsuVar2;
        this.e = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.uck
    public final /* synthetic */ int a() {
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.uck
    public final eiju b() {
        return auvw.c(this.e, fcyi.a, fdjz.a, new ucp(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.uck
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        ucq ucqVar;
        if (fcxyVar instanceof ucq) {
            ucqVar = (ucq) fcxyVar;
            int i = ucqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ucqVar.c = i - Integer.MIN_VALUE;
            } else {
                ucqVar = new ucq(this, fcxyVar);
            }
        }
        Object objC = ucqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ucqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (!((Boolean) ((cczi) cpyl.Y.get()).e()).booleanValue()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleCms");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/bnroptout/BnrOptOutSyncletTask", "shouldRun", 59, "BnrOptOutSyncletTask.kt")).q("Skipping BnrOptOutSyncletTask run because the synclet flag is off.");
                return false;
            }
            if (cpyl.a()) {
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleCms");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/bnroptout/BnrOptOutSyncletTask", "shouldRun", 65, "BnrOptOutSyncletTask.kt")).q("Skipping BnrOptOutSyncletTask run because the backup and restore flag is enabled.");
                return false;
            }
            eiju eijuVarA = ((aurx) this.d.b()).m.a();
            ucqVar.c = 1;
            objC = fdxs.c(eijuVarA, ucqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        if (((Boolean) objC).booleanValue()) {
            return true;
        }
        ekrw ekrwVarH3 = a.h();
        ekrwVarH3.X(eksq.a, "BugleCms");
        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/bnroptout/BnrOptOutSyncletTask", "shouldRun", 71, "BnrOptOutSyncletTask.kt")).q("Skipping BnrOptOutSyncletTask run because the user has not fully enabled backup and restore.");
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.uck
    public final String d() {
        return "BnrOptOutSyncletTask";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.uck
    public final int e() {
        return 11;
    }
}
