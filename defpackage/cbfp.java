package defpackage;

import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbfp implements egsc {
    public final fcsu b;
    private final cbmx d;
    private final cbmh e;
    private final egsh f;
    private final fdjx g;
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueTikTokWorker");
    public static final cqce a = cqce.g("BugleWorkQueue", "WorkQueueTikTokWorker");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbfp(cogw cogwVar, cbmx cbmxVar, cbmh cbmhVar, fcsu fcsuVar, egsh egshVar, fdjx fdjxVar) {
        cogwVar.getClass();
        cbmxVar.getClass();
        cbmhVar.getClass();
        fcsuVar.getClass();
        egshVar.getClass();
        fdjxVar.getClass();
        this.d = cbmxVar;
        this.e = cbmhVar;
        this.b = fcsuVar;
        this.f = egshVar;
        this.g = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object e(final WorkerParameters workerParameters, fcxy fcxyVar) {
        String[] strArr = cbjq.a;
        cbjf cbjfVar = new cbjf();
        cbjfVar.f("deleteAssociationsForQueues");
        cbjfVar.e();
        cbjfVar.c(new Function() { // from class: cbfl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cbjp cbjpVar = (cbjp) obj;
                cbjpVar.ap(new dqpj("work_queue_work_manager_ids.workmanager_id", 1, basg.b(Optional.of(workerParameters.a))));
                return cbjpVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        if (cbjfVar.d() != 0) {
            ekrw ekrwVarI = c.i();
            ekrwVarI.X(eksq.a, "BugleWorkQueue");
            ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueTikTokWorker", "completePeriodicJob", 109, "WorkQueueTikTokWorker.kt")).t("WorkQueueWorkManagerId row deleted by WorkQueueTikTokWorker. It should already have been deleted. WorkManager ID: %s", workerParameters.a);
        }
        Object objC = fdxs.c(this.f.b(workerParameters.a), fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsp
    public final /* synthetic */ ListenableFuture a(WorkerParameters workerParameters) {
        return egso.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsc, defpackage.egsp
    public final ListenableFuture b(WorkerParameters workerParameters) {
        return auvw.c(this.g, fcyi.a, fdjz.a, new cbfm(this, workerParameters, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e0, code lost:
    
        if (e(r11, r6) == r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bd A[Catch: cblt -> 0x00c8, TRY_LEAVE, TryCatch #0 {cblt -> 0x00c8, blocks: (B:15:0x0034, B:20:0x0044, B:36:0x00b0, B:38:0x00bd, B:33:0x0097), top: B:48:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(WorkerParameters workerParameters, fcxy fcxyVar) {
        cbfn cbfnVar;
        WorkerParameters workerParameters2;
        String str;
        Object objE;
        WorkerParameters workerParameters3;
        qap qapVar;
        if (fcxyVar instanceof cbfn) {
            cbfnVar = (cbfn) fcxyVar;
            int i = cbfnVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbfnVar.d = i - Integer.MIN_VALUE;
            } else {
                cbfnVar = new cbfn(this, fcxyVar);
            }
        }
        cbfn cbfnVar2 = cbfnVar;
        Object obj = cbfnVar2.b;
        Object obj2 = fcyl.a;
        int i2 = cbfnVar2.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                String strD = workerParameters.b.d("PWQWorkQueue");
                if (strD == null || strD.length() == 0) {
                    a.n("Attempted to run WorkQueueTikTokWorker without specifying a queue");
                    cbfnVar2.d = 1;
                } else {
                    cqbd cqbdVarC = a.c();
                    cqbdVarC.I("Starting Worker for Queue");
                    cqbdVarC.A("queue", strD);
                    cqbdVarC.r();
                    cbmx cbmxVar = this.d;
                    cbfo cbfoVar = new cbfo(this, null);
                    cbfnVar2.a = workerParameters;
                    cbfnVar2.e = strD;
                    cbfnVar2.d = 2;
                    if (cbmxVar.a(cbfoVar, cbfnVar2) != obj2) {
                        workerParameters2 = workerParameters;
                        str = strD;
                        cbmh cbmhVar = this.e;
                        str.getClass();
                        cblu cbluVar = cblu.a;
                        cbfnVar2.a = workerParameters2;
                        cbfnVar2.e = null;
                        cbfnVar2.d = 3;
                        objE = cbmhVar.e(str, cbluVar, null, null, cbfnVar2);
                        if (objE != obj2) {
                        }
                    }
                }
            } else {
                if (i2 == 1) {
                    fctl.b(obj);
                    throw new IllegalArgumentException("Attempted to run WorkQueueTikTokWorker without specifying a queue");
                }
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        qap qapVar2 = (qap) cbfnVar2.a;
                        fctl.b(obj);
                        return qapVar2;
                    }
                    workerParameters3 = (WorkerParameters) cbfnVar2.a;
                    fctl.b(obj);
                    qapVar = (qap) obj;
                    if (fdbq.f(qapVar, new qao())) {
                        cbfnVar2.a = qapVar;
                        cbfnVar2.d = 4;
                        if (e(workerParameters3, cbfnVar2) != obj2) {
                        }
                    }
                    return qapVar;
                }
                str = cbfnVar2.e;
                WorkerParameters workerParameters4 = (WorkerParameters) cbfnVar2.a;
                fctl.b(obj);
                workerParameters2 = workerParameters4;
                cbmh cbmhVar2 = this.e;
                str.getClass();
                cblu cbluVar2 = cblu.a;
                cbfnVar2.a = workerParameters2;
                cbfnVar2.e = null;
                cbfnVar2.d = 3;
                objE = cbmhVar2.e(str, cbluVar2, null, null, cbfnVar2);
                if (objE != obj2) {
                    WorkerParameters workerParameters5 = workerParameters2;
                    obj = objE;
                    workerParameters3 = workerParameters5;
                    qapVar = (qap) obj;
                    if (fdbq.f(qapVar, new qao())) {
                    }
                    return qapVar;
                }
            }
            return obj2;
        } catch (cblt unused) {
            a.n("Waiting for a previous worker to finish before executing this one");
            return new qan();
        }
    }

    @Override // defpackage.egsp
    public final /* synthetic */ void c(egsf egsfVar) {
    }
}
