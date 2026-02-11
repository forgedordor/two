package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ucs extends fcyz implements fdat {
    int a;
    final /* synthetic */ uct b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ucs(uct uctVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = uctVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ucs) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a2, code lost:
    
        if (r9 == r0) goto L24;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            evvp evvpVar = (evvp) obj;
            if (!evvpVar.equals(evxc.c)) {
                ((aurx) this.b.b.b()).V(evvpVar);
                ekrw ekrwVarH = uct.a.h();
                ekrwVarH.X(eksq.a, "BugleCms");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.S, "CmsDailyTimestampObjectUpdateSyncletTask");
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/cmsdailytimestampobjectupdate/CmsDailyTimestampObjectUpdateSyncletTask$run$1", "invokeSuspend", 88, "CmsDailyTimestampObjectUpdateSyncletTask.kt")).t("Updated Cms Settings Data for dailyRetrievedCmsTimestamp with timestamp: %s.", evxc.h(evvpVar));
            }
            return fctx.a;
        }
        uct uctVar = this.b;
        if (uctVar.e.a()) {
            eiju eijuVarK = ((aurx) uctVar.b.b()).k();
            this.a = 1;
            obj = fdxs.c(eijuVarK, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        ekrw ekrwVarH2 = uct.a.h();
        ekrwVarH2.X(eksq.a, "BugleCms");
        ekrd ekrdVar2 = (ekrd) ekrwVarH2;
        ekrdVar2.X(cqnc.S, "CmsDailyTimestampObjectUpdateSyncletTask");
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/cmsdailytimestampobjectupdate/CmsDailyTimestampObjectUpdateSyncletTask$run$1", "invokeSuspend", 66, "CmsDailyTimestampObjectUpdateSyncletTask.kt")).q("Skipping CmsDailyTimestampObjectUpdate run because delta sync flags are off.");
        return fctx.a;
        uct uctVar2 = this.b;
        aumq aumqVar = (aumq) obj;
        aumqVar.getClass();
        if (!autx.n(aumqVar)) {
            ekrw ekrwVarH3 = uct.a.h();
            ekrwVarH3.X(eksq.a, "BugleCms");
            ekrd ekrdVar3 = (ekrd) ekrwVarH3;
            ekrdVar3.X(cqnc.S, "CmsDailyTimestampObjectUpdateSyncletTask");
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/cmsdailytimestampobjectupdate/CmsDailyTimestampObjectUpdateSyncletTask$run$1", "invokeSuspend", 78, "CmsDailyTimestampObjectUpdateSyncletTask.kt")).q("Skipping CmsDailyTimestampObjectUpdate run because initial sync is not complete.");
            return fctx.a;
        }
        eiju eijuVarL = ((cpmc) uctVar2.c.b()).l();
        this.a = 2;
        obj = fdxs.c(eijuVarL, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ucs(this.b, fcxyVar);
    }
}
