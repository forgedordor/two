package defpackage;

import android.content.ContentValues;
import j$.util.DesugarDate;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbhl implements cbcz {
    private static final ekrg e = ekrg.c("com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueWorkManagerScheduler");
    public final cbaz a;
    public final egsh b;
    public final cbhp c;
    public final fdjx d;
    private final cogw f;
    private final fcsu g;
    private final fcsu h;
    private final dqsn i;
    private final fcsu j;
    private final byeq k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbhl(byeq byeqVar, cogw cogwVar, cbaz cbazVar, fcsu fcsuVar, fcsu fcsuVar2, egsh egshVar, dqsn dqsnVar, cbhp cbhpVar, caxe caxeVar, fcsu fcsuVar3, fdjx fdjxVar, fdjx fdjxVar2) {
        byeqVar.getClass();
        cogwVar.getClass();
        cbazVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        egshVar.getClass();
        dqsnVar.getClass();
        cbhpVar.getClass();
        caxeVar.getClass();
        fcsuVar3.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.k = byeqVar;
        this.f = cogwVar;
        this.a = cbazVar;
        this.g = fcsuVar;
        this.h = fcsuVar2;
        this.b = egshVar;
        this.i = dqsnVar;
        this.c = cbhpVar;
        this.j = fcsuVar3;
        this.d = fdjxVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x0020 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object j(cbhl cbhlVar, cbdg cbdgVar, Runnable runnable, caya cayaVar, fcxy fcxyVar) throws Throwable {
        cbgq cbgqVar;
        if (fcxyVar instanceof cbgq) {
            cbgqVar = (cbgq) fcxyVar;
            int i = cbgqVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbgqVar.d = i - Integer.MIN_VALUE;
            } else {
                cbgqVar = new cbgq(cbhlVar, fcxyVar);
            }
        }
        cbgq cbgqVar2 = cbgqVar;
        Object objE = cbgqVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cbgqVar2.d;
        try {
            if (i2 == 0) {
                fctl.b(objE);
                cbmh cbmhVar = (cbmh) cbhlVar.g.b();
                String strQ = cbdgVar.q();
                strQ.getClass();
                cblu cbluVar = cblu.b;
                cbgqVar2.a = cbdgVar;
                cbgqVar2.d = 1;
                objE = cbmhVar.e(strQ, cbluVar, runnable, cayaVar, cbgqVar2);
                cbdgVar = cbdgVar;
                if (objE == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = cbgqVar2.a;
                fctl.b(objE);
                cbdgVar = obj;
            }
        } catch (cblt unused) {
            ekrw ekrwVarG = e.g();
            ekrwVarG.X(eksq.a, "BugleWorkQueue");
            ekrd ekrdVar = (ekrd) ekrwVarG;
            ekrdVar.X(cbpp.b, cbdgVar.q());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueWorkManagerScheduler", "eagerlyLaunch", 150, "WorkQueueWorkManagerScheduler.kt")).q("Queue is already eagerly evaluating");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbcz
    public final eiju a(cbdg cbdgVar) {
        return auvw.c(this.d, fcyi.a, fdjz.a, new cbgx(cbdgVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbcz
    public final eiju b(cbdg cbdgVar) {
        return auvw.c(this.d, fcyi.a, fdjz.a, new cbgy(this, cbdgVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbcz
    public final Optional c(cbdg cbdgVar) {
        fdkf fdkfVarI = i(cbdgVar);
        fdjz fdjzVar = fdjz.b;
        return Optional.of(fdin.b(this.d, eicg.a(fcyi.a), fdjzVar, new cbhc(null, fdkfVarI, this, cbdgVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbcz
    public final boolean d(String str, cbcy cbcyVar, UUID uuid) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x0020 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        if (r8.c(r0) == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [cbdg] */
    /* JADX WARN: Type inference failed for: r7v1, types: [eoqw] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(final cbdg cbdgVar, fcxy fcxyVar) throws Throwable {
        cbha cbhaVar;
        fdkf fdkfVar;
        CancellationException e2;
        fdkf fdkfVar2;
        if (fcxyVar instanceof cbha) {
            cbhaVar = (cbha) fcxyVar;
            int i = cbhaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbhaVar.d = i - Integer.MIN_VALUE;
            } else {
                cbhaVar = new cbha(this, fcxyVar);
            }
        }
        Object objC = cbhaVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cbhaVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                if (cbdgVar != 0) {
                    eiju eijuVarA = this.k.a("launchToWorkManager", new ejxr() { // from class: cbgn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejxr
                        public final Object get() {
                            return this.a.i(cbdgVar);
                        }
                    });
                    eijuVarA.getClass();
                    cbhaVar.a = eijuVarA;
                    cbhaVar.d = 1;
                    objC = fdxs.c(eijuVarA, cbhaVar);
                    cbdgVar = eijuVarA;
                    if (objC != fcylVar) {
                        fdkfVar = (fdkf) objC;
                        if (fdkfVar != null) {
                        }
                    }
                    return fcylVar;
                }
            } else if (i2 == 1) {
                eiju eijuVar = (eiju) cbhaVar.a;
                fctl.b(objC);
                cbdgVar = eijuVar;
                fdkfVar = (fdkf) objC;
                if (fdkfVar != null) {
                    try {
                        cbhaVar.a = fdkfVar;
                        cbhaVar.d = 2;
                    } catch (CancellationException e3) {
                        e2 = e3;
                        fdkfVar2 = fdkfVar;
                        if (fdkfVar2 != null) {
                            fdkfVar2.t(e2);
                        }
                        return qba.a;
                    }
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdkfVar2 = (fdkf) cbhaVar.a;
                try {
                    fctl.b(objC);
                } catch (CancellationException e4) {
                    e2 = e4;
                    if (fdkfVar2 != null) {
                    }
                    return qba.a;
                }
            }
            return qba.a;
        } catch (CancellationException unused) {
            cbdgVar.cancel(false);
            return qba.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(final String str, fcxy fcxyVar) throws Throwable {
        cbhb cbhbVar;
        if (fcxyVar instanceof cbhb) {
            cbhbVar = (cbhb) fcxyVar;
            int i = cbhbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbhbVar.c = i - Integer.MIN_VALUE;
            } else {
                cbhbVar = new cbhb(this, fcxyVar);
            }
        }
        Object obj = cbhbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbhbVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.k.b("WorkQueueWorkManagerScheduler#removeQueueAssociation", new Runnable() { // from class: cbgk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    String[] strArr = cbjq.a;
                    cbjf cbjfVar = new cbjf();
                    cbjfVar.f("removeQueueAssociation");
                    final String str2 = str;
                    cbjfVar.c(new Function() { // from class: cbgo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            cbjp cbjpVar = (cbjp) obj2;
                            cbjpVar.b(str2);
                            return cbjpVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    cbjfVar.d();
                }
            });
            eijuVarB.getClass();
            cbhbVar.c = 1;
            if (fdxs.c(eijuVarB, cbhbVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        ((ains) this.j.b()).e("Bugle.Pwq.ScheduledWorkManagerItems.Count", cbgp.a());
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x0064 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x0067 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x006a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0178 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:82:0x0030 */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0178, code lost:
    
        if (r0 != r3) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c2 A[Catch: all -> 0x0052, TryCatch #2 {all -> 0x0052, blocks: (B:15:0x003e, B:62:0x01be, B:64:0x01c2, B:65:0x01fd, B:66:0x01ff, B:20:0x004d, B:74:0x0225), top: B:82:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r18v0, types: [cbhl] */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cbdg cbdgVar, cazg cazgVar, fcxy fcxyVar) throws Throwable {
        cbhk cbhkVar;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if (fcxyVar instanceof cbhk) {
            cbhkVar = (cbhk) fcxyVar;
            int i = cbhkVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbhkVar.e = i - Integer.MIN_VALUE;
            } else {
                cbhkVar = new cbhk(this, fcxyVar);
            }
        }
        Object objC = cbhkVar.c;
        fcyl fcylVar = fcyl.a;
        cbdg cbdgVar2 = cbhkVar.e;
        try {
            try {
                try {
                } catch (Throwable th) {
                    th = th;
                    cbdgVar2 = cbhkVar;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (caxu e2) {
            e = e2;
        } catch (Exception e3) {
            e = e3;
        }
        if (cbdgVar2 == 0) {
            fctl.b(objC);
            try {
                ekrw ekrwVarH = e.h();
                ekrwVarH.X(eksq.a, "BugleWorkQueue");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cbpp.d, cbdgVar.r());
                ekrdVar.X(cbpp.b, cbdgVar.q());
                ekrdVar.X(cbpp.c, new Long(cbdgVar.m()));
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueWorkManagerScheduler", "scheduleToWorkManager", 344, "WorkQueueWorkManagerScheduler.kt")).q("Scheduling a new WorkManager task");
                cbdg cbdgVar3 = cbdgVar;
                cbhkVar.a = cbdgVar3;
                cbhkVar.e = 1;
                egsh egshVar = this.b;
                egsj egsjVarN = egsn.n(cbfp.class);
                pzn pznVar = new pzn();
                pznVar.e("PWQWorkQueue", cbdgVar3.q());
                ((egrx) egsjVarN).e = pznVar.a();
                egsjVarN.f(fcwm.b("PWQ:".concat(String.valueOf(cbdgVar3.q()))));
                pzj pzjVar = ((caxl) cazgVar.a()).a;
                if (pzjVar != null) {
                    egsjVarN.d(pzjVar);
                }
                long time = cbdgVar3.s().getTime();
                cogw cogwVar = this.f;
                if (time > cogwVar.f().toEpochMilli()) {
                    ((egrx) egsjVarN).c = new egsa(cbdgVar3.s().getTime() - cogwVar.f().toEpochMilli(), TimeUnit.MILLISECONDS);
                }
                egsjVarN.e(new egrz(new egsa(900000L, TimeUnit.MILLISECONDS), ejud.a));
                objC = fdxs.c(egshVar.c(egsjVarN.h()), cbhkVar);
                cbdgVar2 = cbdgVar3;
                if (objC == fcylVar) {
                }
            } catch (caxu e4) {
                e = e4;
                cbdgVar2 = cbdgVar;
                if (fdlw.h(cbhkVar.u())) {
                    throw e;
                }
                fcyh fcyhVarA = eicg.a(fdmk.a);
                cbhj cbhjVar = new cbhj(null, this, e);
                cbhkVar.a = cbdgVar2;
                cbhkVar.e = 3;
                if (fdin.a(fcyhVarA, cbhjVar, cbhkVar) != fcylVar) {
                    obj3 = cbdgVar2;
                    ekrw ekrwVarH2 = e.h();
                    ekrwVarH2.X(eksq.a, "BugleWorkQueue");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueWorkManagerScheduler", "scheduleToWorkManager", 361, "WorkQueueWorkManagerScheduler.kt")).q("Ignoring CouldNotSaveWorkManagerIdException for cancelled task");
                    obj4 = obj3;
                    byeq byeqVar = this.k;
                    final cbdg cbdgVar4 = (cbdg) obj4;
                    byeqVar.a.g(new dqsm() { // from class: cbgl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.dqsm
                        public final eieu a() {
                            return eiiy.a("WorkQueueWorkManagerScheduler::markQueueAsScheduled");
                        }
                    }, "WorkQueueWorkManagerScheduler::markQueueAsScheduled", new Runnable() { // from class: cbgm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            String strQ = cbdgVar4.q();
                            strQ.getClass();
                            cbhp cbhpVar = this.a.c;
                            synchronized (cbhpVar.a) {
                                List list = cbhpVar.b;
                                list.remove(strQ);
                                if (list.isEmpty()) {
                                    fcyh fcyhVar = cbhpVar.c;
                                    if (fcyhVar != null) {
                                        ((fdme) fcyhVar).R(fctx.a);
                                    }
                                    cbhpVar.c = null;
                                }
                            }
                        }
                    });
                    return fctx.a;
                }
                return fcylVar;
            } catch (Exception e5) {
                e = e5;
                cbdgVar2 = cbdgVar;
                String strQ = cbdgVar2.q();
                strQ.getClass();
                cbhkVar.a = cbdgVar2;
                cbhkVar.b = e;
                cbhkVar.e = 4;
                if (f(strQ, cbhkVar) != fcylVar) {
                    obj = e;
                    obj2 = cbdgVar2;
                    if (!(obj instanceof CancellationException)) {
                    }
                    throw ((Throwable) obj);
                }
                return fcylVar;
            } catch (Throwable th3) {
                th = th3;
                cbdgVar2 = cbdgVar;
                byeq byeqVar2 = this.k;
                final cbdg cbdgVar5 = (cbdg) cbdgVar2;
                byeqVar2.a.g(new dqsm() { // from class: cbgl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqsm
                    public final eieu a() {
                        return eiiy.a("WorkQueueWorkManagerScheduler::markQueueAsScheduled");
                    }
                }, "WorkQueueWorkManagerScheduler::markQueueAsScheduled", new Runnable() { // from class: cbgm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        String strQ2 = cbdgVar5.q();
                        strQ2.getClass();
                        cbhp cbhpVar = this.a.c;
                        synchronized (cbhpVar.a) {
                            List list = cbhpVar.b;
                            list.remove(strQ2);
                            if (list.isEmpty()) {
                                fcyh fcyhVar = cbhpVar.c;
                                if (fcyhVar != null) {
                                    ((fdme) fcyhVar).R(fctx.a);
                                }
                                cbhpVar.c = null;
                            }
                        }
                    }
                });
                throw th;
            }
            return fcylVar;
        }
        if (cbdgVar2 != 1) {
            if (cbdgVar2 == 2) {
                cbdgVar2 = cbhkVar.a;
                fctl.b(objC);
                ((ains) this.j.b()).g("Bugle.Pwq.WorkQueueEnqueuedInWorkManager.Latency", this.f.f().toEpochMilli() - cbdgVar2.n());
                obj4 = cbdgVar2;
                byeq byeqVar3 = this.k;
                final cbdg cbdgVar42 = (cbdg) obj4;
                byeqVar3.a.g(new dqsm() { // from class: cbgl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqsm
                    public final eieu a() {
                        return eiiy.a("WorkQueueWorkManagerScheduler::markQueueAsScheduled");
                    }
                }, "WorkQueueWorkManagerScheduler::markQueueAsScheduled", new Runnable() { // from class: cbgm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        String strQ2 = cbdgVar42.q();
                        strQ2.getClass();
                        cbhp cbhpVar = this.a.c;
                        synchronized (cbhpVar.a) {
                            List list = cbhpVar.b;
                            list.remove(strQ2);
                            if (list.isEmpty()) {
                                fcyh fcyhVar = cbhpVar.c;
                                if (fcyhVar != null) {
                                    ((fdme) fcyhVar).R(fctx.a);
                                }
                                cbhpVar.c = null;
                            }
                        }
                    }
                });
                return fctx.a;
            }
            if (cbdgVar2 == 3) {
                obj3 = cbhkVar.a;
                fctl.b(objC);
                ekrw ekrwVarH22 = e.h();
                ekrwVarH22.X(eksq.a, "BugleWorkQueue");
                ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueWorkManagerScheduler", "scheduleToWorkManager", 361, "WorkQueueWorkManagerScheduler.kt")).q("Ignoring CouldNotSaveWorkManagerIdException for cancelled task");
                obj4 = obj3;
                byeq byeqVar32 = this.k;
                final cbdg cbdgVar422 = (cbdg) obj4;
                byeqVar32.a.g(new dqsm() { // from class: cbgl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dqsm
                    public final eieu a() {
                        return eiiy.a("WorkQueueWorkManagerScheduler::markQueueAsScheduled");
                    }
                }, "WorkQueueWorkManagerScheduler::markQueueAsScheduled", new Runnable() { // from class: cbgm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        String strQ2 = cbdgVar422.q();
                        strQ2.getClass();
                        cbhp cbhpVar = this.a.c;
                        synchronized (cbhpVar.a) {
                            List list = cbhpVar.b;
                            list.remove(strQ2);
                            if (list.isEmpty()) {
                                fcyh fcyhVar = cbhpVar.c;
                                if (fcyhVar != null) {
                                    ((fdme) fcyhVar).R(fctx.a);
                                }
                                cbhpVar.c = null;
                            }
                        }
                    }
                });
                return fctx.a;
            }
            if (cbdgVar2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = cbhkVar.b;
            obj2 = cbhkVar.a;
            fctl.b(objC);
            if (!(obj instanceof CancellationException)) {
                ekrw ekrwVarI = e.i();
                ekrwVarI.X(eksq.a, "BugleWorkQueue");
                ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarI).g((Throwable) obj);
                ekrdVar2.X(cbpp.d, ((cbdg) obj2).r());
                ekrdVar2.X(cbpp.b, ((cbdg) obj2).q());
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueWorkManagerScheduler", "scheduleToWorkManager", 371, "WorkQueueWorkManagerScheduler.kt")).q("Abandoned scheduling a task");
            }
            throw ((Throwable) obj);
        }
        Object obj5 = cbhkVar.a;
        fctl.b(objC);
        cbdgVar2 = obj5;
        final UUID uuid = (UUID) objC;
        final String strQ2 = cbdgVar2.q();
        strQ2.getClass();
        uuid.getClass();
        cbhkVar.a = cbdgVar2;
        cbhkVar.e = 2;
        final fcyh fcyhVarU = cbhkVar.u();
        eiju eijuVarB = this.k.b("WorkQueueWorkManagerScheduler#setWorkManagerUuidForClaimedQueue", new Runnable() { // from class: cbgj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                String[] strArr = cbjq.a;
                cbjn cbjnVar = new cbjn();
                ContentValues contentValues = cbjnVar.a;
                UUID uuid2 = uuid;
                contentValues.put("workmanager_id", basg.b(Optional.of(uuid2)));
                cbjp cbjpVar = new cbjp();
                String str = strQ2;
                cbjpVar.b(str);
                if (!cbjnVar.aj(new cbjo(cbjpVar), "work_queue_work_manager_ids-buildAndUpdateForQueue") && fdlw.h(fcyhVarU)) {
                    throw new caxu(str, uuid2);
                }
            }
        });
        eijuVarB.getClass();
        Object objC2 = fdxs.c(eijuVarB, cbhkVar);
        if (objC2 != fcylVar) {
            objC2 = fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object h(cazg cazgVar, cbdg cbdgVar, caze cazeVar, fcxy fcxyVar) {
        if (cbdgVar.s().getTime() > this.f.f().toEpochMilli() || cazeVar == caze.WORKMANAGER_ONLY) {
            return false;
        }
        cban cbanVar = (cban) this.h.b();
        pzj pzjVar = ((caxl) cazgVar.a()).a;
        if (pzjVar == null) {
            pzjVar = pzj.a;
        }
        return cbanVar.a(pzjVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdkf i(cbdg cbdgVar) {
        int i;
        dqsn dqsnVar = this.i;
        if (!dqsnVar.i()) {
            throw new IllegalStateException("launchToWorkManagerInTransaction called outside a transaction");
        }
        cazg cazgVarC = this.a.c(cbdgVar.r());
        pzj pzjVar = ((caxl) cazgVarC.a()).a;
        String strQ = cbdgVar.q();
        strQ.getClass();
        Date dateS = cbdgVar.s();
        String[] strArr = cbjq.a;
        cbjl cbjlVar = new cbjl(cbjq.a);
        cbjlVar.A("work_queue_work_manager_ids.queryOnQueue");
        cbjlVar.q();
        cbjp cbjpVar = new cbjp();
        cbjpVar.b(strQ);
        cbjlVar.k(new cbjo(cbjpVar));
        if (((cbht) dqru.c(cbjlVar.b())) != null) {
            i = 2;
        } else {
            if (!dqsnVar.i()) {
                throw new IllegalStateException("Check failed.");
            }
            cbhy cbhyVar = new cbhy();
            cbhyVar.c(strQ);
            cbhyVar.j(Optional.empty());
            cbhyVar.i(DesugarDate.from(this.f.f()));
            if (dateS != null) {
                cbhyVar.b(dateS);
            }
            if (pzjVar != null) {
                cbhyVar.g(pzjVar.j - 1);
                cbhyVar.e(pzjVar.c);
                cbhyVar.f(pzjVar.d);
                cbhyVar.d(pzjVar.e);
                cbhyVar.h(pzjVar.f);
            }
            cbht cbhtVarA = cbhyVar.a(new Supplier() { // from class: cbhw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Supplier
                public final Object get() {
                    return new cbhu();
                }
            });
            final dqsy dqsyVarA = cbjq.a();
            dqru.b(cbjq.a(), "work_queue_work_manager_ids", cbhtVarA, new Function() { // from class: cbhr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Long.valueOf(dqsyVarA.P("work_queue_work_manager_ids", (dqst) obj));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new Consumer() { // from class: cbhs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            ((ains) this.j.b()).e("Bugle.Pwq.ScheduledWorkManagerItems.Count", cbgp.a());
            cbhp cbhpVar = this.c;
            synchronized (cbhpVar.a) {
                List list = cbhpVar.b;
                if (list.isEmpty()) {
                    fdkf fdkfVar = cbhpVar.d;
                    if (fdkfVar != null) {
                        fdkfVar.t(null);
                    }
                    cbhpVar.d = null;
                }
                list.add(strQ);
            }
            i = 1;
        }
        if (i - 1 == 0) {
            return fdin.b(this.d, eicg.a(fcyi.a), fdjz.b, new cbgz(null, this, cbdgVar, cazgVarC));
        }
        ekrw ekrwVarG = e.g();
        ekrwVarG.X(eksq.a, "BugleWorkQueue");
        ekrd ekrdVar = (ekrd) ekrwVarG;
        ekrdVar.X(cbpp.d, cbdgVar.r());
        ekrdVar.X(cbpp.b, cbdgVar.q());
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/workqueue/WorkQueueWorkManagerScheduler", "launchToWorkManagerInTransaction$third_party_java_src_android_app_bugle_shared_java_com_google_android_apps_messaging_shared_datamodel_workqueue_work_queue_work_manager_scheduler_AUTO_DEPS_ORIGINAL", 280, "WorkQueueWorkManagerScheduler.kt")).q("Not launching WM work: Queue already has a scheduled task");
        return null;
    }
}
