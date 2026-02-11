package defpackage;

import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avmk implements egsc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncPeriodicWorker");
    public final fcsu b;
    public final fcsu c;
    private final fdjx d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avmk(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar6.getClass();
        this.d = fdjxVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.b = fcsuVar5;
        this.c = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsp
    public final /* synthetic */ ListenableFuture a(WorkerParameters workerParameters) {
        return egso.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsc, defpackage.egsp
    public final ListenableFuture b(WorkerParameters workerParameters) {
        workerParameters.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new avmi(this, workerParameters, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Instant instant, fcxy fcxyVar) throws Throwable {
        avmh avmhVar;
        if (fcxyVar instanceof avmh) {
            avmhVar = (avmh) fcxyVar;
            int i = avmhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avmhVar.c = i - Integer.MIN_VALUE;
            } else {
                avmhVar = new avmh(this, fcxyVar);
            }
        }
        Object objC = avmhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avmhVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objC);
            cmfo cmfoVar = (cmfo) this.g.b();
            avmhVar.d = instant;
            avmhVar.c = 1;
            objC = cmfoVar.c(avmhVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            instant = avmhVar.d;
            fctl.b(objC);
        }
        evvp evvpVar = ((avde) objC).i;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        evvpVar.getClass();
        Instant instantD = evxd.d(evvpVar);
        Duration durationA = eooc.a(instant, instantD);
        if (!fdbq.f(instantD, Instant.EPOCH)) {
            Object objB = this.h.b();
            objB.getClass();
            if (durationA.compareTo(Duration.ofHours(((Number) objB).longValue())) <= 0) {
                z = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        boolValueOf.getClass();
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleWorkContactsSync");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncPeriodicWorker", "shouldPerformFullSync", 97, "WorkProfileContactsSyncPeriodicWorker.kt")).t("ShouldPerformFullSync = %s", Boolean.valueOf(z));
        return boolValueOf;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        avmj avmjVar;
        Object obj;
        if (fcxyVar instanceof avmj) {
            avmjVar = (avmj) fcxyVar;
            int i = avmjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                avmjVar.d = i - Integer.MIN_VALUE;
            } else {
                avmjVar = new avmj(this, fcxyVar);
            }
        }
        Object objB = avmjVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = avmjVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            avlr avlrVar = (avlr) this.e.b();
            avmjVar.d = 1;
            objB = avlrVar.b(avmjVar);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = avmjVar.a;
            fctl.b(objB);
            new qao();
            return obj;
        }
        fctl.b(objB);
        if (((Boolean) objB).booleanValue()) {
            return objB;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleWorkContactsSync");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/contacts/sync/workprofile/WorkProfileContactsSyncPeriodicWorker", "validateSyncEligibility", 80, "WorkProfileContactsSyncPeriodicWorker.kt")).q("Not eligible for sync. Cancelling work and finishing.");
        ListenableFuture listenableFutureA = ((egsh) this.f.b()).a("WorkProfileContactsPeriodicSync");
        avmjVar.a = objB;
        avmjVar.d = 2;
        if (fdxs.c(listenableFutureA, avmjVar) != fcylVar) {
            obj = objB;
            new qao();
            return obj;
        }
        return fcylVar;
    }

    @Override // defpackage.egsp
    public final /* synthetic */ void c(egsf egsfVar) {
    }
}
