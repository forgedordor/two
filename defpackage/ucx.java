package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ucx implements uck {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/dataeviction/CmsDataEvictionSyncletTask");
    private final fdjx b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final appk h;
    private final apom i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ucx(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, appk appkVar, apom apomVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        appkVar.getClass();
        apomVar.getClass();
        this.b = fdjxVar;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = appkVar;
        this.i = apomVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.uck
    public final int a() {
        return 7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.uck
    public final eiju b() {
        return auvw.c(this.b, fcyi.a, fdjz.a, new ucu(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.uck
    public final /* synthetic */ Object c(fcxy fcxyVar) {
        return ucj.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.uck
    public final String d() {
        return "CmsDataEvictionSyncletTask";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.uck
    public final int e() {
        return 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        ucv ucvVar;
        if (fcxyVar instanceof ucv) {
            ucvVar = (ucv) fcxyVar;
            int i = ucvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ucvVar.c = i - Integer.MIN_VALUE;
            } else {
                ucvVar = new ucv(this, fcxyVar);
            }
        }
        Object objA = ucvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ucvVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            if (!this.h.a()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleCms");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/dataeviction/CmsDataEvictionSyncletTask", "runCmsDeletedMessagesBufferEviction", 118, "CmsDataEvictionSyncletTask.kt")).q("Skipping runCmsDeletedMessagesBufferEviction in CmsDataEvictionSyncletTask because the logMessageDeletionsInBuffer flag is off.");
                return fctx.a;
            }
            bypl byplVar = (bypl) this.c.b();
            ucvVar.c = 1;
            objA = fdin.a(eicg.a(byplVar.f), new bype(null, byplVar), ucvVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        int iIntValue = ((Number) objA).intValue();
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleCms");
        ekrd ekrdVar = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/dataeviction/CmsDataEvictionSyncletTask", "runCmsDeletedMessagesBufferEviction", 128, "CmsDataEvictionSyncletTask.kt");
        Object objE = cpyl.E.e();
        objE.getClass();
        ekrdVar.v("Evicted %d entries from the messages deleted buffer that were older than %d days.", iIntValue, ((Number) objE).longValue());
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        ucw ucwVar;
        if (fcxyVar instanceof ucw) {
            ucwVar = (ucw) fcxyVar;
            int i = ucwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ucwVar.c = i - Integer.MIN_VALUE;
            } else {
                ucwVar = new ucw(this, fcxyVar);
            }
        }
        Object objC = ucwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ucwVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (!this.i.a() || !cpyl.a()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleCms");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/dataeviction/CmsDataEvictionSyncletTask", "runCmsDependencyCacheEviction", 74, "CmsDataEvictionSyncletTask.kt")).q("Skipping runCmsDependencyCacheEviction in CmsDataEvictionSyncletTask because the enableBackupCompleteness flag or B&R main flag is off.");
                return fctx.a;
            }
            eiju eijuVarK = ((aurx) this.f.b()).k();
            ucwVar.c = 1;
            objC = fdxs.c(eijuVarK, ucwVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        aumq aumqVar = (aumq) objC;
        aumqVar.getClass();
        if (!autx.n(aumqVar)) {
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleCms");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/dataeviction/CmsDataEvictionSyncletTask", "runCmsDependencyCacheEviction", 86, "CmsDataEvictionSyncletTask.kt")).q("Skipping runCmsDependencyCacheEviction in CmsDataEvictionSyncletTask because Initial Sync is not complete.");
            return fctx.a;
        }
        cpmh cpmhVar = (cpmh) this.d.b();
        ecem.b();
        final long epochMilli = ((cogw) cpmhVar.a.b()).f().minus(cpmhVar.b).toEpochMilli();
        String[] strArr = bmnn.a;
        bmnf bmnfVar = new bmnf();
        bmnfVar.f("CmsBackupDependencyCacheDatabaseOperations#deleteExpiredRows");
        bmnfVar.c(new Function() { // from class: cpmf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bmnm bmnmVar = (bmnm) obj;
                bmnmVar.ap(new dqty("cms_backup_dependency_cache_table.inserted_at_timestamp", 8, Long.valueOf(epochMilli)));
                return bmnmVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int iB = bmnfVar.b().b();
        ekrg ekrgVar = a;
        ekrw ekrwVarH3 = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH3.X(ekrzVar, "BugleCms");
        ekrd ekrdVar = (ekrd) ekrwVarH3.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/dataeviction/CmsDataEvictionSyncletTask", "runCmsDependencyCacheEviction", 97, "CmsDataEvictionSyncletTask.kt");
        cczi ccziVar = cpyl.F;
        Object objE = ccziVar.e();
        objE.getClass();
        ekrdVar.v("Evicted %d entries from the backup dependency cache that were older than %d days.", iB, ((Number) objE).longValue());
        cpuv cpuvVar = (cpuv) this.e.b();
        ecem.b();
        final long epochMilli2 = ((cogw) cpuvVar.a.b()).f().minus(cpuvVar.b).toEpochMilli();
        String[] strArr2 = bmyr.a;
        bmyj bmyjVar = new bmyj();
        bmyjVar.f("CmsRestoreDependencyCacheDatabaseOperations#deleteExpiredRows");
        bmyjVar.c(new Function() { // from class: cpuu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bmyq bmyqVar = (bmyq) obj;
                bmyqVar.ap(new dqty("cms_restore_dependency_cache_table.inserted_at_timestamp", 8, Long.valueOf(epochMilli2)));
                return bmyqVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int iB2 = bmyjVar.b().b();
        ekrw ekrwVarH4 = ekrgVar.h();
        ekrwVarH4.X(ekrzVar, "BugleCms");
        ekrd ekrdVar2 = (ekrd) ekrwVarH4.h("com/google/android/apps/messaging/cloudstore/synclet/synclettasks/dataeviction/CmsDataEvictionSyncletTask", "runCmsDependencyCacheEviction", 107, "CmsDataEvictionSyncletTask.kt");
        Object objE2 = ccziVar.e();
        objE2.getClass();
        ekrdVar2.v("Evicted %d entries from the restore dependency cache that were older than %d days.", iB2, ((Number) objE2).longValue());
        return fctx.a;
    }
}
